package name.ulbricht.casio.fx5000f;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.prefs.Preferences;

import name.ulbricht.casio.fx5000f.engine.AngleUnit;
import name.ulbricht.casio.fx5000f.engine.CalculationMode;
import name.ulbricht.casio.fx5000f.engine.DisplayFormat;
import name.ulbricht.casio.fx5000f.engine.Letter;
import name.ulbricht.casio.fx5000f.engine.Memory;
import name.ulbricht.casio.fx5000f.engine.Radix;
import name.ulbricht.casio.fx5000f.engine.Token;
import name.ulbricht.casio.fx5000f.engine.UserFormula;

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
        final var formulas = new ArrayList<>(Memory.CLEARED.formulas());
        formulas.set(0, new UserFormula(CalculationMode.COMP,
                List.of(new Letter("M"), Token.EQUALS, Token.OPEN, new Letter("A"), Token.PLUS,
                        new Letter("B"), new Letter("ʀ"), Token.CLOSE, Token.DIVIDE, Token.digit(2))));
        formulas.set(11, new UserFormula(CalculationMode.BASE_N,
                List.of(new Letter("E"), Token.EQUALS, Token.EXP, Token.index(1), Token.PERMEABILITY)));
        final var memory = new Memory(AngleUnit.GRADS, new DisplayFormat(DisplayFormat.Mode.SCI, 10),
                CalculationMode.LR, Radix.OCTAL, constants,
                new BigDecimal("3.14159265359"), Map.of("A", new BigDecimal("56"), "θ₁", new BigDecimal("-1E-7")),
                formulas);
        new PermanentMemory().save(memory);
        assertEquals(memory, new PermanentMemory().load());
    }

    @Test
    void longTextsSurviveSaving() {
        final var variables = new HashMap<String, BigDecimal>();
        for (var i = 0; i < 1000; i++) {
            variables.put("A" + i, new BigDecimal("-1.23456789012E-45"));
        }
        final var formulas = new ArrayList<>(Memory.CLEARED.formulas());
        formulas.set(0, new UserFormula(CalculationMode.SD,
                Collections.nCopies(Memory.FORMULA_STEPS, Token.POPULATION_DEVIATION_X)));
        final var memory = new Memory(AngleUnit.DEGREES, DisplayFormat.NORM, CalculationMode.COMP, Radix.DECIMAL,
                Memory.CLEARED.constants(), BigDecimal.ZERO, variables, formulas);
        new PermanentMemory().save(memory);
        assertEquals(memory, new PermanentMemory().load());
        // shorter texts leave nothing of the longer ones behind
        new PermanentMemory().save(Memory.CLEARED);
        assertEquals(Memory.CLEARED, new PermanentMemory().load());
    }

    @Test
    void tooLongFormulasAreDropped() {
        final var node = Preferences.userRoot().node("name/ulbricht/casio-fx5000f");
        node.put("P0", "COMP " + String.join(" ", Collections.nCopies(400, "DIGIT_1")));
        node.put("P1", "COMP " + String.join(" ", Collections.nCopies(400, "DIGIT_2")));
        node.put("P2", "COMP NO_SUCH_TOKEN");
        node.put("P3", "DIGIT_1 DIGIT_2");
        assertEquals(Memory.CLEARED.formulas(), new PermanentMemory().load().formulas());
        node.remove("P1");
        assertEquals(400, new PermanentMemory().load().formulas().getFirst().size());
        assertEquals(UserFormula.FREE, new PermanentMemory().load().formulas().get(2));
        assertEquals(UserFormula.FREE, new PermanentMemory().load().formulas().get(3));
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
