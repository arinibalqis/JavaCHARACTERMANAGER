
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== CHARACTER MANAGER ===");

        Character character1 = new Character(
            1, "Arthur", 5, CharacterType.WARRIOR
        );

        Character character2 = new Character(
            2, "Merlin", 10, CharacterType.MAGE
        );

        Character character3 = new Character(
            3, "Robin", 7, CharacterType.ARCHER
        );

        System.out.println("\n=== DATA KARAKTER ===");
        System.out.println(character1);
        System.out.println(character2);
        System.out.println(character3);

        System.out.println("\n=== DEMO LEVEL UP ===");
        character1.levelUp();
        System.out.println(character1);

        System.out.println("\n=== DEMO MANA DAN ISALIVE ===");

        Character character4 = new Character(
            4, "Necro", 8, CharacterType.MAGE
        );

        character4.setMana(150);

        System.out.println("Mana: " + character4.getMana());
        System.out.println("Is Alive: " + character4.isAlive());

    }
}
