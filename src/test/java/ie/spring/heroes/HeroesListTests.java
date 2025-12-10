package ie.spring.heroes;

import ie.spring.heroes.daos.devdata.DC;
import ie.spring.heroes.daos.devdata.HeroesList;
import ie.spring.heroes.daos.devdata.Marvel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class HeroesListTests {
    HeroesList heroesList;
    @Test
    void countMarvelCharacters() {
        this.heroesList = new Marvel();
        Assertions.assertEquals(2, this.heroesList.getHeroes().size());
    }

    @Test
    void countDCCharacters() {
        this.heroesList = new DC();
        Assertions.assertEquals(3, this.heroesList.getHeroes().size());
    }
}