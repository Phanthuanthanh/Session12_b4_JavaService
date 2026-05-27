package com.example.b4.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {
    private Long id;
    private String studentCode;
    private String fullName;
    private String major;
    private Double gpa;
}