package com.example.simple_service.entity;

import com.example.simple_service.repository.UserRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * BaseEntity equals/hashCode testleri
 *
 * Yüklenmiş entity ile Hibernate proxy'si (getReferenceById) aynı satırı
 * temsil ettiğinde eşit olmalı ve HashSet içinde bulunabilmelidir.
 */
@SpringBootTest
@ActiveProfiles("h2")
@Transactional
class BaseEntityEqualityTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void loadedEntityAndProxyAreEqualInBothDirections() {
        Long id = userRepository.saveAndFlush(User.builder().name("Ali").email("ali@example.com").build()).getId();
        entityManager.clear();

        // Önceki bir oturumda yüklenmiş (detached) entity ile güncel oturumdaki proxy karşılaştırılır
        User loaded = userRepository.findById(id).orElseThrow();
        entityManager.clear();
        User proxy = userRepository.getReferenceById(id);

        assertThat(proxy.getClass()).isNotEqualTo(User.class);
        assertThat(proxy).isEqualTo(loaded);
        assertThat(loaded).isEqualTo(proxy);
        assertThat(proxy.hashCode()).isEqualTo(loaded.hashCode());

        Set<User> users = new HashSet<>(Set.of(loaded));
        assertThat(users).contains(proxy);
    }

    @Test
    void unsavedEntitiesAreOnlyEqualToThemselves() {
        User first = User.builder().name("Ali").email("ali@example.com").build();
        User second = User.builder().name("Ali").email("ali@example.com").build();

        assertThat(first).isEqualTo(first).isNotEqualTo(second);
    }
}
