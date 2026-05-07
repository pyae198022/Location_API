package com.spring.rest.api.dto;

import java.util.ArrayList;
import java.util.function.Function;

import org.springframework.util.StringUtils;

import com.spring.rest.model.entity.Region_;
import com.spring.rest.model.entity.State;
import com.spring.rest.model.entity.State_;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;

public record StateSearch(
		Integer regionId,
		String keyword
		) {
	
	public Function<CriteriaBuilder, CriteriaQuery<State>> querFunc () {
		return cb -> {
			var cq = cb.createQuery(State.class);
			var root = cq.from(State.class);
			cq.select(root);
			
			var predicates = new ArrayList<Predicate>();
			var region = root.join(State_.REGION);
			
			if(null != regionId) {
				predicates.add(cb.equal(root.get(State_.REGION).get(Region_.ID), regionId));
			}
			
			if(StringUtils.hasLength(keyword)) {
				predicates.add(cb.or(
						cb.like(cb.lower(region.get(Region_.NAME)), keyword.toLowerCase().concat("%")),
						cb.like(cb.lower(root.get(State_.NAME)), keyword.toLowerCase().concat("%")),
						cb.like(cb.lower(root.get(State_.CAPITAL)), keyword.toLowerCase().concat("%"))
					));
			}
			
			cq.where(predicates.toArray(size -> new Predicate[size]));
			
			return cq;
		};
	}
}
