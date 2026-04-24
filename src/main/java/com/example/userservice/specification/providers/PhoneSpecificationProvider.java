package com.example.userservice.specification.providers;

import com.example.userservice.entity.User;
import com.example.userservice.specification.SpecificationProvider;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PhoneSpecificationProvider implements SpecificationProvider<User> {

    private static final String FILTER_KEY = "phone";

    @Override
    public Specification<User> getSpecification(List<String> params) {
        return (root, query, cb) -> {
            if (params == null || params.isEmpty()) {
                return cb.conjunction();
            }
            String phone = params.get(0).trim();
            return cb.equal(root.get("phone"), phone);
        };
    }

    @Override
    public String getFilterKey() {
        return FILTER_KEY;
    }
}
