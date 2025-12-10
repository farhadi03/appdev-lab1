package ie.spring.heroes;

import ie.spring.heroes.daos.HeroRepository;
import ie.spring.heroes.daos.HeroRepositoryImplementation;
import ie.spring.heroes.daos.devdata.DC;
import ie.spring.heroes.daos.devdata.HeroesList;
import ie.spring.heroes.service.HeroService;
import ie.spring.heroes.service.HeroServiceImplBasic;
import ie.spring.heroes.service.HeroServiceImplFancy;

/**
 * The HeroesApplication class serves as the entry point of the application.
 * It demonstrates the use of different hero services to display hero data,
 * utilising a decoupled architecture via interfaces and implementations for
 * extensibility and testability.
 */
public class HeroesApplication {
    public static void main(String[] args) {
        // Instantiate a list of heroes from the DC universe.
        // DC() is an implementation of the HeroesList interface.
        HeroesList heroesList = new DC();

        // Create a repository to manage hero data, using the DC heroes list as the data source.
        // This adheres to the Repository pattern, abstracting data access.
        HeroRepository heroRepository = new HeroRepositoryImplementation(heroesList);

        // Instantiate a "basic" implementation of the HeroService, which uses the repository to access hero data.
        HeroService heroService = new HeroServiceImplBasic(heroRepository);

        // Display hero data using the basic presentation style.
        heroService.displayHeroesData();

        System.out.println();

        // Instantiate a "fancy" version of the HeroService, which may format or decorate hero output.
        HeroService heroServiceFancy = new HeroServiceImplFancy(heroRepository);

        // Display hero data using the fancy presentation style.
        heroServiceFancy.displayHeroesData();
    }
}
