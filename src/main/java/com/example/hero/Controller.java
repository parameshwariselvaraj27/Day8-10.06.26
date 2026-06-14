package com.example.hero;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/heroes")
public class Controller {
    private List<Model> heroes = new ArrayList<>();
    @GetMapping
    public List<Model> getHeroes(){
        return heroes;
    }
    @PostMapping
    public Model addHero(@RequestBody Model hero){
        heroes.add(hero);
        return hero;
    }



}
