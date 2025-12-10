package ie.spring.heroes.daos.entities;

import lombok.*;

import java.util.List;
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Hero {
    private String name;
    private String realName;
    private List<String> powers;


}
