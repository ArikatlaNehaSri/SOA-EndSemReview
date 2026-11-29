package com.edupulse;
import jakarta.persistence.*;import java.time.LocalDate;
@Entity @Table(name="attendance") public class Attendance {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
    @Column(nullable=false) public String studentCode;
    @Column(nullable=false) public LocalDate attendanceDate;
    @Column(nullable=false) public String status;
    public String courseCode;
    public String markedBy;
 public Attendance() {}
}
