package com.example.simple_service.controller;

import com.example.simple_service.entity.User;
import com.example.simple_service.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

/**
 * Web arayüzü (Thymeleaf) uçtan uca testleri
 *
 * Template'lerin gerçekten render edildiği ve form akışlarının (Post/Redirect/Get)
 * doğru çalıştığı doğrulanır.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("h2")
class UserViewControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void cleanDatabase() {
        userRepository.deleteAll();
    }

    @Test
    void homePageShowsUserCount() throws Exception {
        saveUser("Ali", "ali@example.com");

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"))
                .andExpect(model().attribute("totalUsers", 1L));
    }

    @Test
    void listPageRendersWorkingEditLink() throws Exception {
        User user = saveUser("Ali", "ali@example.com");

        mockMvc.perform(get("/users/view"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("ali@example.com")))
                .andExpect(content().string(containsString("/users/form?id=" + user.getId())));

        mockMvc.perform(get("/users/form").param("id", user.getId().toString()))
                .andExpect(status().isOk())
                .andExpect(view().name("users/form"))
                .andExpect(content().string(containsString("/users/update/" + user.getId())));
    }

    @Test
    void paginationAlwaysOffersLastPage() throws Exception {
        IntStream.rangeClosed(1, 80).forEach(i -> saveUser("Kullanıcı " + i, "user" + i + "@example.com"));

        // 80 kayıt / 15 = 6 sayfa. 3. sayfada (index 2) görünen pencere 1..3, son sayfa (index 5) ayrıca gösterilmeli.
        mockMvc.perform(get("/users/view").param("page", "2"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("showLastPage", true))
                .andExpect(model().attribute("showFirstPage", true));
    }

    @Test
    void outOfRangePageRedirectsToLastValidPage() throws Exception {
        IntStream.rangeClosed(1, 20).forEach(i -> saveUser("Kullanıcı " + i, "user" + i + "@example.com"));

        // 20 kayıt / 15 = 2 sayfa (index 0..1); index 5 geçersiz → son sayfaya (index 1) yönlendirilir
        mockMvc.perform(get("/users/view").param("page", "5"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/users/view?page=1&size=15"));
    }

    @Test
    void invalidPageAndSizeFallBackToDefaults() throws Exception {
        mockMvc.perform(get("/users/view").param("page", "-5").param("size", "7"))
                .andExpect(status().isOk())
                .andExpect(model().attribute("pageSize", 15))
                .andExpect(model().attribute("currentPage", 0));
    }

    @Test
    void nonNumericIdRedirectsWithMessage() throws Exception {
        mockMvc.perform(get("/users/view").param("id", "abc"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/users/view"))
                .andExpect(flash().attributeExists("errorMessage"));
    }

    @Test
    void saveCreatesUserAndRedirectsToList() throws Exception {
        mockMvc.perform(post("/users/save").param("name", "Ali").param("email", "ali@example.com"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/users/view"))
                .andExpect(flash().attributeExists("successMessage"));

        assertThat(userRepository.findByEmail("ali@example.com")).isPresent();
    }

    @Test
    void saveWithDuplicateEmailReturnsToFormAndKeepsInput() throws Exception {
        saveUser("Ali", "ali@example.com");

        mockMvc.perform(post("/users/save").param("name", "Başka").param("email", "ali@example.com"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/users/form"))
                .andExpect(flash().attribute("errorMessage", containsString("zaten kullanılıyor")))
                .andExpect(flash().attributeExists("user"));
    }

    @Test
    void saveIgnoresSmuggledIdField() throws Exception {
        User existing = saveUser("Ali", "ali@example.com");

        mockMvc.perform(post("/users/save")
                        .param("id", existing.getId().toString())
                        .param("name", "Saldırgan")
                        .param("email", "x@example.com"))
                .andExpect(status().is3xxRedirection());

        assertThat(userRepository.findById(existing.getId())).get()
                .extracting(User::getName).isEqualTo("Ali");
        assertThat(userRepository.count()).isEqualTo(2);
    }

    @Test
    void updateChangesUser() throws Exception {
        User user = saveUser("Ali", "ali@example.com");

        mockMvc.perform(post("/users/update/{id}", user.getId())
                        .param("name", "Ali Yeni").param("email", "ali@example.com"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/users/view"));

        assertThat(userRepository.findById(user.getId())).get()
                .extracting(User::getName).isEqualTo("Ali Yeni");
    }

    @Test
    void deleteRemovesUser() throws Exception {
        User user = saveUser("Ali", "ali@example.com");

        mockMvc.perform(post("/users/delete/{id}", user.getId()))
                .andExpect(status().is3xxRedirection())
                .andExpect(flash().attributeExists("successMessage"));

        assertThat(userRepository.existsById(user.getId())).isFalse();
    }

    @Test
    void unknownUserFormRedirectsWithMessage() throws Exception {
        mockMvc.perform(get("/users/form").param("id", "987654"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/users/view"))
                .andExpect(flash().attribute("errorMessage", "Kullanıcı bulunamadı!"));
    }

    private User saveUser(String name, String email) {
        return userRepository.save(User.builder().name(name).email(email).build());
    }
}
