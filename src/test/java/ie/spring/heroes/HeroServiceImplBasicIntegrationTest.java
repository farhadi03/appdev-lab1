package ie.spring.heroes;

import ie.spring.heroes.daos.HeroRepository;
import ie.spring.heroes.daos.HeroRepositoryImplementation;
import ie.spring.heroes.daos.devdata.Marvel;
import ie.spring.heroes.daos.devdata.HeroesList;
import ie.spring.heroes.service.HeroServiceImplBasic;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Integration test for the HeroServiceImplBasic class.
 * This test verifies that the HeroServiceImplBasic class interacts with the HeroRepository and
 * correctly prints out the list of heroes to the console. It uses the Marvel HeroesList to simulate
 * a real-world scenario where heroes data is fetched and displayed.
 */
class HeroServiceImplBasicIntegrationTest {

    // The service under test: HeroServiceImplBasic which is responsible for displaying heroes data
    private HeroServiceImplBasic heroService;

    // Used to capture the console output during the test to validate printed data
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();

    /**
     * This method is called before each test.
     * It sets up the test environment by initializing necessary components:
     * - Creating a real Marvel HeroesList instance
     * - Initializing HeroRepository with the Marvel HeroesList
     * - Setting up the HeroServiceImplBasic with the repository
     * - Redirecting System.out to capture output printed by the service
     */
    @BeforeEach
    void setUp() {
        // Create a real implementation of HeroesList (Marvel)
        HeroesList marvel = new Marvel();

        // Inject the real HeroesList (Marvel) into the concrete HeroRepository
        HeroRepository repository = new HeroRepositoryImplementation(marvel);

        // Inject the repository into the HeroServiceImplBasic, which will use it to display heroes
        heroService = new HeroServiceImplBasic(repository);

        // Redirect System.out to capture printed output for assertions
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    /**
     * Test that the displayHeroesData method prints the correct hero names to the console.
     * The method should print hero names from the Marvel HeroesList.
     */
    @Test
    void testDisplayHeroesData_printsAllMarvelHeroes() {
        // Act: Invoke the displayHeroesData method, which prints hero names to the console
        heroService.displayHeroesData();

        // Capture the console output as a string (trim to remove any leading/trailing whitespace)
        String output = outputStreamCaptor.toString().trim();

        // Restore the original System.out (optional, but recommended to reset the system after capturing output)
        System.setOut(System.out);

        // Assert: The expected hero names should appear in the printed output
        assertTrue(output.contains("Thor"), "The output should contain 'Thor'");
        assertTrue(output.contains("Iron Man"), "The output should contain 'Iron Man'");
    }
}
