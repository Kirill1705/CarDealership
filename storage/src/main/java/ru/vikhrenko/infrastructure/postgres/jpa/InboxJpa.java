package ru.vikhrenko.infrastructure.postgres.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "inbox")
@Getter
@Setter
public class InboxJpa {
    @Id
    @Column(name = "message_id")
    String messageId;

    @Column(name = "processed")
    boolean processed;
}
