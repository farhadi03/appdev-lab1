package ie.spring.heroes.daos.devdata;

import ie.spring.heroes.daos.entities.Hero;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Getter
public class Marvel implements HeroesList {
    private final List<Hero> heroes = new ArrayList<>();

    public Marvel() {
        List<String> powers = new ArrayList<String>();
        powers.add("Strength");
        powers.add("Flight");
        powers.add("Hammer");
        Hero ww = new Hero("Thor", "Thor", powers);
        powers.remove(2);
        powers.add("Iron Suits gadgets");
        Hero sm = new Hero("Iron Man", "Tony Stark", powers);
        heroes.add(ww);
        heroes.add(sm);
    }

}
