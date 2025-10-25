package ru.elfracturado.pathfinderhelper.character.domain;

import ru.elfracturado.pathfinderhelper.common.Attribute;

import java.util.EnumMap;
import java.util.Map;

public class Attributes {

    private final Map<Attribute, Integer> attributeValueMap;

    public Attributes() {
        attributeValueMap = new EnumMap<>(Attribute.class);
        for (Attribute attribute : Attribute.values()) {
            attributeValueMap.put(attribute, 10);
        }
    }

    public int getAttribute(Attribute attribute) {
        return attributeValueMap.get(attribute);
    }

    public void increaseAttribute(Attribute attribute) {
        int value = attributeValueMap.get(attribute);
        if (value < 18) {
            value += 2;
        } else {
            value += 1;
        }
        attributeValueMap.put(attribute, value);
    }

    public void decreaseAttribute(Attribute attribute) {
        int value = attributeValueMap.get(attribute);
        if (value <= 18) {
            value -= 2;
        } else {
            value -= 1;
        }
        attributeValueMap.put(attribute, value);
    }

    public int getModifier(Attribute attribute) {
        return (attributeValueMap.get(attribute) - 10) / 2;
    }

    public boolean isPartialBoosted(Attribute attribute) {
        return attributeValueMap.get(attribute) % 2 == 1;
    }

}
