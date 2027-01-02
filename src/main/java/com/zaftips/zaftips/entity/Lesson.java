package com.zaftips.zaftips.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(
        name = "lessons",
        uniqueConstraints = @UniqueConstraint(columnNames = {"course_id", "sort_order"})
)
public class Lesson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;

    @Column(name = "title_en", nullable = false, length = 200)
    private String titleEn;

    @Column(name = "title_am", length = 200)
    private String titleAm;

    @Column(name = "title_de", length = 200)
    private String titleDe;

    @Column(name = "content_en", columnDefinition = "TEXT")
    private String contentEn;

    @Column(name = "content_am", columnDefinition = "TEXT")
    private String contentAm;

    @Column(name = "content_de", columnDefinition = "TEXT")
    private String contentDe;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = Instant.now();
    }

    public Lesson() {}

    public Long getId() { return id; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }
    public String getTitleEn() { return titleEn; }
    public void setTitleEn(String titleEn) { this.titleEn = titleEn; }
    public String getTitleAm() { return titleAm; }
    public void setTitleAm(String titleAm) { this.titleAm = titleAm; }
    public String getTitleDe() { return titleDe; }
    public void setTitleDe(String titleDe) { this.titleDe = titleDe; }
    public String getContentEn() { return contentEn; }
    public void setContentEn(String contentEn) { this.contentEn = contentEn; }
    public String getContentAm() { return contentAm; }
    public void setContentAm(String contentAm) { this.contentAm = contentAm; }
    public String getContentDe() { return contentDe; }
    public void setContentDe(String contentDe) { this.contentDe = contentDe; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}