package ru.elfracturado.pathfinderhelper.rules.domain;

import org.apache.commons.collections4.set.UnmodifiableSet;
import ru.elfracturado.pathfinderhelper.common.Attribute;

import java.util.EnumSet;
import java.util.Set;

public class AncestryAttributes {
    private Set<Attribute> fixedAttributeBoosts;
    private Set<Attribute> fixedAttributeFlaws;
    private int freeAttributeBoosts;

    private int remainingSlots() {
        return 6 - (fixedAttributeBoosts.size() + fixedAttributeFlaws.size() + freeAttributeBoosts);
    }

    public AncestryAttributes() {
        fixedAttributeBoosts = EnumSet.noneOf(Attribute.class);
        fixedAttributeFlaws = EnumSet.noneOf(Attribute.class);
        freeAttributeBoosts = 0;
    }

    public void addBoost(Attribute attribute) {
        if (!fixedAttributeFlaws.contains(attribute)) {
            if (remainingSlots() <= 0) {
                throw new IllegalArgumentException("Too many boosts");
            } else {
                fixedAttributeBoosts.add(attribute);
            }
        } else {
            throw new IllegalArgumentException("Attribute " + attribute.name() + " is already set as flaw");
        }
    }

    public void addFlaw(Attribute attribute) {
        if (!fixedAttributeBoosts.contains(attribute)) {
            if (remainingSlots() <= 0) {
                throw new IllegalArgumentException("Too many flaws");
            } else {
                fixedAttributeFlaws.add(attribute);
            }
        } else {
            throw new IllegalArgumentException("Attribute " + attribute.name() + " is already set as boost");
        }
    }

    public void deleteBoost(Attribute attribute) {
        if (!fixedAttributeBoosts.contains(attribute)) {
            throw new IllegalArgumentException("Attribute " + attribute.name() + " is not set as boost");
        } else {
            fixedAttributeBoosts.remove(attribute);
        }
    }

    public void deleteFlaw(Attribute attribute) {
        if (!fixedAttributeFlaws.contains(attribute)) {
            throw new IllegalArgumentException("Attribute " + attribute.name() + " is not set as flaw");
        } else {
            fixedAttributeFlaws.remove(attribute);
        }
    }

    public Set<Attribute> getBoosts() {

        return UnmodifiableSet.unmodifiableSet(fixedAttributeBoosts);
    }

    public Set<Attribute> getFlaws() {
        return UnmodifiableSet.unmodifiableSet(fixedAttributeFlaws);
    }

    public void setFreeBoosts(int value) {
        if (value <= remainingSlots()) {
            if (value >= 0) {
                this.freeAttributeBoosts = value;
            } else {
                throw new IllegalArgumentException("Count of free boosts can't be less than 0");
            }
        } else {
            throw new IllegalArgumentException("Too many free boosts");
        }
    }

    public int getFreeBoosts() {
        return freeAttributeBoosts;
    }

}
