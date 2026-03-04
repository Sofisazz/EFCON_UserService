package com.example.userservice.specification;

import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public interface SpecificationProvider<T> {
    Specification<T> getSpecification(List<String> params);
    String getFilterKey();
}
