package ie.spring.heroes.daos.devdata;

import ie.spring.heroes.daos.entities.Hero;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Getter
public class DC implements HeroesList {
    private final List<Hero> heroes = new ArrayList<>();

    // Default constructor populating the list.
    public DC() {
        List<String> powers = new ArrayList<String>();
        powers.add("Strength");
        powers.add("Flight");
        powers.add("Force truth");
        Hero ww = new Hero("Wonder Woman", "Diana Prince", powers);
        powers.remove(2);
        Hero sm = new Hero("Superman", "Clark Kent", powers);
        List<String> smPowers = new ArrayList<>();
        smPowers.add("Strength");
        smPowers.add("Sticky");
        smPowers.add("Spidey sense");
        Hero flash = new Hero("Flash", "Barry Allen", smPowers);
        heroes.add(ww);
        heroes.add(sm);
        heroes.add(flash);
    }
}
