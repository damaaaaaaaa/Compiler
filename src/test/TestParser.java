package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import parser.Parser;
import parser.SyntacticException;
import scanner.Scanner;

public class TestParser {

    private Parser creaParser(String codice) throws IOException {
        Path tempFile = Files.createTempFile("testParser_", ".txt");
        Files.writeString(tempFile, codice);
        tempFile.toFile().deleteOnExit();
        return new Parser(new Scanner(tempFile.toString()));
    }

    @Test
    void testFileVuoto() {
        assertDoesNotThrow(() -> creaParser("").parse());
    }

    @Test
    void testDichiarazioni() {
        String code = "int a;\nfloat b;\nint c = 10;\nfloat d = 3.14;";
        assertDoesNotThrow(() -> creaParser(code).parse());
    }

    @Test
    void testAssegnamentiEPrint() {
        String code = "int x = 5;\nx = 10;\nx += 2;\nx -= 1;\nx *= 3;\nx /= 2;\nprint x;";
        assertDoesNotThrow(() -> creaParser(code).parse());
    }

    @Test
    void testEspressioni() {
        String code = "float a = 1 + 2 * 3 - 4 / 2;\nfloat b = a * 2.5 + 10 / 2 - a;";
        assertDoesNotThrow(() -> creaParser(code).parse());
    }

    @Test
    void testErroreMancaPuntoEVirgola() {
        assertThrows(SyntacticException.class, () -> creaParser("int a").parse());
    }

    @Test
    void testErroreInizioNonValido() {
        assertThrows(SyntacticException.class, () -> creaParser("+ 5;").parse());
    }

    @Test
    void testErroreDichiarazioneSenzaId() {
        assertThrows(SyntacticException.class, () -> creaParser("int = 5;").parse());
    }

    @Test
    void testErrorePrintNonValida() {
        assertThrows(SyntacticException.class, () -> creaParser("print 5;").parse());
    }

    @Test
    void testErroreEspressioneIncompleta() {
        assertThrows(SyntacticException.class, () -> creaParser("int a = 5 + ;").parse());
        assertThrows(SyntacticException.class, () -> creaParser("int a = 5 * ;").parse());
    }

    @Test
    void testErroreAssegnamentoSenzaOp() {
        assertThrows(SyntacticException.class, () -> creaParser("a 5;").parse());
    }
}

