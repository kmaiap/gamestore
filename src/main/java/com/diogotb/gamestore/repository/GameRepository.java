package com.diogotb.gamestore.repository;

import org.springframework.data.repository.CrudRepository;

import com.diogotb.gamestore.model.Game;

public interface GameRepository extends CrudRepository<Game, Integer> {
}
