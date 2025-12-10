package ie.spring.heroes.service;

import ie.spring.heroes.daos.HeroRepository;
import lombok.AllArgsConstructor;

// This is an implementation of HeroService.
// It requires a datasource - this will be wired into it at instantiation.
// It contains only one method - to display a list of heroes using toString method of each Hero.

@AllArgsConstructor
public class HeroServiceImplBasic implements HeroService {

    private final HeroRepository heroRepository;

    @Override
    public void displayHeroesData() {
        heroRepository.findAll().forEach(System.out::println);
    }

}
