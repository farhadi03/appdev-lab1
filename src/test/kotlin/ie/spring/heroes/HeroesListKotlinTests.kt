package ie.spring.heroes

import ie.spring.heroes.daos.devdata.DC
import ie.spring.heroes.daos.devdata.HeroesList
import ie.spring.heroes.daos.devdata.Marvel
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class HeroesListKotlinTests {
    var heroesList: HeroesList? = null

    @Test
    fun countMarvelCharacters() {
        this.heroesList = Marvel()
        Assertions.assertEquals(2, this.heroesList!!.getHeroes().size)
    }

    @Test
    fun countDCCharacters() {
        this.heroesList = DC()
        Assertions.assertEquals(3, this.heroesList!!.getHeroes().size)
    }
}
