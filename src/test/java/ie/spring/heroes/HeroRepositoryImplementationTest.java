package ie.spring.heroes;

import ie.spring.heroes.daos.HeroRepositoryImplementation;
import ie.spring.heroes.daos.devdata.HeroesList;
import ie.spring.heroes.daos.entities.Hero;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the HeroRepositoryImplementation class.
 * These tests mock the HeroesList and ensure that the HeroRepositoryImplementation correctly calls the HeroesList
 * to return a list of heroes or an empty list if no heroes are available.
 */
class HeroRepositoryImplementationTest {

    // Mocking HeroesList interface to simulate data fetching without actual data storage
    private HeroesList mockHeroesList;

    // The HeroRepositoryImplementation under test
    private HeroRepositoryImplementation heroRepository;

    /**
     * Sets up the test environment by initializing the mock HeroesList and the HeroRepositoryImplementation.
     * This method is called before each test.
     */
    @BeforeEach
    void setUp() {
        // Mock HeroesList to simulate the data source
        mockHeroesList = mock(HeroesList.class);

        // Initialize the HeroRepositoryImplementation with the mocked HeroesList
        heroRepository = new HeroRepositoryImplementation(mockHeroesList);
    }

    /**
     * Test that the findAll method of HeroRepositoryImplementation returns the list of heroes from the mocked HeroesList.
     */
    @Test
    void testFindAllReturnsHeroesFromHeroesList() {
        // Arrange: Create mock data for the heroes
        List<Hero> sampleHeroes = List.of(
                new Hero("Spider-Man", "Peter Parker", List.of("Agility", "Web-shooting")),
                new Hero("Black Panther", "T'Challa", List.of("Strength", "Technology"))
        );

        // Mock the behavior of the mockHeroesList to return the sampleHeroes when getHeroes() is called
        when(mockHeroesList.getHeroes()).thenReturn(sampleHeroes);

        // Act: Call the findAll method, which internally calls getHeroes()
        List<Hero> result = heroRepository.findAll();

        // Assert: Verify that the returned list has 2 heroes and the first hero is Spider-Man
        assertEquals(2, result.size(), "The size of the hero list should be 2.");
        assertEquals("Spider-Man", result.get(0).getName(), "The first hero should be Spider-Man.");

        // Verify that getHeroes was called exactly once during the test
        verify(mockHeroesList, times(1)).getHeroes();
    }

    /**
     * Test that the findAll method of HeroRepositoryImplementation returns an empty list
     * if the HeroesList does not contain any heroes.
     */
    @Test
    void testFindAllReturnsEmptyListWhenNoHeroes() {
        // Arrange: Mock getHeroes() to return an empty list
        when(mockHeroesList.getHeroes()).thenReturn(List.of());

        // Act: Call the findAll method, which will call the mocked getHeroes method
        List<Hero> result = heroRepository.findAll();

        // Assert: Verify that the result is an empty list
        assertTrue(result.isEmpty(), "The hero list should be empty when no heroes are available.");

        // Verify that getHeroes was called exactly once
        verify(mockHeroesList, times(1)).getHeroes();
    }
}
