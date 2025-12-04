package com.clusterconnect.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "projects")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Project {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organizer_id", nullable = false)
    private User organizer;
    
    @Column(name = "tech_stack", columnDefinition = "text[]")
    private String[] techStack;
    
    @Column(columnDefinition = "text[]")
    private String[] tags;
    
    @Column(name = "github_url")
    private String githubUrl;
    
    @Column(name = "live_url")
    private String liveUrl;
    
    @Column(name = "image_url")
    private String imageUrl;
    
    @Column(nullable = false, length = 20)
    private String status = "open"; // open, in_progress, completed
    
    @Column(name = "team_size")
    private Integer teamSize;
    
    @Column(name = "looking_for", columnDefinition = "text[]")
    private String[] lookingFor;
    
    @Column
    private String difficulty; // beginner, intermediate, advanced
    
    @Column(name = "start_date")
    private LocalDateTime startDate;
    
    @Column(name = "end_date")
    private LocalDateTime endDate;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @ManyToMany
    @JoinTable(
        name = "project_members",
        joinColumns = @JoinColumn(name = "project_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<User> members = new HashSet<>();
}
