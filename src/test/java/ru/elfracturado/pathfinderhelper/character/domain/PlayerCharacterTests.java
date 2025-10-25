package ru.elfracturado.pathfinderhelper.character.domain;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PlayerCharacterTests {

    @Test
    public void shouldCreatePlayerCharacter_whenCreatePlayerCharacterCalled() {
        PlayerCharacter playerCharacter = PlayerCharacter.createPlayerCharacter();
        assertNotNull(playerCharacter);
    }

    @Test
    public void shouldHaveName_whenCreated() {
        PlayerCharacter playerCharacter = PlayerCharacter.createPlayerCharacter();
        assertNotNull(playerCharacter.getName());
    }

    @Test
    public void shouldChangeName_whenRenamePlayerCharacterCalled() {
        PlayerCharacter playerCharacter = PlayerCharacter.createPlayerCharacter();
        playerCharacter.renamePlayerCharacter("Character");
        assertEquals("Character", playerCharacter.getName());
    }

    @Test
    public void shouldHaveAttributes_whenCreated() {
        PlayerCharacter playerCharacter = PlayerCharacter.createPlayerCharacter();
        assertNotNull(playerCharacter.getAttributes());

    }



}
