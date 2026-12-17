package name.ulbricht.casio.fx5000f.engine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/// A line of steps with its cursor: the input line, or the value entered for a variable.
final class InputLine {

    private final List<Step> steps = new ArrayList<>();
    private int cursor;
    private boolean insert;

    /// Returns the characters of steps on the upper display.
    static String text(final List<Step> steps) {
        final var text = new StringBuilder();
        steps.forEach(step -> text.append(step.text()));
        return text.toString();
    }

    /// Returns a view of the steps.
    List<Step> steps() {
        return Collections.unmodifiableList(this.steps);
    }

    int size() {
        return this.steps.size();
    }

    boolean isEmpty() {
        return this.steps.isEmpty();
    }

    /// Returns the index of the step the cursor is at; the number of steps if it is behind the last one.
    int cursor() {
        return this.cursor;
    }

    /// Tells whether steps are inserted at the cursor instead of replaced.
    boolean inserting() {
        return this.insert;
    }

    /// Returns the characters of all steps.
    String text() {
        return text(this.steps);
    }

    /// Returns the characters of the steps before the cursor.
    String textBeforeCursor() {
        return text(this.steps.subList(0, this.cursor));
    }

    /// Puts a step at the cursor and moves the cursor behind it.
    ///
    /// @param room whether the line may grow; without room, a step can only replace another one
    void enter(final Step step, final boolean room) {
        if (this.insert || this.cursor == this.steps.size()) {
            if (!room) {
                return;
            }
            this.steps.add(this.cursor, step);
        } else {
            this.steps.set(this.cursor, step);
        }
        this.cursor++;
    }

    /// Deletes the step at the cursor; behind the last step, that one.
    void delete() {
        if (this.cursor < this.steps.size()) {
            this.steps.remove(this.cursor);
        } else if (this.cursor > 0) {
            this.steps.remove(--this.cursor);
        }
    }

    void clear() {
        this.steps.clear();
        moveTo(0);
    }

    /// Replaces all steps.
    void replace(final List<Step> next, final int position) {
        this.steps.clear();
        this.steps.addAll(next);
        moveTo(position);
    }

    /// Moves the cursor, which ends the insert mode.
    void moveTo(final int position) {
        this.cursor = position;
        this.insert = false;
    }

    void left() {
        moveTo(Math.max(0, this.cursor - 1));
    }

    void right() {
        moveTo(Math.min(this.steps.size(), this.cursor + 1));
    }

    void toggleInsert() {
        this.insert = !this.insert;
    }

    void endInsert() {
        this.insert = false;
    }
}
