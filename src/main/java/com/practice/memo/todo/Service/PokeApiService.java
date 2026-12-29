package com.practice.memo.todo.Service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestTemplate;

import com.practice.memo.todo.Dto.PokemonDto;

@Service
public class PokeApiService {
    
    public String showPokemon(@PathVariable Long id) {
        // 図鑑番号に対応するポケモンAPIのURLを作成
        String url = "https://pokeapi.co/api/v2/pokemon/" + id;
        // RestTemplateを使用してAPIからポケモンの情報を取得
        RestTemplate restTemplate = new RestTemplate();
        // APIから取得したJSONをPokemonDtoクラスにマッピング
        PokemonDto pokemon = restTemplate.getForObject(url, PokemonDto.class);
        // 取得したポケモンの情報から画像URLを返す
        return pokemon.getSprites().getFront_default();
    }

}
