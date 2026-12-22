<div align="center">

<img src="docs/images/banner.svg" alt="Simple Service — Spring Boot Katmanlı Mimari Eğitim Platformu" width="100%">

### Spring Boot ile katmanlı mimariyi **çalışan, test edilmiş ve belgelenmiş** gerçek bir projeden öğrenin.

[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://adoptium.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.16-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white)](https://www.thymeleaf.org/)
[![Database](https://img.shields.io/badge/H2%20%C2%B7%20MySQL%20%C2%B7%20PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)](#-veritaban%C4%B1-profilleri)
<br>
[![Tests](https://img.shields.io/badge/Testler-38%20ge%C3%A7iyor-22C55E?style=for-the-badge&logo=junit5&logoColor=white)](#-test-stratejisi)
[![License](https://img.shields.io/badge/Lisans-E%C4%9Fitim-64748B?style=for-the-badge)](#-lisans)
[![PRs Welcome](https://img.shields.io/badge/PR-Bekleniyor-6366F1?style=for-the-badge&logo=github&logoColor=white)](#-katkıda-bulunma)

[**5 Dakikada Başla**](#-5-dakikada-başla) ·
[**Mimari**](#-mimari) ·
[**REST API**](#-rest-api-referansı) ·
[**Öğrenme Yol Haritası**](#-öğrenme-yol-haritası) ·
[**Kavram Sözlüğü**](#-kavram-sözlüğü)

</div>

---

## 📑 İçindekiler

- [Neden bu proje?](#-neden-bu-proje)
- [Ekran Görüntüleri](#-ekran-görüntüleri)
- [5 Dakikada Başla](#-5-dakikada-başla)
- [Mimari](#-mimari)
- [Proje Yapısı](#-proje-yapısı)
- [Katman Katman Derinlemesine](#-katman-katman-derinlemesine)
- [REST API Referansı](#-rest-api-referansı)
- [Web Arayüzü](#-web-arayüzü)
- [Veritabanı Profilleri](#-veritabanı-profilleri)
- [Test Stratejisi](#-test-stratejisi)
- [Öğrenme Yol Haritası](#-öğrenme-yol-haritası)
- [Kavram Sözlüğü](#-kavram-sözlüğü)
- [Uygulanan İyi Pratikler ve Sık Yapılan Hatalar](#-uygulanan-i̇yi-pratikler)
- [Sorun Giderme ve SSS](#-sorun-giderme)
- [Katkıda Bulunma](#-katkıda-bulunma)
- [Lisans](#-lisans)

---

## 🎯 Neden bu proje?

Çoğu eğitim projesi ya "Hello World" düzeyinde kalır ya da öğrenciyi yüzlerce sınıfın içinde kaybeder. **Simple Service** ikisinin arasındadır: tek bir alan modeli (`User`) üzerinde, kurumsal projelerde her gün karşılaşacağınız tüm temel kararları **gerçek kodla** gösterir.

**Kimler için?**

- Java bilen ve Spring Boot'a başlamak isteyen geliştiriciler
- "Controller'a ne yazılır, Service'e ne yazılır?" sorusuna net cevap arayanlar
- Mülakata hazırlanan junior / mid-level backend geliştiriciler
- Derslerinde hazır, test edilmiş bir örnek proje arayan eğitmenler

**Bu projeyi bitirdiğinizde şunları yapabileceksiniz:**

| Konu | Kazanım |
|------|---------|
| 🏗️ Katmanlı mimari | Controller, Service, Repository ve Entity sorumluluklarını ayırmak |
| 🧬 Generics | `BaseEntity`, `BaseRepository`, `BaseService` ile tekrar eden CRUD kodunu ortadan kaldırmak |
| 🛡️ Güvenli API | DTO kullanarak *mass assignment* açığını kapatmak, `@Valid` ile istekleri doğrulamak |
| 🚦 Hata yönetimi | REST için RFC 9457 `ProblemDetail`, web arayüzü için flash mesaj + hata sayfası kurmak |
| 💾 Veri erişimi | Spring Data JPA türetilmiş sorguları, sayfalama ve `@Transactional` kullanmak |
| 🖥️ Sunucu taraflı arayüz | Thymeleaf ile Post/Redirect/Get desenini uygulamak |
| 🧪 Test | Mockito birim testleri ve MockMvc + H2 entegrasyon testleri yazmak |
| ⚙️ Yapılandırma | Spring Profile'ları ile H2, MySQL ve PostgreSQL arasında tek ayarla geçiş yapmak |

> [!TIP]
> Uygulamanın kendisi de bir eğitim aracıdır: her sayfanın altında **"Bu sayfada neler oluyor?"** paneli, o sayfanın arkasında çalışan sınıfları ve metotları anlatır.

---

## 📸 Ekran Görüntüleri

<table>
  <tr>
    <td width="50%" align="center">
      <img src="docs/images/home-hero.png" alt="Ana sayfa" width="100%"><br>
      <sub><b>Ana Sayfa</b> — istatistikler, mimari akış ve öğrenme yol haritası</sub>
    </td>
    <td width="50%" align="center">
      <img src="docs/images/users.png" alt="Kullanıcı listesi" width="100%"><br>
      <sub><b>Kullanıcı Yönetimi</b> — arama, sayfalama, düzenleme ve silme</sub>
    </td>
  </tr>
  <tr>
    <td width="50%" align="center">
      <img src="docs/images/form.png" alt="Kullanıcı düzenleme formu" width="100%"><br>
      <sub><b>Düzenleme Formu</b> — DTO bağlama ve eğitim paneli</sub>
    </td>
    <td width="50%" align="center">
      <img src="docs/images/error.png" alt="404 hata sayfası" width="100%"><br>
      <sub><b>Hata Sayfası</b> — merkezi hata yönetimi</sub>
    </td>
  </tr>
</table>

<details>
<summary><b>📱 Mobil görünüm</b></summary>
<br>
<p align="center"><img src="docs/images/mobile.png" alt="Mobil görünüm" width="320"></p>
</details>

<details>
<summary><b>🖼️ Ana sayfanın tam görünümü</b> (mimari, REST API ve kavram kartları)</summary>
<br>
<p align="center"><img src="docs/images/home.png" alt="Ana sayfa tam görünüm" width="100%"></p>
</details>

---

## 🚀 5 Dakikada Başla

**Gereksinimler:** Sadece **Java 17+**. Maven gerekmez (Maven Wrapper projeyle gelir), veritabanı kurulumu gerekmez (H2 gömülüdür).

```bash
git clone https://github.com/unknown1fsh/simple-service.git
cd simple-service
./mvnw spring-boot:run
```

Windows (PowerShell / CMD):

```powershell
.\mvnw.cmd spring-boot:run
```

Ardından tarayıcıda açın: **http://localhost:8080** 🎉

| Adres | Ne var? |
|-------|---------|
| http://localhost:8080 | Eğitim platformu ana sayfası |
| http://localhost:8080/users/view | Kullanıcı yönetimi |
| http://localhost:8080/users | REST API (JSON) |
| http://localhost:8080/h2-console | H2 veritabanı konsolu |

> [!NOTE]
> **H2 konsolu bağlantı bilgileri:** JDBC URL `jdbc:h2:mem:simple_service` · Kullanıcı `sa` · Parola *(boş)*.
> H2 bellek içi çalışır; uygulama kapanınca veriler silinir.

Testleri çalıştırmak için:

```bash
./mvnw test
```

> [!IMPORTANT]
> Varsayılan profil `application.properties` içindeki `spring.profiles.active=h2` satırıyla belirlenir. Testler ise `@ActiveProfiles("h2")` sayesinde bu ayardan bağımsız olarak **her zaman** H2 ile çalışır.

---

## 🏛️ Mimari

### Katmanlar ve istek akışı

```mermaid
flowchart TB
    subgraph Istemci["İstemci"]
        B["🌐 Tarayıcı<br/>(HTML formları)"]
        R["🔌 REST istemcisi<br/>(curl, Postman, React)"]
    end

    subgraph Controller["Controller Katmanı"]
        VC["UserViewController<br/>Thymeleaf sayfaları"]
        AC["UserController<br/>JSON REST API"]
        DTO["UserRequest / UserResponse<br/>DTO + Bean Validation"]
    end

    subgraph Hata["Hata Yönetimi"]
        VEH["ViewExceptionHandler<br/>flash mesaj / error.html"]
        AEH["ApiExceptionHandler<br/>RFC 9457 ProblemDetail"]
    end

    subgraph Service["Service Katmanı"]
        US["UserServiceImpl<br/>iş kuralları + @Transactional"]
        BS["BaseServiceImpl<br/>generic CRUD"]
    end

    subgraph Repository["Repository Katmanı"]
        UR["UserRepository<br/>Spring Data JPA"]
    end

    DB[("🗄️ Veritabanı<br/>app_user")]

    B --> VC
    R --> AC
    AC <--> DTO
    VC <--> DTO
    VC --> US
    AC --> US
    US --> BS
    US --> UR
    UR --> DB
    VC -. hata .-> VEH
    AC -. hata .-> AEH
```

| Katman | Sorumluluk | Yapmaz |
|--------|------------|--------|
| **Controller** | HTTP isteğini alır, DTO'ya bağlar, service'i çağırır, doğru durum kodunu / sayfayı döner | İş kuralı içermez, repository'ye doğrudan erişmez |
| **Service** | Tüm iş kuralları, doğrulama ve transaction sınırları | HTTP, HTML veya JSON bilmez |
| **Repository** | Veritabanı erişimi (Spring Data JPA) | İş kuralı içermez |
| **Entity** | Tablo yapısı, kısıtlar ve zaman damgaları | Dış dünyaya (API'ye) doğrudan açılmaz |

### Bir isteğin yolculuğu: `POST /users`

```mermaid
sequenceDiagram
    autonumber
    actor C as İstemci
    participant UC as UserController
    participant S as UserServiceImpl
    participant R as UserRepository
    participant DB as Veritabanı
    participant H as ApiExceptionHandler

    C->>UC: POST /users {"name","email"}
    Note over UC: @Valid UserRequest<br/>(trim + @NotBlank, @Email, @Size)
    UC->>S: save(request.toEntity())
    S->>S: validateUser() + id kontrolü
    S->>R: findByEmail(email)
    R->>DB: SELECT ... WHERE email = ?

    alt Email boşta
        DB-->>R: kayıt yok
        S->>R: save(user)
        R->>DB: INSERT INTO app_user
        DB-->>R: id = 1
        S-->>UC: User
        UC-->>C: 201 Created + Location: /users/1
    else Email kullanımda
        DB-->>R: mevcut kayıt
        S-->>H: EmailAlreadyInUseException
        H-->>C: 409 Conflict (ProblemDetail)
    end
```

### Generic temel sınıflar

```mermaid
classDiagram
    direction LR
    class BaseEntity~ID~ {
        <<abstract>>
        -ID id
        -LocalDateTime createdAt
        -LocalDateTime updatedAt
        #onCreate()
        #onUpdate()
        +equals(Object) boolean
        +hashCode() int
    }
    class User {
        -String name
        -String email
    }
    class BaseRepository~T, ID~ {
        <<interface>>
    }
    class UserRepository {
        <<interface>>
        +findByEmail(String) Optional~User~
        +findByNameContainingIgnoreCase(String, Pageable) Page~User~
    }
    class BaseService~T, ID~ {
        <<interface>>
        +save(T) T
        +findAll() List~T~
        +findById(ID) T
        +update(ID, T) T
        +delete(ID) boolean
        +count() long
    }
    class BaseServiceImpl~T, ID, R~ {
        <<abstract>>
        #R repository
        #validateBeforeSave(T)
        #validateBeforeUpdate(ID, T)
    }
    class UserService {
        <<interface>>
        +getUserByEmail(String) Optional~User~
        +findAll(Pageable) Page~User~
    }
    class UserServiceImpl

    BaseEntity <|-- User
    BaseRepository <|-- UserRepository
    BaseService <|-- UserService
    BaseService <|.. BaseServiceImpl
    BaseServiceImpl <|-- UserServiceImpl
    UserService <|.. UserServiceImpl
    UserServiceImpl --> UserRepository
```

### Veri modeli

```mermaid
erDiagram
    APP_USER {
        bigint id PK "IDENTITY, otomatik artan"
        varchar_100 name "NOT NULL"
        varchar_150 email UK "NOT NULL, uk_app_user_email"
        timestamp created_at "NOT NULL, idx_app_user_created_at"
        timestamp updated_at "NOT NULL, idx_app_user_updated_at"
    }
```

---

## 🗂️ Proje Yapısı

```text
simple-service
├── pom.xml                                   # Spring Boot 3.5.16, Java 17 bağımlılıkları
├── docs/images/                              # README görselleri
└── src
    ├── main
    │   ├── java/com/example/simple_service
    │   │   ├── SimpleServiceApplication.java # Giriş noktası + veritabanı hazırlama dinleyicisi
    │   │   ├── config/database/              # Harici DB'yi açılışta otomatik oluşturma
    │   │   │   ├── DatabaseBootstrapListener.java # Spring context'ten önce çalışır
    │   │   │   ├── DatabaseProvisioner.java  # "yoksa oluştur" mantığı
    │   │   │   ├── DatabaseTarget.java       # JDBC URL çözümleme + güvenli DB adı kontrolü
    │   │   │   ├── DatabaseVendor.java       # MySQL / PostgreSQL farkları
    │   │   │   └── DatabaseAdmin*.java       # JDBC yönetim bağlantısı (arayüz + fabrika)
    │   │   ├── controller/
    │   │   │   ├── UserController.java       # REST API (JSON)
    │   │   │   └── UserViewController.java   # Thymeleaf sayfaları
    │   │   ├── dto/
    │   │   │   ├── UserRequest.java          # Giriş DTO'su (record + Bean Validation)
    │   │   │   └── UserResponse.java         # Çıkış DTO'su
    │   │   ├── entity/
    │   │   │   ├── base/BaseEntity.java      # id, createdAt, updatedAt, equals/hashCode
    │   │   │   └── User.java                 # app_user tablosu
    │   │   ├── exception/
    │   │   │   ├── ApiExceptionHandler.java  # REST → ProblemDetail
    │   │   │   ├── ViewExceptionHandler.java # Web → flash mesaj / error.html
    │   │   │   └── EmailAlreadyInUseException.java
    │   │   ├── repository/
    │   │   │   ├── base/BaseRepository.java  # @NoRepositoryBean generic arayüz
    │   │   │   └── UserRepository.java       # Türetilmiş sorgular
    │   │   └── service/
    │   │       ├── base/BaseService.java     # Generic CRUD sözleşmesi
    │   │       ├── base/BaseServiceImpl.java # Generic CRUD + @Transactional
    │   │       ├── UserService.java
    │   │       └── impl/UserServiceImpl.java # Tüm iş kuralları burada
    │   └── resources
    │       ├── application.properties        # Ortak ayarlar + aktif profil
    │       ├── application-h2.properties     # Varsayılan, kurulumsuz
    │       ├── application-mysql.properties
    │       ├── application-postgresql.properties
    │       ├── static/css, static/js         # Tema ve etkileşimler (HTML içinde CSS/JS yok)
    │       └── templates/                    # layout, index, users/list, users/form, error
    └── test/java/com/example/simple_service  # 38 test: birim + entegrasyon
```

---

## 🔬 Katman Katman Derinlemesine

### 1️⃣ Entity — `BaseEntity` ve `User`

Tüm entity'lerin ortak alanları (`id`, `createdAt`, `updatedAt`) tek bir generic üst sınıfta toplanır. Zaman damgaları JPA yaşam döngüsü metotlarıyla otomatik doldurulur.

```java
@Getter
@Setter
@MappedSuperclass
public abstract class BaseEntity<ID extends Serializable> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private ID id;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() { /* createdAt ve updatedAt = şimdi */ }
}
```

> [!WARNING]
> **Neden `@Data` yok?** Lombok `@Data` tüm alanlar üzerinden `equals/hashCode` üretir. Entity kaydedilince `id` değiştiği için `hashCode` da değişir ve nesne `HashSet` içinde "kaybolur". Bu projede eşitlik ID'ye göre, `hashCode` ise sınıfa göre hesaplanır; Hibernate proxy'leri için `Hibernate.getClassLazy(...)` kullanılır.

### 2️⃣ Repository — Sıfır SQL ile sorgu

```java
@Repository
public interface UserRepository extends BaseRepository<User, Long> {

    Optional<User> findByEmail(String email);

    Page<User> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
```

Spring Data JPA, metot adını okuyarak sorguyu kendisi üretir: `findByNameContainingIgnoreCase` → büyük/küçük harf duyarsız `LIKE '%...%'` + sayfalama.

### 3️⃣ Service — İş kurallarının tek adresi

```java
@Override
@Transactional
public User save(User user) {
    validateUser(user);

    if (user.getId() != null) {
        throw new IllegalArgumentException("Yeni kullanıcı kaydında ID belirtilemez!");
    }

    Optional<User> existingUser = repository.findByEmail(user.getEmail().trim());
    if (existingUser.isPresent()) {
        throw new EmailAlreadyInUseException("Bu email adresi zaten kullanılıyor: " + user.getEmail().trim());
    }

    user.setEmail(user.getEmail().trim());
    user.setName(user.getName().trim());
    return super.save(user);
}
```

**Neden böyle?** Web formu da REST API de aynı `save()` metodunu kullanır. Kural tek yerde olduğu için iki kanal asla birbirinden farklı davranmaz. Okuma metotları `@Transactional(readOnly = true)` ile işaretlenir.

### 4️⃣ DTO — API sözleşmesi

```java
public record UserRequest(
        @NotBlank(message = "Kullanıcı adı boş olamaz!")
        @Size(max = 100, message = "Kullanıcı adı en fazla 100 karakter olabilir!")
        String name,

        @NotBlank(message = "Email adresi boş olamaz!")
        @Email(message = "Geçersiz email formatı!")
        @Size(max = 150, message = "Email adresi en fazla 150 karakter olabilir!")
        String email
) {
    public UserRequest {               // compact constructor: doğrulamadan önce temizle
        name = name == null ? null : name.trim();
        email = email == null ? null : email.trim();
    }
}
```

**Neden böyle?** Entity'yi doğrudan `@RequestBody` olarak almak, istemcinin `id` gönderip başka bir kaydın üzerine yazmasına izin verir (*mass assignment*). `UserRequest` yalnızca `name` ve `email` taşır; dışarıdan gelen `id` yok sayılır.

### 5️⃣ Controller — İnce ve okunabilir

```java
@PostMapping
public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request) {
    User savedUser = userService.save(request.toEntity());

    URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(savedUser.getId())
            .toUri();

    return ResponseEntity.created(location).body(UserResponse.from(savedUser));
}

@GetMapping("/{id}")
public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
    return ResponseEntity.of(userService.findByIdOptional(id).map(UserResponse::from));
}
```

### 6️⃣ Hata Yönetimi — İki kanal, iki strateji

```java
@RestControllerAdvice(assignableTypes = UserController.class)
public class ApiExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(EmailAlreadyInUseException.class)
    public ProblemDetail handleEmailAlreadyInUse(EmailAlreadyInUseException ex) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }
    // IllegalArgumentException → 400, DataIntegrityViolationException → 409,
    // @Valid hatası → 400 + "errors", diğer her şey → 500 (ayrıntı loglanır, istemciye sızmaz)
}
```

| Kanal | Handler | Davranış |
|-------|---------|----------|
| REST (`UserController`) | `ApiExceptionHandler` | JSON `ProblemDetail`, doğru HTTP durum kodu |
| Web (`UserViewController`) | `ViewExceptionHandler` | Kullanıcı hatası → flash mesajla listeye dönüş; beklenmeyen hata → `error.html` (HTTP 500) |

> [!NOTE]
> Beklenmeyen web hatalarında listeye yönlendirme **yapılmaz**. Liste sayfası da hata veriyorsa (ör. veritabanı kapalıysa) bu, sonsuz yönlendirme döngüsüne yol açardı.

---

## 🔌 REST API Referansı

Taban adres: `http://localhost:8080/users` · CORS izni: `http://localhost:3000`

| Metot | Uç nokta | Açıklama | Başarı | Hata |
|-------|----------|----------|--------|------|
| `POST` | `/users` | Yeni kullanıcı oluşturur | `201` + `Location` | `400`, `409` |
| `GET` | `/users` | Tüm kullanıcıları listeler | `200` | — |
| `GET` | `/users/{id}` | ID ile kullanıcı getirir | `200` | `404` |
| `PUT` | `/users/{id}` | Ad ve email günceller | `200` | `400`, `404`, `409` |
| `DELETE` | `/users/{id}` | Kullanıcıyı siler | `204` | `404` |
| `GET` | `/users/email?email=` | Email ile tam eşleşme arar | `200` | `404` |

<details open>
<summary><b>📮 curl örnekleri</b></summary>

```bash
# Oluştur
curl -i -X POST http://localhost:8080/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Ada Yılmaz","email":"ada@example.com"}'

# Listele
curl http://localhost:8080/users

# ID ile getir
curl http://localhost:8080/users/1

# Email ile getir
curl "http://localhost:8080/users/email?email=ada@example.com"

# Güncelle
curl -X PUT http://localhost:8080/users/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Ada Yılmaz","email":"ada.yilmaz@example.com"}'

# Sil
curl -i -X DELETE http://localhost:8080/users/1
```

</details>

**Başarılı yanıt (`201 Created`):**

```json
{
  "id": 1,
  "name": "Ada Yılmaz",
  "email": "ada@example.com",
  "createdAt": "2026-12-22T18:40:48.162323",
  "updatedAt": "2026-12-22T18:40:48.162323"
}
```

**Doğrulama hatası (`400 Bad Request`):**

```json
{
  "type": "about:blank",
  "title": "Bad Request",
  "status": 400,
  "detail": "İstek doğrulanamadı.",
  "instance": "/users",
  "errors": {
    "email": "Geçersiz email formatı!",
    "name": "Kullanıcı adı boş olamaz!"
  }
}
```

**Email çakışması (`409 Conflict`):**

```json
{
  "type": "about:blank",
  "title": "Conflict",
  "status": 409,
  "detail": "Bu email adresi zaten kullanılıyor: ada@example.com",
  "instance": "/users"
}
```

---

## 🖥️ Web Arayüzü

| Yol | Metot | Açıklama |
|-----|-------|----------|
| `/` | GET | Ana sayfa: istatistik, mimari akış, yol haritası, API tablosu |
| `/users/view` | GET | Liste. Parametreler: `id`, `name`, `email`, `page`, `size` (15 / 30 / 50 / 100) |
| `/users/form` | GET | Yeni kullanıcı formu |
| `/users/form?id={id}` | GET | Düzenleme formu |
| `/users/save` | POST | Yeni kullanıcıyı kaydeder |
| `/users/update/{id}` | POST | Kullanıcıyı günceller |
| `/users/delete/{id}` | POST | Kullanıcıyı siler |

**Arama önceliği:** ID → İsim (kısmi eşleşme, sayfalı) → Email (tam eşleşme). Geçersiz `page`/`size` değerleri güvenli varsayılanlara çekilir; var olmayan bir sayfa istenirse son geçerli sayfaya yönlendirilir.

### Post/Redirect/Get (PRG)

```mermaid
sequenceDiagram
    actor U as Kullanıcı
    participant B as Tarayıcı
    participant C as UserViewController
    U->>B: Formu gönder
    B->>C: POST /users/save
    C->>C: userService.save(...)
    C-->>B: 302 Redirect /users/view<br/>(flash: successMessage)
    B->>C: GET /users/view
    C-->>B: 200 Liste + başarı mesajı
    Note over U,B: Sayfa yenilense bile form ikinci kez gönderilmez
```

Kayıt başarısız olursa kullanıcı, girdiği değerler korunmuş şekilde (flash attribute) forma geri döner ve hata mesajını görür.

---

## 💾 Veritabanı Profilleri

| | `h2` (varsayılan) | `mysql` | `postgresql` |
|---|---|---|---|
| Kurulum | Gerekmez | MySQL 8+ | PostgreSQL 12+ |
| Veri kalıcılığı | Bellek içi, kapanınca silinir | Kalıcı | Kalıcı |
| Şema | `create-drop` | `update` | `update` |
| Parola | — | `MYSQL_PASSWORD` | `POSTGRES_PASSWORD` |
| Veritabanı | `simple_service` (bellekte) | `simple_service` | `simple_service_db` |

```bash
# PostgreSQL ile çalıştır (Linux / macOS)
export POSTGRES_PASSWORD=parolaniz
./mvnw spring-boot:run -Dspring-boot.run.profiles=postgresql

# MySQL ile çalıştır (Windows PowerShell)
$env:MYSQL_PASSWORD="parolaniz"
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=mysql"
```

> [!TIP]
> **Veritabanını elle oluşturmanıza gerek yok.** Harici bir profil seçildiğinde `DatabaseBootstrapListener`, uygulama ayağa kalkmadan önce sunucuya bağlanır ve veritabanı yoksa oluşturur. Güvenlik için `DatabaseTarget`, yalnızca `[A-Za-z0-9_]` karakterlerinden oluşan veritabanı adlarını kabul eder.

Ortak yapılandırmada bilinçli kararlar:

- `spring.jpa.open-in-view=false` → veritabanı erişimi yalnızca service transaction'ı içinde olur.
- `server.servlet.session.tracking-modes=cookie` → oturum kimliği URL'e (`;jsessionid=`) yazılmaz.
- SQL parametre loglama kapalıdır; kişisel veri loglara düşmez.

---

## 🧪 Test Stratejisi

```mermaid
flowchart BT
    U["🧩 Birim testleri<br/>Mockito · hızlı · izole"] --> I["🔗 Entegrasyon testleri<br/>MockMvc + H2 · gerçek Spring bağlamı"]
    I --> S["🚀 Bağlam testi<br/>uygulama ayağa kalkıyor mu?"]
```

| Test sınıfı | Tür | Sayı | Ne doğrular? |
|-------------|-----|:----:|--------------|
| `UserServiceImplTest` | Birim (Mockito) | 9 | Trim, email çakışması, dışarıdan ID reddi, geçersiz email, boş isim, güncelleme kuralları |
| `UserControllerIntegrationTest` | MockMvc + H2 | 9 | 201 + `Location`, mass assignment koruması, 400 alan hataları, 409, 404, bozuk JSON |
| `UserViewControllerIntegrationTest` | MockMvc + H2 | 12 | Sayfaların render edilmesi, düzenleme linki, sayfalama, PRG akışları, form geri dolumu |
| `BaseEntityEqualityTest` | JPA + H2 | 2 | Hibernate proxy ile yüklenmiş entity'nin eşitliği ve `HashSet` davranışı |
| `DatabaseProvisionerTests` | Birim | 5 | Veritabanı otomatik oluşturma ve güvenli ad kontrolü |
| `SimpleServiceApplicationTests` | Bağlam | 1 | Uygulamanın H2 ile ayağa kalkması |
| **Toplam** | | **38** | |

```bash
./mvnw test                               # tüm testler
./mvnw test -Dtest=UserServiceImplTest    # tek bir test sınıfı
```

---

## 🗺️ Öğrenme Yol Haritası

Kodu aşağıdaki sırayla okuyun; her adımda ilgili dosyayı açın ve testini inceleyin.

- [ ] **1. `BaseEntity` & `User`** — `@MappedSuperclass`, yaşam döngüsü metotları, JPA'ya uygun `equals/hashCode`
- [ ] **2. `BaseRepository` & `UserRepository`** — `@NoRepositoryBean`, türetilmiş sorgular
- [ ] **3. `BaseService` & `BaseServiceImpl`** — generic CRUD, `@Transactional(readOnly = true)`
- [ ] **4. `UserServiceImpl`** — iş kuralları, `EmailAlreadyInUseException`
- [ ] **5. `UserRequest` & `UserResponse`** — record, Bean Validation, mass assignment
- [ ] **6. `UserController` & `UserViewController`** — REST ve Thymeleaf farkı, PRG
- [ ] **7. `ApiExceptionHandler` & `ViewExceptionHandler`** — `ProblemDetail`, kapsamlı (`assignableTypes`) advice
- [ ] **8. `src/test`** — Mockito ve MockMvc ile test yazımı

### 🏋️ Ödevler

<details>
<summary><b>🟢 Başlangıç</b></summary>

- [ ] `User` entity'sine `phone` alanı ekleyin: entity → DTO → service doğrulaması → form → liste → test.
- [ ] Ana sayfadaki istatistik kartlarına "bugün eklenen kullanıcı sayısı"nı ekleyin (ipucu: `createdAt` ile türetilmiş sorgu).
- [ ] `UserServiceImplTest` içine, 100 karakterden uzun isim için bir test yazın.

</details>

<details>
<summary><b>🟡 Orta</b></summary>

- [ ] `GET /users` uç noktasına `page` ve `size` desteği ekleyip `Page<UserResponse>` döndürün.
- [ ] `Base*` sınıflarını yeniden kullanarak ikinci bir alan modeli (`Product`) ekleyin; ne kadar az kod yazdığınıza dikkat edin.
- [ ] Email adreslerini kaydetmeden önce küçük harfe çevirin ve bunun etkilerini testlerle güvenceye alın.

</details>

<details>
<summary><b>🔴 İleri</b></summary>

- [ ] `ddl-auto` yerine Flyway ile sürümlenmiş veritabanı migration'larına geçin.
- [ ] Spring Security ekleyip silme işlemini yalnızca `ADMIN` rolüne açın (formlarda CSRF token'ı unutmayın).
- [ ] `BaseEntity`'ye `@Version` ile iyimser kilitleme (optimistic locking) ekleyin ve eşzamanlı güncellemeyi test edin.
- [ ] Testcontainers ile PostgreSQL üzerinde çalışan bir entegrasyon testi yazın.

</details>

---

## 📚 Kavram Sözlüğü

<details>
<summary><b>Dependency Injection (Bağımlılık Enjeksiyonu)</b></summary>

Sınıflar ihtiyaç duydukları nesneleri kendileri oluşturmaz; Spring onları **constructor** üzerinden verir. Bu projede tüm bağımlılıklar `final` alanlara constructor ile enjekte edilir. Böylece sınıflar değişmez olur ve birim testlerde Mockito ile kolayca taklit edilir.

</details>

<details>
<summary><b>Generics</b></summary>

`BaseEntity<ID>`, `BaseRepository<T, ID>` ve `BaseServiceImpl<T, ID, R>` tip güvenliğini koruyarak ortak kodu tek yerde toplar. Yeni bir entity eklediğinizde CRUD'u yeniden yazmazsınız; sadece o entity'ye özgü kuralları eklersiniz.

</details>

<details>
<summary><b>@Transactional</b></summary>

Bir metodu veritabanı işlemi (transaction) içinde çalıştırır; çalışma zamanı hatasında değişiklikler geri alınır. Okuma metotlarındaki `readOnly = true`, Hibernate'in değişiklik takibi maliyetini azaltır.

</details>

<details>
<summary><b>DTO ve Mass Assignment</b></summary>

DTO (Data Transfer Object), API'nin dış dünyaya açtığı sözleşmedir. Entity'yi doğrudan istek gövdesi olarak almak, istemcinin değiştirmemesi gereken alanları (`id`, `createdAt`) da göndermesine izin verir. `UserRequest` yalnızca izin verilen alanları taşır.

</details>

<details>
<summary><b>Bean Validation</b></summary>

`@NotBlank`, `@Email`, `@Size` gibi anotasyonlar, `@Valid` ile birlikte istek controller metoduna girmeden önce denetlenir. Hata olursa `ApiExceptionHandler` alan bazlı mesajlarla `400` döner.

</details>

<details>
<summary><b>ProblemDetail (RFC 9457)</b></summary>

HTTP API hataları için standart JSON formatıdır (`type`, `title`, `status`, `detail`, `instance`). İstemciler her API'de farklı hata formatıyla uğraşmak zorunda kalmaz.

</details>

<details>
<summary><b>Post/Redirect/Get (PRG)</b></summary>

Form gönderimi (POST) sonrasında HTML döndürmek yerine başka bir sayfaya yönlendirme (302) yapılır. Kullanıcı sayfayı yenilediğinde form tekrar gönderilmez. Mesajlar `RedirectAttributes` flash attribute'larıyla taşınır.

</details>

<details>
<summary><b>Open Session In View</b></summary>

Spring Boot varsayılan olarak veritabanı oturumunu view render edilene kadar açık tutar; bu, şablonlarda fark edilmeden SQL çalışmasına yol açabilir. Bu projede `spring.jpa.open-in-view=false` ile kapatılmıştır.

</details>

<details>
<summary><b>JPA'da equals / hashCode</b></summary>

Entity'nin ID'si kayıt anında değiştiği için `hashCode` ID'ye bağlı olmamalıdır. Doğru yaklaşım: eşitlik ID'ye göre, `hashCode` sınıfa göre. Hibernate proxy'leri gerçek sınıfın alt sınıfı olduğundan sınıf karşılaştırması `Hibernate.getClassLazy(...)` ile yapılır.

</details>

<details>
<summary><b>Türetilmiş Sorgular (Derived Queries)</b></summary>

Spring Data JPA, `findByNameContainingIgnoreCase` gibi metot adlarını ayrıştırarak SQL'i otomatik üretir. Basit sorgular için `@Query` yazmaya gerek kalmaz.

</details>

---

## ✅ Uygulanan İyi Pratikler

- ✅ Controller'larda iş mantığı yok; tüm kurallar `UserServiceImpl` içinde
- ✅ API'de entity yerine DTO (`UserRequest` / `UserResponse`)
- ✅ İstek doğrulama: Bean Validation + service kuralları
- ✅ Standart hata formatı: `ProblemDetail`; ayrıntılar loglanır, istemciye sızmaz
- ✅ Email benzersizliği hem service'te hem veritabanı kısıtında (`uk_app_user_email`)
- ✅ Constructor injection, `final` bağımlılıklar
- ✅ `@Transactional` sınırları service katmanında
- ✅ Spring Boot BOM ile yönetilen bağımlılık sürümleri
- ✅ HTML içinde CSS/JS yok; statik dosyalar ayrı
- ✅ 38 otomatik test

### ⚠️ Sık Yapılan Hatalar (ve bu projede nasıl önlendiği)

| Hata | Sonucu | Bu projedeki çözüm |
|------|--------|--------------------|
| Controller'dan entity döndürmek / almak | Mass assignment, istenmeyen alanların sızması | DTO'lar |
| Entity'de Lombok `@Data` | Değişen `hashCode`, `HashSet` hataları | `@Getter/@Setter` + elle yazılmış `equals/hashCode` |
| İş kuralını controller'a yazmak | Web ve API farklı davranır | Kurallar yalnızca service'te |
| Her hatayı yakalayıp aynı sayfaya yönlendirmek | Sonsuz yönlendirme döngüsü | `ViewExceptionHandler` beklenmeyen hatada `error.html` gösterir |
| REST hatalarında HTML/redirect dönmek | İstemci hatayı anlayamaz | Kapsamlı (`assignableTypes`) `ApiExceptionHandler` |
| SQL parametrelerini loglamak | Kişisel veri loglara düşer | Varsayılan olarak kapalı |
| Sayım için tüm tabloyu çekmek | Gereksiz bellek ve sorgu | `userService.count()` |

---

## 🛠️ Sorun Giderme

<details>
<summary><b>Port 8080 kullanımda</b></summary>

Başka bir port ile başlatın:

```bash
./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
```

</details>

<details>
<summary><b>PostgreSQL / MySQL profilinde "Could not resolve placeholder POSTGRES_PASSWORD"</b></summary>

Parola ortam değişkeni tanımlı değildir. `POSTGRES_PASSWORD` (veya `MYSQL_PASSWORD`) değişkenini tanımlayıp yeniden başlatın. Veritabanı sunucusunun çalıştığından ve kullanıcının `CREATE DATABASE` yetkisi olduğundan emin olun.

</details>

<details>
<summary><b>"invalid target release: 17" / Java sürüm hatası</b></summary>

`java -version` çıktısının 17 veya üzeri olduğundan emin olun ve `JAVA_HOME` değişkenini doğru JDK'ya yönlendirin.

</details>

<details>
<summary><b>Uygulama açılıyor ama verilerim kayboluyor</b></summary>

Varsayılan `h2` profili bellek içi çalışır ve uygulama kapanınca veriler silinir. Kalıcı veri için `mysql` veya `postgresql` profilini kullanın.

</details>

### ❓ SSS

<details>
<summary><b>Neden hem REST API hem Thymeleaf var?</b></summary>

Aynı service katmanının iki farklı sunum kanalına nasıl hizmet ettiğini göstermek için. Kurallar tek yerde olduğu için iki kanal da aynı davranır.

</details>

<details>
<summary><b>Production'da kullanabilir miyim?</b></summary>

Proje eğitim amaçlıdır. Production için en azından şunları ekleyin: kimlik doğrulama (Spring Security), Flyway/Liquibase migration'ları, derlenmiş Tailwind CSS (Play CDN yerine), `spring.thymeleaf.cache=true` ve kapalı H2 konsolu.

</details>

<details>
<summary><b>Neden <code>findById</code> null döndürüyor da exception fırlatmıyor?</b></summary>

`BaseService` hem `findById` (null döner) hem `findByIdOptional` (Optional döner) sunar; iki yaklaşımı karşılaştırabilmeniz için. REST controller'da `Optional` tercih edilir: `ResponseEntity.of(...)` boş Optional'ı otomatik olarak `404`'e çevirir.

</details>

---

## 🤝 Katkıda Bulunma

Katkılarınızı bekliyoruz! Hata düzeltmesi, yeni bir eğitim örneği ya da daha iyi bir açıklama — hepsi değerli.

1. Repoyu **fork**'layın
2. Yeni bir branch açın: `git checkout -b ozellik/harika-fikir`
3. Değişikliğinizi yapın ve **testleri çalıştırın**: `./mvnw test`
4. Commit'leyin: `git commit -m "feat: harika fikir"`
5. Push edin ve bir **Pull Request** açın

> [!TIP]
> Yeni bir özellik eklerken eğitim değerini koruyun: kodun yanına *neden* öyle yazıldığını anlatan kısa bir açıklama ve en az bir test ekleyin.

---

## 📝 Lisans

Bu proje eğitim ve kişisel kullanım amaçlıdır. İstediğiniz gibi kullanabilir, derslerinizde paylaşabilir ve geliştirebilirsiniz.

---

<div align="center">

### ⭐ Bu proje işinize yaradıysa yıldız vermeyi unutmayın!

Yıldızlar projenin daha fazla öğrenciye ulaşmasını sağlar.

**Simple Service** · Spring Boot 3.5 · Java 17 · Thymeleaf

[⬆ Başa dön](#)

</div>
