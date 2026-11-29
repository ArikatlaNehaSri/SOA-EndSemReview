package com.edupulse;
import jakarta.persistence.*;import java.time.LocalDate;
@Entity @Table(name="academic_records") public class AcademicRecord {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
    @Column(nullable=false) public String studentCode;
    @Column(nullable=false) public String courseCode;
    @Column(nullable=false) public String courseName;
    public Double score;
    public String grade;
    public String semester;
 public AcademicRecord() {}
}
