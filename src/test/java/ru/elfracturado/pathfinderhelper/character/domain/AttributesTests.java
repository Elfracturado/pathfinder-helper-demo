package ru.elfracturado.pathfinderhelper.character.domain;

import org.junit.jupiter.api.Test;
import ru.elfracturado.pathfinderhelper.common.Attribute;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AttributesTests {
    @Test
    public void shouldHaveDefaultAttributes_whenCreated() {
        Attributes attributes = new Attributes();
        for (Attribute attribute : Attribute.values()) {
            assertEquals(10, attributes.getAttribute(attribute));
        }

    }

    @Test
    public void shouldIncreaseAttribute_whenIncreaseAttributeCalled() {
        Attributes attributes = new Attributes();
        for (Attribute attribute : Attribute.values()) {
            attributes.increaseAttribute(attribute);
            assertEquals(12, attributes.getAttribute(attribute));
        }
    }

    @Test
    public void shouldDecreaseAttribute_whenDecreaseAttributeCalled() {
        Attributes attributes = new Attributes();
        for (Attribute attribute : Attribute.values()) {
            attributes.decreaseAttribute(attribute);
            assertEquals(8, attributes.getAttribute(attribute));
        }
    }

    @Test
    public void shouldIncreaseByOne_whenIncreasedAfterEighteen() {
        Attributes attributes = new Attributes();
        for (Attribute attribute : Attribute.values()) {
        attributes.increaseAttribute(attribute);
        attributes.increaseAttribute(attribute);
        attributes.increaseAttribute(attribute);
        attributes.increaseAttribute(attribute);
        attributes.increaseAttribute(attribute);
        assertEquals(19, attributes.getAttribute(attribute));
        attributes.increaseAttribute(attribute);
        assertEquals(20, attributes.getAttribute(attribute));
        attributes.increaseAttribute(attribute);
        assertEquals(21, attributes.getAttribute(attribute));
        attributes.increaseAttribute(attribute);
        assertEquals(22, attributes.getAttribute(attribute));
        }
    }

    @Test
    public void shouldDecreaseByOne_whenDecreasedAfterEighteen() {
        Attributes attributes = new Attributes();
        for (Attribute attribute : Attribute.values()) {
            attributes.increaseAttribute(attribute);
            attributes.increaseAttribute(attribute);
            attributes.increaseAttribute(attribute);
            attributes.increaseAttribute(attribute);
            attributes.increaseAttribute(attribute);
            assertEquals(19, attributes.getAttribute(attribute));
            attributes.decreaseAttribute(attribute);
            assertEquals(18, attributes.getAttribute(attribute));
        }
    }

    @Test
    public void shouldHaveAttributeModifiers() {
        Attributes attributes = new Attributes();
        for (Attribute attribute : Attribute.values()) {
            assertEquals(0, attributes.getModifier(attribute));
        }
    }

    @Test
    public void shouldIncreaseAttributeModifier_whenIncreased() {
        Attributes attributes = new Attributes();
        for (Attribute attribute : Attribute.values()) {
            attributes.increaseAttribute(attribute);
            assertEquals(1, attributes.getModifier(attribute));
        }
    }

    @Test
    public void shouldDecreaseAttributeModifier_whenDecreased() {
        Attributes attributes = new Attributes();
        for (Attribute attribute : Attribute.values()) {
            attributes.decreaseAttribute(attribute);
            assertEquals(-1, attributes.getModifier(attribute));
        }
    }

    @Test
    public void shouldHavePartialBoostedFlag_whenIncreasedByOneAndUneven() {
        Attributes attributes = new Attributes();
        for (Attribute attribute : Attribute.values()) {
            attributes.increaseAttribute(attribute);
            attributes.increaseAttribute(attribute);
            attributes.increaseAttribute(attribute);
            attributes.increaseAttribute(attribute);
            attributes.increaseAttribute(attribute);
            assertTrue(attributes.isPartialBoosted(attribute));
        }
    }
}
