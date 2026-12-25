package com.example.travelApp.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "chat_files")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ChatFile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "chat_id")
    private Chat chat;

    @Column(name = "data", columnDefinition = "bytea")
    private byte[] data;

    private String fileType;
}
