package com.example.userservice.specification;

import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public interface SpecificationManager<T> {

    Specification<T> get(String filterKey, List<String> params);
}
