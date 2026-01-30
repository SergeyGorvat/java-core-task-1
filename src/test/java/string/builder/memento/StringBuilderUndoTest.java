package string.builder.memento;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringBuilderUndoTest {

    private StringBuilderUndo sb;

    @BeforeEach
    void setUp() {
        sb = new StringBuilderUndo();
    }

    @Test
    void sequenceOfOperationsTest() {
        sb.append("Hello").append(" World");
        assertEquals("Hello World", sb.toString());

        sb.delete(5, 6);
        assertEquals("HelloWorld", sb.toString());

        sb.undo();
        assertEquals("Hello World", sb.toString());

        sb.undo();
        assertEquals("Hello", sb.toString());
    }
}