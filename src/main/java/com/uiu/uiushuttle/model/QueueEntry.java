package com.uiu.uiushuttle.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "queue_entries")
public class QueueEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String studentName;

    @Column(nullable = false)
    private String studentId;

    private LocalDateTime joinedAt;

    @ManyToOne(optional = false)
    @JoinColumn(name = "route_id")
    private Route route;

    public QueueEntry() {}

    public QueueEntry(String studentName, String studentId, Route route) {
        this.studentName = studentName;
        this.studentId = studentId;
        this.route = route;
        this.joinedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public LocalDateTime getJoinedAt() { return joinedAt; }
    public void setJoinedAt(LocalDateTime joinedAt) { this.joinedAt = joinedAt; }
    public Route getRoute() { return route; }
    public void setRoute(Route route) { this.route = route; }
}