package com.example.userservice.specification.providers;

import com.example.userservice.entity.User;
import com.example.userservice.specification.SpecificationProvider;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EmailSpecificationProvider implements SpecificationProvider<User> {

    private static final String FILTER_KEY = "email";

    @Override
    public Specification<User> getSpecification(List<String> params) {
        return (root, query, cb) -> {
            if (params == null || params.isEmpty()) {
                return cb.conjunction();
            }
            String email = params.get(0).trim().toLowerCase();
            return cb.equal(cb.lower(root.get("email")), email);
        };
    }

    @Override
    public String getFilterKey() {
        return FILTER_KEY;
    }
}
