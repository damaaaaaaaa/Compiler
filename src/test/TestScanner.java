package test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import scanner.LexicalException;
import scanner.Scanner;

import token.*;

class TestScanner {

    @Test
    void testSkip() throws IOException, LexicalException {
        Scanner scanner = new Scanner("test/data/testScanner/fileVuoto.txt");
        Token token = scanner.nextToken();
        assertEquals(TokenType.EOF, token.getTokenType());
    }
}
