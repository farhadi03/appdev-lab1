package ie.spring.heroes

import ie.spring.heroes.daos.HeroRepository
import ie.spring.heroes.daos.HeroRepositoryImplementation
import ie.spring.heroes.daos.devdata.DC
import ie.spring.heroes.daos.devdata.Marvel
import ie.spring.heroes.daos.entities.Hero
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

/**
 * Integration-style unit tests for HeroRepositoryImplementation using real HeroesList data sources.
 * These tests verify that constructor-based dependency injection (DI) correctly injects different
 * implementations of HeroesList (DC and Marvel) into the repository and that the data is returned as expected.
 */
class HeroRepositoryConstructorDIKotlinTest {
    /**
     * Test that injecting the DC heroes list via constructor returns the correct number of heroes.
     * The DC implementation is expected to provide 3 heroes.
     */
    @Test
    fun testHeroWiringDC_ConstructorDI() {
        // Inject DC HeroesList into the repository via constructor
        val heroRepo: HeroRepository = HeroRepositoryImplementation(DC())

        // Assert that the repository returns exactly 3 heroes
        val heroes = heroRepo.findAll()
        Assertions.assertEquals(3, heroes.size, "DC heroes list should return 3 heroes.")
        Assertions.assertTrue(heroes.stream().anyMatch { h: Hero? -> h!!.getName() == "Flash" })
    }

    /**
     * Test that injecting the Marvel heroes list via constructor returns the correct number of heroes.
     * The Marvel implementation is expected to provide 2 heroes.
     */
    @Test
    fun testHeroWiringMarvel_ConstructorDI() {
        // Inject Marvel HeroesList into the repository via constructor
        val heroRepo: HeroRepository = HeroRepositoryImplementation(Marvel())

        // Assert that the repository returns exactly 2 heroes
        val heroes = heroRepo.findAll()
        Assertions.assertEquals(2, heroes.size, "Marvel heroes list should return 2 heroes.")
        Assertions.assertTrue(heroes.stream().anyMatch { h: Hero? -> h!!.getName() == "Thor" })
    }
}