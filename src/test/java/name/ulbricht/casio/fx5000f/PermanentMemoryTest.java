package name.ulbricht.casio.fx5000f;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.prefs.Preferences;

import name.ulbricht.casio.fx5000f.engine.AngleUnit;
import name.ulbricht.casio.fx5000f.engine.DisplayFormat;
import name.ulbricht.casio.fx5000f.engine.Memory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/// Saving and loading the calculator memory in the (in-memory) preferences.
class PermanentMemoryTest {

    @BeforeEach
    void resetPreferences() {
        InMemoryPreferencesFactory.reset();
    }

    @Test
    void emptyPreferencesGiveAClearedMemory() {
        assertEquals(Memory.CLEARED, new PermanentMemory().load());
    }

    @Test
    void memorySurvivesSaving() {
        final var constants = new ArrayList<>(Memory.CLEARED.constants());
        constants.set(0, new BigDecimal("123"));
        constants.set(9, new BigDecimal("-1.23456789012E-45"));
        final var memory = new Memory(AngleUnit.GRADS, new DisplayFormat(DisplayFormat.Mode.SCI, 10), constants,
                new BigDecimal("3.14159265359"));
        new PermanentMemory().save(memory);
        assertEquals(memory, new PermanentMemory().load());
    }

    @Test
    void invalidValuesAreIgnored() {
        final var node = Preferences.userRoot().node("name/ulbricht/casio-fx5000f");
        node.put("angleUnit", "TURNS");
        node.put("format", "FIX");
        node.putInt("digits", 12);
        node.put("K3", "three");
        node.put("answer", "42");
        final var memory = new PermanentMemory().load();
        assertEquals(AngleUnit.DEGREES, memory.angleUnit());
        assertEquals(DisplayFormat.NORM, memory.format());
        assertEquals(BigDecimal.ZERO, memory.constants().get(3));
        assertEquals(new BigDecimal("42"), memory.answer());
    }
}
