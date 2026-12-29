package com.practice.memo.todo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.practice.memo.todo.Dto.PokemonDto;

@RestController
public class PokeApiController {
    
    @GetMapping("/pokemon/{id}")
    public void showPokemon(@PathVariable Long id) {
        String url = "https://pokeapi.co/api/v2/pokemon/" + id;
        RestTemplate restTemplate = new RestTemplate();
        PokemonDto pokemon = restTemplate.getForObject(url, PokemonDto.class);
    }
}
