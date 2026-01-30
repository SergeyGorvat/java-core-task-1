package string.builder.memento;

public record SnapShotStates(char[] buffer, int length) implements Memento {
    public SnapShotStates(char[] buffer, int length) {
        this.buffer = buffer.clone();
        this.length = length;
    }
}
