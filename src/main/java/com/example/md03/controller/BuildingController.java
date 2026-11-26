package com.example.md03.controller;

import com.example.md03.dto.BuildingCreateRequest;
import com.example.md03.dto.BuildingUpdateRequest;
import com.example.md03.dto.PageData;
import com.example.md03.entity.Building;
import com.example.md03.model.ApiResponse;
import com.example.md03.service.BuildingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/buildings")
@RequiredArgsConstructor
public class BuildingController {

    private final BuildingService service;

    // GET /api/buildings?page=0  -> danh sach co phan trang (5 item/trang)
    @GetMapping
    public ResponseEntity<ApiResponse<PageData<Building>>> getAll(@RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Lấy danh sách tòa nhà thành công",
                PageData.from(service.getAll(page))));
    }

    // POST /api/buildings  (JSON body) -> them moi
    @PostMapping
    public ResponseEntity<ApiResponse<Building>> create(@Valid @RequestBody BuildingCreateRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(HttpStatus.CREATED, "Thêm tòa nhà thành công", service.create(req)));
    }

    // PUT /api/buildings/{id}  (form-data, co the kem file "image") -> cap nhat
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<Building>> update(@PathVariable Long id,
                                                        @Valid @ModelAttribute BuildingUpdateRequest req) {
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Cập nhật tòa nhà thành công",
                service.update(id, req)));
    }

    // PATCH /api/buildings/{id}/status?status=2 -> doi trang thai
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Building>> changeStatus(@PathVariable Long id, @RequestParam Short status) {
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Đổi trạng thái thành công",
                service.changeStatus(id, status)));
    }

    // GET /api/buildings/search?name=abc&page=0 -> tim tuong doi theo ten
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PageData<Building>>> search(@RequestParam String name,
                                                                  @RequestParam(defaultValue = "0") int page) {
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, "Tìm kiếm thành công",
                PageData.from(service.searchByName(name, page))));
    }
}