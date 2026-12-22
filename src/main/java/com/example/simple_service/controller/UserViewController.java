package com.example.simple_service.controller;

import com.example.simple_service.dto.UserRequest;
import com.example.simple_service.entity.User;
import com.example.simple_service.service.UserService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

//TODO: UserViewController - Thymeleaf View Controller Sınıfı
// Bu sınıf, User entity'si için Thymeleaf template'leri ile web sayfalarını yönetir.
// @Controller anotasyonu ile bu sınıfın bir Spring MVC controller olduğu belirtilir (REST controller'dan farklı olarak view döndürür).
// Thymeleaf Template Engine: Server-side rendering yapar, HTML template'leri render eder, Model verilerini template'lere aktarır.
// Dependency Injection: Constructor injection ile UserService enjekte edilir (best practice).
// Model ve View: Model sınıfı ile veriler template'lere aktarılır, String dönen metodlar template adını belirtir.
// Pagination (Sayfalama): Page ve Pageable kullanılarak büyük veri setleri sayfalanır.
// RedirectAttributes: Flash attribute'lar ile redirect sonrası mesajlar gösterilir (Post/Redirect/Get deseni).
// Layered Architecture: Controller iş kuralı içermez; validasyon ve email kontrolü service katmanındadır.

/**
 * User View Controller
 *
 * Bu sınıf, User entity'si için Thymeleaf template'leri ile web sayfalarını yönetir.
 * Layered Architecture'da Controller katmanında yer alır.
 *
 * REST API (UserController) ile birlikte çalışır:
 * - UserController: JSON formatında REST API sağlar (frontend uygulamaları için)
 * - UserViewController: HTML sayfaları sağlar (server-side rendering için)
 *
 * Controller'ın sorumlulukları:
 * - HTTP parametrelerini almak ve service'i çağırmak
 * - Sonucu Model'e koyup doğru template'i seçmek
 * - İş kuralı hatalarını (IllegalArgumentException) kullanıcıya mesaj olarak göstermek
 *
 * İş kuralları (boş alan, email formatı, email benzersizliği) controller'da TEKRAR
 * EDİLMEZ; tek doğruluk kaynağı UserServiceImpl'dir.
 *
 * Endpoint'ler:
 * - GET  /                   - Ana sayfa
 * - GET  /users/view         - Kullanıcı listesi sayfası (arama + sayfalama)
 * - GET  /users/form         - Kullanıcı form sayfası (yeni / ?id=... ile düzenle)
 * - POST /users/save         - Yeni kullanıcı kaydetme
 * - POST /users/update/{id}  - Kullanıcı güncelleme
 * - POST /users/delete/{id}  - Kullanıcı silme
 */
@Controller
public class UserViewController {

    /** Sayfa başına kayıt seçenekleri */
    private static final Set<Integer> ALLOWED_PAGE_SIZES = Set.of(15, 30, 50, 100);

    /** Varsayılan sayfa başına kayıt sayısı */
    private static final int DEFAULT_PAGE_SIZE = 15;

