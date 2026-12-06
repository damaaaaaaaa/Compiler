package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import token.Token;
import token.TokenType;

class TestToken {

    @Test
    void testCostruttoreSenzaValore() {
        Token tk = new Token(TokenType.TYINT, 1);
        assertEquals(TokenType.TYINT, tk.getTokenType());
        assertEquals(1, tk.getRiga());
        assertNull(tk.getVal());
    }

    @Test
    void testCostruttoreConValore() {
        Token tkId = new Token(TokenType.ID, 3, "tempa");
        assertEquals(TokenType.ID, tkId.getTokenType());
        assertEquals(3, tkId.getRiga());
        assertEquals("tempa", tkId.getVal());

        Token tkFloat = new Token(TokenType.FLOAT, 5, "3.14");
        assertEquals(TokenType.FLOAT, tkFloat.getTokenType());
        assertEquals(5, tkFloat.getRiga());
        assertEquals("3.14", tkFloat.getVal());
    }

    @Test
    void testToString() {
        Token tk1 = new Token(TokenType.SEMI, 2);
        assertTrue(tk1.toString().contains("SEMI"));
        assertTrue(tk1.toString().contains("2"));

        Token tk2 = new Token(TokenType.INT, 4, "42");
        assertTrue(tk2.toString().contains("INT"));
        assertTrue(tk2.toString().contains("4"));
        assertTrue(tk2.toString().contains("42"));
    }

}
