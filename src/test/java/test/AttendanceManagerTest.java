package test;

import model.AttendanceManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AttendanceManagerTest {

    AttendanceManager manager = new AttendanceManager();

    @Test
    public void testRegistrarEntrada() {

        boolean resultado = manager.registrarEntrada("Carlos");

        assertTrue(resultado);
    }

    @Test
    public void testRegistrarSalida() {

        manager.registrarEntrada("Lucia");

        boolean resultado = manager.registrarSalida("Lucia");

        assertTrue(resultado);
    }

    @Test
    public void testEntradaDuplicada() {

        manager.registrarEntrada("Pedro");

        boolean resultado = manager.registrarEntrada("Pedro");

        assertFalse(resultado);
    }

    @Test
    public void testSalidaSinEntrada() {

        boolean resultado = manager.registrarSalida("Ana");

        assertFalse(resultado);
    }
}