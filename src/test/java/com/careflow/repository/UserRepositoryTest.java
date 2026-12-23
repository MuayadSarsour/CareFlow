package com.careflow.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import com.careflow.entity.Role;
import com.careflow.entity.User;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void savedUserIsFoundByEmail() {
        userRepository.saveAndFlush(new User("mona@example.com", "hashed-password", Role.PATIENT));

        User found = userRepository.findByEmail("mona@example.com").orElseThrow();

        assertNotNull(found.getId());
        assertEquals("hashed-password", found.getPassword());
        assertEquals(Role.PATIENT, found.getRole());
    }

    @Test
    void existsByEmailTellsIfEmailIsRegistered() {
        userRepository.saveAndFlush(new User("mona@example.com", "hashed-password", Role.PATIENT));

        assertTrue(userRepository.existsByEmail("mona@example.com"));
        assertFalse(userRepository.existsByEmail("other@example.com"));
    }

    @Test
    void duplicateEmailIsRejected() {
        userRepository.saveAndFlush(new User("mona@example.com", "hashed-password", Role.PATIENT));
        User duplicate = new User("mona@example.com", "another-hash", Role.DOCTOR);

        assertThrows(DataIntegrityViolationException.class, () -> userRepository.saveAndFlush(duplicate));
    }
}
