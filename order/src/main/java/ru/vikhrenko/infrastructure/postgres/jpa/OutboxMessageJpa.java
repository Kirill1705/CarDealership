package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLRestriction;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.lang.annotation.Target;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "outbox")
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public class OutboxMessageJpa {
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

    @Column(name = "body")
    private String payload;

    @Column(name = "trace_id")
    private String traceId;

    @Column(name = "sent")
    private boolean sent;

    @Column(name = "message_id")
    private String messageId;
}
