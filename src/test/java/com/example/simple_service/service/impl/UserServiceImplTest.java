package com.example.simple_service.service.impl;

import com.example.simple_service.entity.User;
import com.example.simple_service.exception.EmailAlreadyInUseException;
import com.example.simple_service.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * UserServiceImpl birim testleri
 *
 * Repository Mockito ile taklit edilir (mock); veritabanı kullanılmaz.
 * Böylece sadece service katmanındaki iş kuralları test edilir.
 */
@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void saveTrimsFieldsAndPersistsNewUser() {
        when(userRepository.findByEmail("ali@example.com")).thenReturn(Optional.empty());
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        User saved = userService.save(user(null, "  Ali  ", "  ali@example.com "));

        assertThat(saved.getName()).isEqualTo("Ali");
        assertThat(saved.getEmail()).isEqualTo("ali@example.com");
    }

    @Test
    void saveRejectsDuplicateEmail() {
        when(userRepository.findByEmail("ali@example.com"))
                .thenReturn(Optional.of(user(1L, "Ali", "ali@example.com")));

        assertThatThrownBy(() -> userService.save(user(null, "Ali", "ali@example.com")))
                .isInstanceOf(EmailAlreadyInUseException.class)
                .hasMessageContaining("zaten kullanılıyor");
        verify(userRepository, never()).save(any());
    }

    @Test
    void saveRejectsClientProvidedId() {
        assertThatThrownBy(() -> userService.save(user(5L, "Ali", "ali@example.com")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("ID");
        verify(userRepository, never()).save(any());
    }

    @Test
    void saveRejectsInvalidEmail() {
        assertThatThrownBy(() -> userService.save(user(null, "Ali", "not-an-email")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Geçersiz email");
    }

    @Test
    void saveRejectsBlankName() {
        assertThatThrownBy(() -> userService.save(user(null, "   ", "ali@example.com")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("adı boş");
    }

    @Test
    void updateReturnsNullWhenUserDoesNotExist() {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        assertThat(userService.update(99L, user(null, "Ali", "ali@example.com"))).isNull();
    }

    @Test
    void updateRejectsEmailOwnedByAnotherUser() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user(1L, "Ali", "ali@example.com")));
        when(userRepository.findByEmail("veli@example.com"))
                .thenReturn(Optional.of(user(2L, "Veli", "veli@example.com")));

        assertThatThrownBy(() -> userService.update(1L, user(null, "Ali", "veli@example.com")))
                .isInstanceOf(EmailAlreadyInUseException.class);
    }

    @Test
    void updateChangesOnlyNameAndEmailOfExistingUser() {
        User existing = user(1L, "Ali", "ali@example.com");
        when(userRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(userRepository.findByEmail("ali.yeni@example.com")).thenReturn(Optional.empty());
        when(userRepository.save(existing)).thenReturn(existing);

        User updated = userService.update(1L, user(null, " Ali Yeni ", "ali.yeni@example.com"));

        assertThat(updated.getId()).isEqualTo(1L);
        assertThat(updated.getName()).isEqualTo("Ali Yeni");
        assertThat(updated.getEmail()).isEqualTo("ali.yeni@example.com");
    }

    @Test
    void getUserByEmailTrimsInputAndIgnoresBlank() {
        when(userRepository.findByEmail("ali@example.com"))
                .thenReturn(Optional.of(user(1L, "Ali", "ali@example.com")));

        assertThat(userService.getUserByEmail("  ali@example.com ")).isPresent();
        assertThat(userService.getUserByEmail("   ")).isEmpty();
    }

    private static User user(Long id, String name, String email) {
        User user = User.builder().name(name).email(email).build();
        user.setId(id);
        return user;
    }
}
