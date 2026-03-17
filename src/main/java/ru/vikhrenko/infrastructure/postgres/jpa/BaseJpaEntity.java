package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLRestriction;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.util.UUID;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@SQLRestriction("removed = false")
public abstract class BaseJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID uuid;

    @CreatedDate
    @Column(name = "created_at", updatable = false, nullable = false)
    private Instant createdTime;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private Instant updatedTime;

    @Column(name = "removed", nullable = false)
    private boolean removed;

    public void delete() {
        this.removed = true;
    }

}