    /** Email çakışmasında (race condition) gösterilecek mesaj */
    private static final String DUPLICATE_EMAIL_MESSAGE = "Bu email adresi zaten kullanılıyor!";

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
    public UserViewController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Ana sayfa
     *
     * Toplam kullanıcı sayısı için tüm tabloyu çekmek yerine COUNT sorgusu kullanılır.
     *
     * @param model Thymeleaf template'e veri aktarmak için kullanılır
     * @return Template adı (index.html)
     */
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalUsers", userService.count());
        model.addAttribute("pageTitle", "Ana Sayfa");
        return "index";
    }

    /**
     * Kullanıcı listesi sayfası
     *
     * Arama önceliği: ID > İsim > Email. Arama yoksa tüm kullanıcılar sayfalı listelenir.
     * ID ve email araması en fazla bir sonuç döndürdüğü için sayfalama içermez.
     *
     * @param id    ID ile arama (opsiyonel)
     * @param name  İsim ile arama (opsiyonel, kısmi eşleşme)
     * @param email Email ile arama (opsiyonel, tam eşleşme)
     * @param page  Sayfa numarası (0'dan başlar)
     * @param size  Sayfa başına kayıt sayısı (15, 30, 50, 100)
     * @param model Thymeleaf model
     * @return Template adı (users/list.html)
     */
    @GetMapping("/users/view")
    public String viewUsers(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "15") int size,
            Model model,
            RedirectAttributes redirectAttributes) {

        // Geçersiz değerler güvenli varsayılanlara çekilir
        int pageSize = ALLOWED_PAGE_SIZES.contains(size) ? size : DEFAULT_PAGE_SIZE;
        int pageNumber = Math.max(page, 0);
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("id").ascending());

        Page<User> userPage = null;
        List<User> users;

        if (id != null) {
            users = userService.findByIdOptional(id).map(List::of).orElse(List.of());
        } else if (hasText(name)) {
            userPage = userService.findByNameContainingIgnoreCase(name.trim(), pageable);
            users = userPage.getContent();
        } else if (hasText(email)) {
            users = userService.getUserByEmail(email).map(List::of).orElse(List.of());
        } else {
            userPage = userService.findAll(pageable);
            users = userPage.getContent();
        }

        // Var olmayan bir sayfa istendiyse (ör. son sayfadaki tek kayıt silindi) son geçerli sayfaya git
        if (userPage != null && users.isEmpty() && userPage.getTotalPages() > 0
                && pageNumber >= userPage.getTotalPages()) {
            redirectAttributes.addAttribute("page", userPage.getTotalPages() - 1);
            redirectAttributes.addAttribute("size", pageSize);
            if (hasText(name)) {
                redirectAttributes.addAttribute("name", name.trim());
            }
            return "redirect:/users/view";
        }

        model.addAttribute("users", users);
        model.addAttribute("pageTitle", "Kullanıcı Listesi");
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("searchId", id);
        model.addAttribute("searchName", name);
        model.addAttribute("searchEmail", email);
        addPaginationAttributes(model, userPage, users.size());

        return "users/list";
    }

    /**
     * Kullanıcı form sayfası (yeni kullanıcı veya düzenleme)
     *
     * Bir önceki kayıt denemesi hata verdiyse, kullanıcının girdiği değerler flash
     * attribute olarak gelir ve form bu değerlerle tekrar doldurulur.
     *
     * @param id    Düzenlenecek kullanıcının ID'si (opsiyonel)
     * @param model Thymeleaf model
     * @return Template adı (users/form.html) veya listeye yönlendirme
     */
    @GetMapping("/users/form")
    public String showUserForm(@RequestParam(required = false) Long id,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (!model.containsAttribute("user")) {
            if (id != null) {
                User user = userService.findById(id);
                if (user == null) {
                    redirectAttributes.addFlashAttribute("errorMessage", "Kullanıcı bulunamadı!");
                    return "redirect:/users/view";
                }
                model.addAttribute("user", user);
            } else {
                model.addAttribute("user", new User());
            }
        }

        model.addAttribute("pageTitle", id != null ? "Kullanıcı Düzenle" : "Yeni Kullanıcı");
        return "users/form";
    }

    /**
     * Yeni kullanıcı kaydetme
     *
     * Form verisi entity yerine UserRequest DTO'suna bağlanır; böylece formdan
     * gizlice "id" gönderilerek mevcut bir kaydın üzerine yazılamaz.
     *
     * @param form               Formdan gelen kullanıcı bilgileri
     * @param redirectAttributes Flash mesajlar için
     * @return Listeye (başarılı) veya forma (hatalı) yönlendirme
     */
    @PostMapping("/users/save")
    public String saveUser(@ModelAttribute UserRequest form, RedirectAttributes redirectAttributes) {
        try {
            userService.save(form.toEntity());
            redirectAttributes.addFlashAttribute("successMessage", "Kullanıcı başarıyla kaydedildi!");
            return "redirect:/users/view";
        } catch (IllegalArgumentException e) {
            return backToForm(redirectAttributes, e.getMessage(), form, null);
        } catch (DataIntegrityViolationException e) {
            return backToForm(redirectAttributes, DUPLICATE_EMAIL_MESSAGE, form, null);
        }
    }

    /**
     * Kullanıcı güncelleme
     *
     * @param id                 Güncellenecek kullanıcının ID'si
     * @param form               Formdan gelen yeni değerler
     * @param redirectAttributes Flash mesajlar için
     * @return Listeye (başarılı) veya forma (hatalı) yönlendirme
     */
    @PostMapping("/users/update/{id}")
    public String updateUser(@PathVariable Long id,
                             @ModelAttribute UserRequest form,
                             RedirectAttributes redirectAttributes) {
        try {
            User updatedUser = userService.update(id, form.toEntity());
            if (updatedUser == null) {
                redirectAttributes.addFlashAttribute("errorMessage", "Güncellenecek kullanıcı bulunamadı!");
                return "redirect:/users/view";
            }
            redirectAttributes.addFlashAttribute("successMessage", "Kullanıcı başarıyla güncellendi!");
            return "redirect:/users/view";
        } catch (IllegalArgumentException e) {
            return backToForm(redirectAttributes, e.getMessage(), form, id);
        } catch (DataIntegrityViolationException e) {
            return backToForm(redirectAttributes, DUPLICATE_EMAIL_MESSAGE, form, id);
        }
    }

    /**
     * Kullanıcı silme
     *
     * @param id                 Silinecek kullanıcının ID'si
     * @param redirectAttributes Flash mesajlar için
     * @return Listeye yönlendirme
     */
    @PostMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (userService.delete(id)) {
            redirectAttributes.addFlashAttribute("successMessage", "Kullanıcı başarıyla silindi!");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Kullanıcı bulunamadı veya silinemedi!");
        }
        return "redirect:/users/view";
    }

    /**
     * Hata mesajı ve kullanıcının girdiği değerlerle forma geri döner.
     */
    private String backToForm(RedirectAttributes redirectAttributes, String message,
                              UserRequest form, Long id) {
        User formUser = form.toEntity();
        formUser.setId(id);

        redirectAttributes.addFlashAttribute("errorMessage", message);
        redirectAttributes.addFlashAttribute("user", formUser);
        return id == null ? "redirect:/users/form" : "redirect:/users/form?id=" + id;
    }

    /**
     * Sayfalama bileşeni için gerekli değerleri Model'e ekler.
     *
     * Görünen sayfa numaraları: mevcut sayfa ve bir öncesi/sonrası.
     * İlk ve son sayfa her zaman erişilebilir; arada boşluk varsa "..." gösterilir.
     */
    private void addPaginationAttributes(Model model, Page<User> userPage, int resultCount) {
        model.addAttribute("userPage", userPage);

        if (userPage == null) {
            model.addAttribute("currentPage", 0);
            model.addAttribute("totalPages", 1);
            model.addAttribute("totalElements", resultCount);
            model.addAttribute("hasPrevious", false);
            model.addAttribute("hasNext", false);
            model.addAttribute("pageNumbers", List.of(0));
            model.addAttribute("showFirstPage", false);
            model.addAttribute("showLeadingEllipsis", false);
            model.addAttribute("showLastPage", false);
            model.addAttribute("showTrailingEllipsis", false);
            return;
        }

        int currentPage = userPage.getNumber();
        int totalPages = userPage.getTotalPages();
        int startPage = Math.max(0, currentPage - 1);
        int endPage = Math.min(totalPages - 1, currentPage + 1);

        List<Integer> pageNumbers = new ArrayList<>();
        for (int i = startPage; i <= endPage; i++) {
            pageNumbers.add(i);
        }

        model.addAttribute("currentPage", currentPage);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("totalElements", userPage.getTotalElements());
        model.addAttribute("hasPrevious", userPage.hasPrevious());
        model.addAttribute("hasNext", userPage.hasNext());
        model.addAttribute("pageNumbers", pageNumbers);
        model.addAttribute("showFirstPage", startPage > 0);
        model.addAttribute("showLeadingEllipsis", startPage > 1);
        model.addAttribute("showLastPage", endPage < totalPages - 1);
        model.addAttribute("showTrailingEllipsis", endPage < totalPages - 2);
    }

    private static boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}
