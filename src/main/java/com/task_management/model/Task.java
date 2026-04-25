package com.task_management.model;

import com.task_management.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Task {
        @Id
        @Column(name = "task_id")
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long taskId;
        @Column(name = "task_name", nullable = false)
        private String taskName;
        @Column(name = "task_description")
        private String taskDescription;
        @Column(name = "status", nullable = false)
        @Enumerated(EnumType.STRING)
        private Status status;
        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "project_id", nullable = false)
        private Project projectId;
        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "user_id", nullable = false)
        private User userId;
        @Column(name = "created_at", nullable = false)
        private LocalDateTime createdAt;
        @Column(name = "updated_at")
        private LocalDateTime updatedAt;

        @PrePersist
        public void prePersist() {
            this.createdAt = LocalDateTime.now();
        }
        @PreUpdate
        public void preUpdate() {
            this.updatedAt = LocalDateTime.now();
        }
}
