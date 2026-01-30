package string.builder.memento;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StringBuilderUndo {
    private char[] buffer;
    private int length;
    private final List<Memento> history = new ArrayList<>();

    public StringBuilderUndo() {
        this.buffer = new char[16];
        this.length = 0;
    }

    private void saveState() {
        history.add(new SnapShotStates(buffer, length));
    }

    public void undo() {
        if (!history.isEmpty()) {
            Memento memento = history.remove(history.size() - 1);
            buffer = memento.buffer();
            length = memento.length();
        }
    }

    public StringBuilderUndo append(String str) {
        saveState();
        ensureCapacity(length + str.length());
        str.getChars(0, str.length(), buffer, length);
        length += str.length();
        return this;
    }

    public StringBuilderUndo delete(int start, int end) {
        saveState();
        System.arraycopy(buffer, end, buffer, start, length - end);
        length -= (end - start);
        return this;
    }

    private void ensureCapacity(int minimumCapacity) {
        if (buffer.length < minimumCapacity) {
            int newCapacity = (buffer.length * 2) + 2;
            if (newCapacity < minimumCapacity) {
                newCapacity = minimumCapacity;
            }
            buffer = Arrays.copyOf(buffer, newCapacity);
        }
    }

    @Override
    public String toString() {
        return new String(buffer, 0, length);
    }
}
