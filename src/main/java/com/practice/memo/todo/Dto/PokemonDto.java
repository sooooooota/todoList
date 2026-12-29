package com.practice.memo.todo.Dto;

import lombok.Data;

@Data
public class PokemonDto {
    private Long id;
    private String name;
    private PokemonImageDto sprites;
}
