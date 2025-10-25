package ru.elfracturado.pathfinderhelper.character.domain;

import ru.elfracturado.pathfinderhelper.common.Attribute;

import java.util.EnumMap;
import java.util.Map;

public class AttributeSlots {
    private final Map<AttributeBundleSlotType, AttributeBundle> attributeBundleSlots;

    public AttributeSlots() {
        attributeBundleSlots = new EnumMap<>(AttributeBundleSlotType.class);
    }

    public void put(AttributeBundle attributeBundle) {
        attributeBundleSlots.put(attributeBundle.attributeBundleSlotType(), attributeBundle);
    }

    public AttributeBundle get(AttributeBundleSlotType attributeBundleSlotType) {
        return attributeBundleSlots.get(attributeBundleSlotType);
    }

    public Attributes compute() {
        Attributes attributes = new Attributes();
        for (AttributeBundleSlotType attributeBundleSlotType : attributeBundleSlots.keySet()) {
            for (Attribute attribute : attributeBundleSlots.get(attributeBundleSlotType).attributeFlaws()) {
                attributes.decreaseAttribute(attribute);
            }
            for (Attribute attribute : attributeBundleSlots.get(attributeBundleSlotType).attributeBoosts()) {
                attributes.increaseAttribute(attribute);
            }
        }
        return attributes;
    }
}
