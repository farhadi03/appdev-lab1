package ie.spring.heroes.daos;

import ie.spring.heroes.daos.devdata.HeroesList;
import ie.spring.heroes.daos.entities.Hero;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
public class HeroRepositoryImplementation implements HeroRepository {
    private HeroesList heroesList;

    // The HeroesList is injected at construction.
    public HeroRepositoryImplementation(HeroesList heroesList) {
        this.heroesList = heroesList;
    }

    @Override
    public List<Hero> findAll() {
        return heroesList.getHeroes();
    }
}
