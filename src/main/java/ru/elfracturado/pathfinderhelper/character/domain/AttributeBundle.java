package ru.elfracturado.pathfinderhelper.character.domain;

import ru.elfracturado.pathfinderhelper.common.Attribute;

import java.util.Set;

public record AttributeBundle(Set<Attribute> attributeBoosts,
                              Set<Attribute> attributeFlaws,
                              int freeAttributeBoosts,
                              AttributeBundleSlotType attributeBundleSlotType) {


}
