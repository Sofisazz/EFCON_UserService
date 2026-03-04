package com.example.userservice.specification.providers;

import com.example.userservice.entity.User;
import com.example.userservice.specification.SpecificationProvider;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AgeSpecificationProvider implements SpecificationProvider<User> {

    private static final String FILTER_KEY = "age";

    @Override
    public Specification<User> getSpecification(List<String> params) {

        return (root, query, cb) -> {
            if (params == null || params.isEmpty()) {
                return cb.conjunction();
            }

            int age = Integer.parseInt(params.get(0).trim());
            return cb.equal(root.get("age"), age);
        };

    }

    @Override
    public String getFilterKey() {
        return FILTER_KEY;
    }
}
