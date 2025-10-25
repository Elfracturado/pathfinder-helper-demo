package ru.elfracturado.pathfinderhelper.rules.domain;

public class Ancestry {
    private final String code;
    private String name;
    private AncestryAttributes ancestryAttributes;

    public Ancestry(String name) {
        this.name = name;
        this.code = "ancestry_" + name.toLowerCase();
        this.ancestryAttributes = new AncestryAttributes();
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public AncestryAttributes getAncestryAttributes() {
        return ancestryAttributes;
    }
}
