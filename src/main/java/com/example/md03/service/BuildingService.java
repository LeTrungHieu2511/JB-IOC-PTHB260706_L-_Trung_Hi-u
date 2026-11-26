package com.example.md03.service;

import com.example.md03.dto.BuildingCreateRequest;
import com.example.md03.dto.BuildingUpdateRequest;
import com.example.md03.entity.Building;
import com.example.md03.exception.BadRequestException;
import com.example.md03.exception.DuplicateResourceException;
import com.example.md03.exception.ResourceNotFoundException;
import com.example.md03.repository.BuildingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BuildingService {

    private static final int PAGE_SIZE = 5;                    // moi trang 5 item
    private static final Path UPLOAD_DIR = Paths.get("uploads"); // thu muc luu anh

    private final BuildingRepository repository;

    // danh sach toa nha, phan trang 5item/trang
    public Page<Building> getAll(int page) {
        return repository.findAll(PageRequest.of(Math.max(page, 0), PAGE_SIZE, Sort.by("id")));
    }

    // them moi toa nha
    public Building create(BuildingCreateRequest req) {
        String name = req.getBuildingName().trim();
        if (repository.existsByBuildingName(name)) {
            throw new DuplicateResourceException("Tên tòa nhà đã tồn tại");
        }
        Building b = Building.builder()
                .buildingName(name)
                .buildingArea(req.getBuildingArea())
                .areaUnit(req.getAreaUnit())
                .startDate(req.getStartDate())
                .time(req.getTime())
                .timeUnit(req.getTimeUnit())
                .design(req.getDesign())
                .content(req.getContent())
                .build();
        return repository.save(b);
    }

    // cap nhat thong in toa nha theo ma
    public Building update(Long id, BuildingUpdateRequest req) {
        Building b = findById(id);
        String name = req.getBuildingName().trim();
        if (repository.existsByBuildingNameAndIdNot(name, id)) {
            throw new DuplicateResourceException("Tên tòa nhà đã tồn tại");
        }
        b.setBuildingName(name);
        b.setBuildingArea(req.getBuildingArea());
        b.setAreaUnit(req.getAreaUnit());
        b.setStartDate(req.getStartDate());
        b.setTime(req.getTime());
        b.setTimeUnit(req.getTimeUnit());
        b.setContent(req.getContent());
        if (req.getImage() != null && !req.getImage().isEmpty()) {
            b.setDesign(saveImage(req.getImage()));   // có ảnh mới thì thay đường dẫn
        }
        return repository.save(b);
    }

    // chuyen doi trang thai, khi la 2 thi khong cho doi nua
    public Building changeStatus(Long id, Short status) {
        if (status == null || status < 0 || status > 2) {
            throw new BadRequestException("Trạng thái chỉ nhận 0, 1 hoặc 2");
        }
        Building b = findById(id);
        if (b.getStatus() == 2) {
            throw new BadRequestException("Tòa nhà đã hoàn thành, không được thay đổi trạng thái");
        }
        b.setStatus(status);
        return repository.save(b);
    }

    //tim kiem theo ten toa nha
    public Page<Building> searchByName(String name, int page) {
        return repository.findByBuildingNameContainingIgnoreCase(
                name == null ? "" : name.trim(), PageRequest.of(Math.max(page, 0), PAGE_SIZE, Sort.by("id")));
    }

    private Building findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy tòa nhà có id = " + id));
    }

    // luu file anh vao thuh muc upload
    private String saveImage(MultipartFile file) {
        String type = file.getContentType();
        if (type == null || !type.startsWith("image/")) {
            throw new BadRequestException("File tải lên phải là ảnh");
        }
        try {
            Files.createDirectories(UPLOAD_DIR);
            String original = file.getOriginalFilename() == null ? "design" : file.getOriginalFilename();
            String fileName = UUID.randomUUID() + "_" + original.replaceAll("[^a-zA-Z0-9._-]", "_");
            Files.copy(file.getInputStream(), UPLOAD_DIR.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
            return "uploads/" + fileName;
        } catch (IOException e) {
            throw new BadRequestException("Không thể lưu ảnh: " + e.getMessage());
        }
    }
}