package com.example.simple_service.entity;

import com.example.simple_service.entity.base.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//TODO: User - Kullanıcı Entity Sınıfı
// Bu sınıf, kullanıcı bilgilerini temsil eden JPA entity'sidir.
// BaseEntity<Long>'dan extend edilerek id, createdAt, updatedAt alanları otomatik gelir.
// @Entity anotasyonu ile bu sınıfın bir JPA entity olduğu belirtilir.
// @Table anotasyonu ile veritabanı tablo yapılandırması yapılır (tablo adı, unique constraint'ler, index'ler).
// Lombok anotasyonları (@Getter, @Setter, @ToString, @Builder, @NoArgsConstructor, @AllArgsConstructor) ile boilerplate kod azaltılır.
// Inheritance (Kalıtım) örneği: BaseEntity'den extend edilerek ortak özellikler miras alınır.
// Encapsulation (Kapsülleme): Private alanlar ve public getter/setter metodları ile veri kapsülleme sağlanır.

/**
 * User Entity Sınıfı
 * 
 * Bu sınıf, kullanıcı bilgilerini temsil eden JPA entity'sidir.
 * Layered Architecture'da Entity katmanında yer alır.
 * 
 * BaseEntity'den extend edilerek:
 * - id (Long tipinde)
 * - createdAt (oluşturulma tarihi)
 * - updatedAt (güncellenme tarihi)
 * alanları otomatik olarak miras alınır.
 * 
 * @Entity: Bu sınıfın bir JPA entity'si olduğunu belirtir
 * @Table: Veritabanı tablo yapılandırması
 * - name: Tablo adı (app_user)
 * - uniqueConstraints: Email kolonu için unique constraint
 * 
 * Lombok Anotasyonları:
 * - @Getter / @Setter: getter ve setter metodlarını oluşturur
 * - @ToString: okunabilir toString() üretir
 * - @Builder: Builder pattern ile nesne oluşturmayı sağlar
 * - @NoArgsConstructor: Parametresiz constructor
 * - @AllArgsConstructor: Tüm alanları içeren constructor
 *
 * Not: @Data bilinçli olarak kullanılmaz. equals/hashCode BaseEntity'de
 * JPA'ya uygun (ID bazlı) şekilde tanımlıdır.
 */
@Entity
@Table(
        name = "app_user", // Veritabanındaki tablo adı
        uniqueConstraints = {
            @UniqueConstraint(name = "uk_app_user_email", columnNames = "email") // Email kolonu benzersiz olmalı
        },
        indexes = {
            // Not: email için ayrı index tanımlanmaz; unique constraint veritabanında zaten bir index oluşturur.
            @Index(name = "idx_app_user_created_at", columnList = "created_at"), // Created_at için index (tarih bazlı sorgular)
            @Index(name = "idx_app_user_updated_at", columnList = "updated_at") // Updated_at için index (tarih bazlı sorgular)
        }
)
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User extends BaseEntity<Long> {

    /**
     * Kullanıcının adı
     * 
     * @Column anotasyonu ile:
     * - name: Veritabanı kolon adı (name - snake_case)
     * - nullable = false: Boş olamaz (zorunlu alan)
     * - length = 100: Maksimum 100 karakter
     *
     * Not: columnDefinition kullanılmaz; Hibernate length/nullable bilgisinden
     * her veritabanı için doğru VARCHAR tanımını kendisi üretir.
     */
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /**
     * Kullanıcının email adresi
     * 
     * @Column anotasyonu ile:
     * - name: Veritabanı kolon adı (email - snake_case)
     * - nullable = false: Boş olamaz (zorunlu alan)
     * - length = 150: Maksimum 150 karakter
     * Not: 
     * - Unique constraint @Table seviyesinde tanımlıdır (daha güvenli ve performanslı)
     * - Unique constraint aynı zamanda email aramaları için index görevi görür
     * - @Column unique=true kaldırıldı (tekrar önlendi, @Table uniqueConstraint yeterli)
     */
    @Column(name = "email", nullable = false, length = 150)
    private String email;

    // Not: id, createdAt, updatedAt alanları BaseEntity<Long> sınıfından miras alınır
    // Bu alanlar otomatik olarak mevcuttur ve BaseEntity'deki @PrePersist ve @PreUpdate
    // metodları tarafından otomatik yönetilir.
}
