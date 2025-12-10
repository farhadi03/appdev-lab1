package ie.spring.heroes.service;

import ie.spring.heroes.daos.entities.Hero;
import ie.spring.heroes.daos.HeroRepository;
import lombok.AllArgsConstructor;

// This is an implementation of HeroService.
// It contains only one method - to display a list of heroes using toString method of each Hero.
// It includes @PostConstruct and @PreConstruct methods for post bean processing and pre-destroy bean processing.


@AllArgsConstructor
public class HeroServiceImplFancy implements HeroService{
    private final HeroRepository heroRepository;

    @Override
    public void displayHeroesData() {
        for (Hero hero : heroRepository.findAll()) {
            System.out.println(hero.getName() + " has powers of");
            for(String power: hero.getPowers()) {
                System.out.println("\t>> " + power);
            }
            System.out.println();
        }
    }


}
