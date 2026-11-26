package com.example.md03.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

//du lieu them moi toa nha
@Getter @Setter
public class BuildingCreateRequest {
    @NotBlank(message = "Tên tòa nhà không được để trống")
    @Size(max = 100, message = "Tên tòa nhà tối đa 100 ký tự")
    private String buildingName;

    @NotNull(message = "Diện tích xây dựng không được để trống")
    @Positive(message = "Diện tích phải lớn hơn 0")
    private Double buildingArea;

    @NotBlank(message = "Đơn vị diện tích không được để trống")
    @Size(max = 10, message = "Đơn vị diện tích tối đa 10 ký tự")
    private String areaUnit;

    @NotNull(message = "Ngày khởi công không được để trống")
    private LocalDate startDate;

    @NotNull(message = "Thời gian xây dựng không được để trống")
    @Positive(message = "Thời gian xây dựng phải lớn hơn 0")
    private Integer time;

    @NotBlank(message = "Đơn vị thời gian không được để trống")
    @Size(max = 10, message = "Đơn vị thời gian tối đa 10 ký tự")
    private String timeUnit;

    @NotBlank(message = "Đường dẫn bản thiết kế không được để trống")
    @Size(max = 255, message = "Đường dẫn tối đa 255 ký tự")
    private String design;

    @NotBlank(message = "Nội dung xây dựng không được để trống")
    @Size(max = 255, message = "Nội dung tối đa 255 ký tự")
    private String content;
}