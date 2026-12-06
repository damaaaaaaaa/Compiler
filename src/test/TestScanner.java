package test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import scanner.LexicalException;
import scanner.Scanner;

import token.*;

class TestScanner {

    private static final String BASE_PATH = "src/test/data/testScanner/";

    @Test
    void test1_CarSkipCommenti() throws Exception {
        Scanner s = new Scanner(BASE_PATH + "1_carSkipCommenti");
        Token tk = s.nextToken();
        assertEquals(TokenType.EOF, tk.getTokenType());
    }

    @Test
    void test2_FileVuoto() throws Exception {
        Scanner s = new Scanner(BASE_PATH + "2_fileVuoto.txt");
        Token tk = s.nextToken();
        assertEquals(TokenType.EOF, tk.getTokenType());
        assertEquals(1, tk.getRiga());
    }

    @Test
    void test3_OpsDels() throws Exception {
        Scanner s = new Scanner(BASE_PATH + "3_opsDels.txt");
        Token tk;
        while ((tk = s.nextToken()).getTokenType() != TokenType.EOF) {
            assertTrue(
                    tk.getTokenType() == TokenType.SUM ||
                            tk.getTokenType() == TokenType.SUB ||
                            tk.getTokenType() == TokenType.TIMES ||
                            tk.getTokenType() == TokenType.DIV ||
                            tk.getTokenType() == TokenType.ASS ||
                            tk.getTokenType() == TokenType.OP_ASS ||
                            tk.getTokenType() == TokenType.SEMI,
                    "Token inatteso: " + tk);
        }
        assertEquals(TokenType.EOF, tk.getTokenType());
    }

    @Test
    void test4_TestIdKeyWords() throws Exception {
        Scanner s = new Scanner(BASE_PATH + "4_testIdKeyWords.txt");
        Token tk;
        while ((tk = s.nextToken()).getTokenType() != TokenType.EOF) {
            assertTrue(
                    tk.getTokenType() == TokenType.TYINT ||
                            tk.getTokenType() == TokenType.TYFLOAT ||
                            tk.getTokenType() == TokenType.PRINT ||
                            tk.getTokenType() == TokenType.ID,
                    "Token inatteso: " + tk);
            if (tk.getTokenType() == TokenType.ID) {
                assertNotNull(tk.getVal());
            }
        }
    }

    @Test
    void test5_TestInt() throws Exception {
        Scanner s = new Scanner(BASE_PATH + "5_testInt.txt");
        Token tk;
        while ((tk = s.nextToken()).getTokenType() != TokenType.EOF) {
            assertEquals(TokenType.INT, tk.getTokenType());
            assertNotNull(tk.getVal());
        }
    }

    @Test
    void test6_TestFloat() throws Exception {
        Scanner s = new Scanner(BASE_PATH + "6_testFloat.txt");
        Token tk;
        while ((tk = s.nextToken()).getTokenType() != TokenType.EOF) {
            assertEquals(TokenType.FLOAT, tk.getTokenType());
            assertTrue(tk.getVal().contains("."));
        }
    }

    @Test
    void test7_ErroriNumbers() throws Exception {
        Scanner s = new Scanner(BASE_PATH + "7_erroriNumbers.txt");
        assertThrows(LexicalException.class, () -> {
            while (s.nextToken().getTokenType() != TokenType.EOF) {
            }
        });
    }

    @Test
    void test8_CaratteriNonCaratteri() throws Exception {
        Scanner s = new Scanner(BASE_PATH + "8_caratteriNonCaratteri.txt");
        assertThrows(LexicalException.class, () -> {
            while (s.nextToken().getTokenType() != TokenType.EOF) {
            }
        });
    }

    @Test
    void test9_TestGenerale() throws Exception {
        Scanner s = new Scanner(BASE_PATH + "9_testGenerale.txt");
        Token tk;
        int count = 0;
        while ((tk = s.nextToken()).getTokenType() != TokenType.EOF) {
            assertNotNull(tk.getTokenType());
            assertTrue(tk.getRiga() >= 1);
            count++;
        }
        assertTrue(count > 0);
        assertEquals(TokenType.EOF, tk.getTokenType());
    }
}
