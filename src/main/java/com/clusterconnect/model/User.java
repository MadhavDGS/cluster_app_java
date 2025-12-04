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
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false)
    private String password;
    
    @Column(name = "full_name", nullable = false)
    private String fullName;
    
    @Column
    private String college;
    
    @Column
    private String branch;
    
    @Column(name = "year_of_study")
    private Integer yearOfStudy;
    
    @Column(name = "profile_picture_url")
    private String profilePictureUrl;
    
    @Column
    private String bio;
    
    @Column(name = "skills", columnDefinition = "text[]")
    private String[] skills;
    
    @Column(name = "tech_stack", columnDefinition = "text[]")
    private String[] techStack;
    
    @Column(name = "github_url")
    private String githubUrl;
    
    @Column(name = "linkedin_url")
    private String linkedinUrl;
    
    @Column(name = "portfolio_url")
    private String portfolioUrl;
    
    @Column(name = "is_verified", nullable = false)
    private Boolean isVerified = false;
    
    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;
    
    @Column(name = "profile_expires_at")
    private LocalDateTime profileExpiresAt;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @ManyToMany(mappedBy = "members")
    private Set<Cluster> clusters = new HashSet<>();
    
    @OneToMany(mappedBy = "organizer", cascade = CascadeType.ALL)
    private Set<Project> projects = new HashSet<>();
    
    @OneToMany(mappedBy = "organizer", cascade = CascadeType.ALL)
    private Set<Campaign> campaigns = new HashSet<>();
}
