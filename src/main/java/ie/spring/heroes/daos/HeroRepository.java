package ie.spring.heroes.daos;

import ie.spring.heroes.daos.entities.Hero;

import java.util.List;

// A real interface would have lots more functionality!

public interface HeroRepository {
    List<Hero> findAll();
}
