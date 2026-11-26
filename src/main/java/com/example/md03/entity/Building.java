package com.example.md03.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

//entity anh xa bang buildings
@Entity
@Table(name = "building")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Building {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY ) //BIGINT, khoa chinh, tu tang
    private Long id;

    @Column(name = "building_name", nullable = false, unique = true, length = 100) //khong rong, duy nhat
    private String buildingName;

    @Column(name = "building_area", nullable = false)
    private Double buildingArea;

    @Column(name = "area_unit", nullable = false, length = 10)
    private String areaUnit;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "time", nullable = false)
    private Integer time;

    @Column(name = "time_unit", nullable = false, length = 10)
    private String timeUnit;

    @Column(name = "design", nullable = false, length = 255)
    private String design;

    @Column(name = "content", nullable = false, length = 255)
    private String content;

    //0: Da huy bo 1:Dang thuc hien 2:Da hoan thanh
    @Column(name = "status", nullable = false, columnDefinition = "SMALLINT DEFAULT 1")
    @Builder.Default
    private Short status = 1;
}
