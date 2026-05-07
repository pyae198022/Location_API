package com.spring.rest;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import com.spring.rest.model.BaseRepoImpl;

@Configuration
@EnableJpaRepositories(repositoryBaseClass = BaseRepoImpl.class)
public class LocationApiConfig {

}
