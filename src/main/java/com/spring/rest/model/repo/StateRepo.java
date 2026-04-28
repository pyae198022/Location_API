package com.spring.rest.model.repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.rest.model.entity.State;

public interface StateRepo extends JpaRepository<State, Integer>{

}
