package com.example.simple_service.dto;

import com.example.simple_service.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Kullanıcı oluşturma / güncelleme isteği (Request DTO)
 *
 * Neden entity yerine DTO?
 * - Entity'yi doğrudan @RequestBody olarak almak "mass assignment" açığı yaratır:
 *   istemci id, createdAt gibi alanları da gönderip başka bir kaydın üzerine yazabilir.
 * - DTO sadece istemcinin değiştirmesine izin verilen alanları (name, email) içerir.
 * - API sözleşmesi veritabanı modelinden bağımsız hale gelir.
 *
 * Java record: Değişmez (immutable) veri taşıyıcısıdır; constructor, getter,
 * equals, hashCode ve toString otomatik üretilir.
 *
 * Bean Validation anotasyonları, @Valid ile birlikte controller'a girmeden önce
 * temel format kontrolünü yapar. İş kuralları (ör. email benzersizliği) yine
 * service katmanında kontrol edilir.
 */
public record UserRequest(

        @NotBlank(message = "Kullanıcı adı boş olamaz!")
        @Size(max = 100, message = "Kullanıcı adı en fazla 100 karakter olabilir!")
        String name,

        @NotBlank(message = "Email adresi boş olamaz!")
        @Email(message = "Geçersiz email formatı!")
        @Size(max = 150, message = "Email adresi en fazla 150 karakter olabilir!")
        String email
) {

    /**
     * Compact constructor: Değerler doğrulamadan ÖNCE normalize edilir.
     * Böylece " ali@example.com " gibi baş/son boşluklu ama geçerli bir email
     * @Email tarafından reddedilmez.
     */
    public UserRequest {
        name = name == null ? null : name.trim();
        email = email == null ? null : email.trim();
    }

    /**
     * DTO'yu yeni (henüz kaydedilmemiş) bir User entity'sine dönüştürür.
     * ID bilinçli olarak set edilmez; veritabanı tarafından üretilir.
     *
     * @return User entity
     */
    public User toEntity() {
        return User.builder()
                .name(name)
                .email(email)
                .build();
    }
}
