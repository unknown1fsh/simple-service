package com.example.simple_service.controller;

import com.example.simple_service.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * REST API uçtan uca (integration) testleri
 *
 * Gerçek Spring bağlamı + gömülü H2 veritabanı ile çalışır.
 * MockMvc, HTTP sunucusu başlatmadan istekleri controller'lara iletir.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("h2")
class UserControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void cleanDatabase() {
        userRepository.deleteAll();
    }

    @Test
    void createReturns201WithLocationAndBody() throws Exception {
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\" Ali \",\"email\":\"ali@example.com\"}"))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", containsString("/users/")))
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.name").value("Ali"))
                .andExpect(jsonPath("$.createdAt", notNullValue()));
    }

    @Test
    void createIgnoresClientProvidedIdAndCannotOverwriteExistingUser() throws Exception {
        long existingId = createUser("Ali", "ali@example.com");

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":" + existingId + ",\"name\":\"Saldırgan\",\"email\":\"x@example.com\"}"))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/users/{id}", existingId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ali"));
    }

    @Test
    void createWithInvalidBodyReturns400ProblemDetailWithFieldErrors() throws Exception {
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\",\"email\":\"bozuk\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.errors.name", notNullValue()))
                .andExpect(jsonPath("$.errors.email", notNullValue()));
    }

    @Test
    void createWithDuplicateEmailReturns409() throws Exception {
        createUser("Ali", "ali@example.com");

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Başka Ali\",\"email\":\"ali@example.com\"}"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.detail", containsString("zaten kullanılıyor")));
    }

    @Test
    void emailWithSurroundingSpacesIsAcceptedAndTrimmed() throws Exception {
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Ali\",\"email\":\"  ali@example.com  \"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.email").value("ali@example.com"));
    }

    @Test
    void getUnknownUserReturns404() throws Exception {
        mockMvc.perform(get("/users/{id}", 987654))
                .andExpect(status().isNotFound());
    }

    @Test
    void getByEmailReturnsUserOr404() throws Exception {
        createUser("Ali", "ali@example.com");

        mockMvc.perform(get("/users/email").param("email", "ali@example.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("ali@example.com"));

        mockMvc.perform(get("/users/email").param("email", "yok@example.com"))
                .andExpect(status().isNotFound());
    }

    @Test
    void listUpdateAndDeleteFlow() throws Exception {
        long id = createUser("Ali", "ali@example.com");

        mockMvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)));

        mockMvc.perform(put("/users/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Ali Yeni\",\"email\":\"ali.yeni@example.com\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ali Yeni"));

        mockMvc.perform(put("/users/{id}", 987654)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"X\",\"email\":\"x@example.com\"}"))
                .andExpect(status().isNotFound());

        mockMvc.perform(delete("/users/{id}", id))
                .andExpect(status().isNoContent());

        mockMvc.perform(delete("/users/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    void malformedJsonReturns400() throws Exception {
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{bozuk json"))
                .andExpect(status().isBadRequest());
    }

    private long createUser(String name, String email) throws Exception {
        MvcResult result = mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"" + name + "\",\"email\":\"" + email + "\"}"))
                .andExpect(status().isCreated())
                .andReturn();
        String location = result.getResponse().getHeader("Location");
        return Long.parseLong(location.substring(location.lastIndexOf('/') + 1));
    }
}
