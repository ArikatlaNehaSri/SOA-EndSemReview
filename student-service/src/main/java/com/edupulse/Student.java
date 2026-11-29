package com.edupulse;
import jakarta.persistence.*;import java.time.LocalDate;
@Entity @Table(name="students") public class Student {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
    @Column(nullable=false) public String studentCode;
    @Column(nullable=false) public String name;
    @Column(nullable=false, unique=true) public String email;
    public String department;
    public Integer academicYear;
    public Double cgpa;
    public Double attendancePercentage;
 public Student() {}
}
