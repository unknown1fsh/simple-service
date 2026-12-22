package com.example.simple_service.dto;

import com.example.simple_service.entity.User;

import java.time.LocalDateTime;

/**
 * Kullanıcı yanıtı (Response DTO)
 *
 * API'den dışarıya sadece bu alanlar döner. Entity'ye yeni bir alan
 * (ör. parola hash'i) eklendiğinde yanlışlıkla dışarı sızmaz.
 *
 * @param id        Kullanıcı ID'si
 * @param name      Kullanıcı adı
 * @param email     Email adresi
 * @param createdAt Oluşturulma zamanı
 * @param updatedAt Son güncellenme zamanı
 */
public record UserResponse(
        Long id,
        String name,
        String email,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    /**
     * Entity'den DTO'ya dönüşüm (mapping)
     *
     * @param user Kaynak entity
     * @return UserResponse
     */
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}
