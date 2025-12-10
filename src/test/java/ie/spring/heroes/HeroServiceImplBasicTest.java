package ie.spring.heroes;

import ie.spring.heroes.daos.entities.Hero;
import ie.spring.heroes.daos.HeroRepository;
import ie.spring.heroes.service.HeroServiceImplBasic;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

/**
 * Unit test class for the HeroServiceImplBasic class.
 * This test verifies that the HeroServiceImplBasic class behaves correctly when interacting with
 * a mocked HeroRepository. It checks that the service's method to display hero data prints the correct
 * hero names to the console.
 */
class HeroServiceImplBasicTest {

    // The mock of HeroRepository which will be used to simulate repository behaviour
    private HeroRepository mockRepository;

    // The service under test, which is HeroServiceImplBasic
    private HeroServiceImplBasic heroService;

    // Used to capture console output during the test for assertions
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

    /**
     * This method sets up the test environment before each test method is run.
     * It initializes:
     * - A mocked HeroRepository to simulate database interaction.
     * - A HeroServiceImplBasic instance using the mock repository.
     * - Redirects System.out to capture printed output for assertions.
     */
    @BeforeEach
    void setUp() {
        // Create a mock HeroRepository so we can mock its behavior during the test
        mockRepository = mock(HeroRepository.class);

        // Create the service under test and inject the mock repository
        heroService = new HeroServiceImplBasic(mockRepository);

        // Capture System.out to validate printed output
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    /**
     * Test that the displayHeroesData method correctly prints the names of heroes.
     * This test simulates the scenario where the HeroServiceImplBasic interacts with a mock
     * HeroRepository to display the names of heroes to the console.
     */
    @Test
    void testDisplayHeroesData_printsAllHeroes() {
        // Arrange: Prepare mock data to be returned by the mockRepository
        List<Hero> mockHeroes = Arrays.asList(
                new Hero("Iron Man", "Tony Stark", List.of("Flight", "Tech")),
                new Hero("Thor", "Thor Odinson", List.of("Hammer", "Lightning"))
        );

        // Mock the behavior of the findAll() method to return the mockHeroes list
        when(mockRepository.findAll()).thenReturn(mockHeroes);

        // Act: Call the method that prints hero data to the console
        heroService.displayHeroesData();

        // Assert: Capture the console output and check that the hero names are printed
        String output = outputStreamCaptor.toString();

        // Verify that the output contains the expected hero names
        assertTrue(output.contains("Iron Man"));
        assertTrue(output.contains("Thor"));

        // Verify that the findAll method was called exactly once
        verify(mockRepository, times(1)).findAll();
    }
}
