package com.eneskulpu.backend.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "system_messages")
@Data
public class SystemMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "message_text")
    private String messageText;

    private boolean active;
}
