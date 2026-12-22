package com.example.simple_service.controller;

import com.example.simple_service.dto.UserRequest;
import com.example.simple_service.dto.UserResponse;
import com.example.simple_service.entity.User;
import com.example.simple_service.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

//TODO: UserController - REST API Controller Sınıfı
// Bu sınıf, User entity'si için REST API endpoint'lerini tanımlar.
// @RestController anotasyonu ile bu sınıfın bir REST controller olduğu belirtilir (@Controller + @ResponseBody).
// @RequestMapping anotasyonu ile base URL path tanımlanır (/users).
// REST API standartları: HTTP metodları (GET, POST, PUT, DELETE) ve durum kodları (200, 201, 404, 204) kullanılır.
// Dependency Injection: Constructor injection ile UserService enjekte edilir (best practice).
// Layered Architecture: Controller katmanı Service katmanına erişir, Repository'ye doğrudan erişmez.
// DTO (Data Transfer Object): İstek ve yanıtlar entity yerine UserRequest / UserResponse ile taşınır.
// Hata yönetimi: Exception'lar ApiExceptionHandler tarafından RFC 7807 "Problem Details" formatına çevrilir.
// @CrossOrigin anotasyonu ile CORS (Cross-Origin Resource Sharing) ayarları yapılır.

/**
 * User REST Controller
 *
 * Bu sınıf, User entity'si için REST API endpoint'lerini tanımlar.
 * Layered Architecture'da Controller katmanında yer alır.
 *
 * REST API Standartları:
 * - POST   /users                 - Yeni kullanıcı oluşturma (CREATE)        → 201 / 400 / 409
 * - GET    /users                 - Tüm kullanıcıları listeleme (READ - list) → 200
 * - GET    /users/{id}            - ID'ye göre kullanıcı getirme              → 200 / 404
 * - PUT    /users/{id}            - Kullanıcı güncelleme (UPDATE)             → 200 / 400 / 404 / 409
 * - DELETE /users/{id}            - Kullanıcı silme (DELETE)                  → 204 / 404
 * - GET    /users/email?email=... - Email'e göre kullanıcı bulma              → 200 / 404
 *
 * Controller'ın görevi sadece HTTP ile service katmanı arasında köprü olmaktır:
 * - İsteği DTO'ya bağlar ve @Valid ile format doğrulaması yapar
 * - İş mantığını service'e devreder (validasyon kuralları, email benzersizliği vb.)
 * - Sonucu uygun HTTP durum koduyla döndürür
 *
 * @CrossOrigin: Frontend uygulamalarının (örn: React, Angular) bu API'ye erişmesine izin verir.
 * Production'da origin'ler konfigürasyondan okunmalıdır.
 */
@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    /**
     * UserService dependency'si
     * Service katmanı üzerinden iş mantığına erişilir
     */
    private final UserService userService;

    /**
     * Constructor - Dependency Injection
     *
     * @param userService User iş mantığı için service
     */
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Yeni bir kullanıcı oluşturur (CREATE)
     *
     * Başarılı yanıtta "Location" header'ı yeni kaynağın adresini içerir (REST best practice).
     *
     * @param request Doğrulanmış kullanıcı bilgileri
     * @return 201 CREATED ve kaydedilen kullanıcı
     */
    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request) {
        User savedUser = userService.save(request.toEntity());

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedUser.getId())
                .toUri();

        return ResponseEntity.created(location).body(UserResponse.from(savedUser));
    }

    /**
     * Tüm kullanıcıları listeler (READ - list)
     *
     * @return 200 OK ve kullanıcı listesi
     */
    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> users = userService.findAll().stream()
                .map(UserResponse::from)
                .toList();
        return ResponseEntity.ok(users);
    }

    /**
     * ID'ye göre kullanıcı getirir (READ - single)
     *
     * ResponseEntity.of(Optional): Optional doluysa 200 OK, boşsa 404 NOT FOUND döner.
     *
     * @param id Aranacak kullanıcının ID'si
     * @return 200 OK veya 404 NOT FOUND
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.of(userService.findByIdOptional(id).map(UserResponse::from));
    }

    /**
     * Kullanıcıyı günceller (UPDATE)
     *
     * @param id      Güncellenecek kullanıcının ID'si
     * @param request Doğrulanmış yeni kullanıcı bilgileri
     * @return 200 OK (güncellendi) veya 404 NOT FOUND (bulunamadı)
     */
    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id,
                                                   @Valid @RequestBody UserRequest request) {
        User updatedUser = userService.update(id, request.toEntity());
        return ResponseEntity.of(Optional.ofNullable(updatedUser).map(UserResponse::from));
    }

    /**
     * Kullanıcıyı siler (DELETE)
     *
     * @param id Silinecek kullanıcının ID'si
     * @return 204 NO CONTENT (silindi) veya 404 NOT FOUND (bulunamadı)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        if (userService.delete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Email adresine göre kullanıcı bulur (READ - query)
     *
     * Not: Optional nesnesi doğrudan JSON'a çevrilmez; bulunamazsa 404 döndürülür.
     *
     * @param email Aranacak email adresi
     * @return 200 OK veya 404 NOT FOUND
     */
    @GetMapping("/email")
    public ResponseEntity<UserResponse> getUserByEmail(@RequestParam String email) {
        return ResponseEntity.of(userService.getUserByEmail(email).map(UserResponse::from));
    }
}
