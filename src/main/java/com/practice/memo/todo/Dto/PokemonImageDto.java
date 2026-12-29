package com.practice.memo.todo.Dto;

import lombok.Data;
/**
 * JSONがネストしている場合、DTOクラスを分けて定義することで、
 * JSONの構造に対応することができる。
 */
@Data
public class PokemonImageDto {
    private String front_default;
}
