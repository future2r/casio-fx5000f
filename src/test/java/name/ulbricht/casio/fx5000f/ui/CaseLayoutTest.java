package name.ulbricht.casio.fx5000f.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.EnumSet;

import name.ulbricht.casio.fx5000f.engine.Key;

import org.junit.jupiter.api.Test;

/// The key layout of the case.
class CaseLayoutTest {

    @Test
    void everyKeyIsOnTheCaseOnce() {
        final var keys = EnumSet.noneOf(Key.class);
        for (final var spec : CaseLayout.KEYS) {
            assertTrue(keys.add(spec.key()), spec.key().name());
            assertTrue(spec.x() - spec.width() / 2 > 0 && spec.x() + spec.width() / 2 < CaseLayout.WIDTH);
            assertTrue(spec.y() - spec.height() / 2 > CaseLayout.UPPER_PART
                    && spec.y() + spec.height() / 2 < CaseLayout.HEIGHT);
        }
        assertEquals(EnumSet.allOf(Key.class), keys);
    }

    @Test
    void keysDoNotOverlap() {
        for (final var a : CaseLayout.KEYS) {
            for (final var b : CaseLayout.KEYS) {
                if (a != b) {
                    assertFalse(Math.abs(a.x() - b.x()) < (a.width() + b.width()) / 2
                            && Math.abs(a.y() - b.y()) < (a.height() + b.height()) / 2, a.key() + " / " + b.key());
                }
            }
        }
    }

    @Test
    void keysAreFoundByPosition() {
        for (final var spec : CaseLayout.KEYS) {
            assertEquals(spec.key(), CaseLayout.keyAt(spec.x(), spec.y()).key());
        }
        assertNull(CaseLayout.keyAt(CaseLayout.LCD_X + 10, CaseLayout.LCD_Y + 10));
    }

    @Test
    void powerSwitchIsOnTheLeftSide() {
        assertTrue(CaseLayout.onSwitch(20, 900));
        assertTrue(CaseLayout.onSwitch(70, 1050));
        assertFalse(CaseLayout.onSwitch(20, 700));
        for (final var key : CaseLayout.KEYS) {
            assertFalse(CaseLayout.onSwitch(key.x(), key.y()), key.key().name());
        }
    }

    @Test
    void displayFitsIntoTheBezel() {
        assertTrue(CaseLayout.LCD_X + Lcd.WIDTH < CaseLayout.WIDTH);
        assertTrue(CaseLayout.LCD_Y + Lcd.HEIGHT < CaseLayout.UPPER_PART);
    }
}
