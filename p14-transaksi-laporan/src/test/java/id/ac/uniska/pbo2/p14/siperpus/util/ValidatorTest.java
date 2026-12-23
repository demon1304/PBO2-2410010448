/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p14.siperpus.util;

import id.ac.uniska.pbo2.p14.siperpus.util.Validator;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 *
 * @author Ricky Abdillah
 */
class ValidatorTest {

    @Test
    void npmValid() {
        assertNull(Validator.npm("2410010448"));
        assertNull(Validator.npm(" 2410010448 "));
    }

    @ParameterizedTest
    @ValueSource(strings = {"123456789", "12345678901", "abcdefghij"})
    void npmTidakValid(String npm) {
        assertEquals(
                "NPM harus terdiri dari 10 digit angka.",
                Validator.npm(npm)
        );
    }

    @Test
    void npmKosongDitolak() {
        assertEquals("NPM wajib diisi.", Validator.npm(null));
        assertEquals("NPM wajib diisi.", Validator.npm("   "));
    }

    @Test
    void wajibDiisiValid() {
        assertNull(Validator.wajibDiisi("Ricky", "Nama"));
    }

    @Test
    void wajibDiisiKosongDitolak() {
        assertEquals(
                "Nama wajib diisi.",
                Validator.wajibDiisi("", "Nama")
        );

        assertEquals(
                "Nama wajib diisi.",
                Validator.wajibDiisi(null, "Nama")
        );
    }

    @Test
    void emailValid() {
        assertNull(Validator.email("ricky@example.com"));
        assertNull(Validator.email("  ricky@example.com  "));
        assertNull(Validator.email(""));
        assertNull(Validator.email(null));
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "ricky",
        "ricky@",
        "ricky@example",
        "ricky@.com",
        "ricky@example.c"
    })
    void emailTidakValid(String email) {
        assertEquals(
                "Format email tidak valid.",
                Validator.email(email)
        );
    }
}
