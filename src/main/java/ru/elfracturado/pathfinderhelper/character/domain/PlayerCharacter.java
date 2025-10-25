package ru.elfracturado.pathfinderhelper.character.domain;


public class PlayerCharacter {

    private String name;

    private Attributes attributes;

    public PlayerCharacter(String name) {
        this.name = name;
        this.attributes = new Attributes();
    }

    public static PlayerCharacter createPlayerCharacter() {
        return new PlayerCharacter("Unnamed character");
    }

    public void renamePlayerCharacter(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Attributes getAttributes() {
        return attributes;
    }

}
