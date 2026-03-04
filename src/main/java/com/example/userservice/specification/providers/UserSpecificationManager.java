package com.example.userservice.specification.providers;

import com.example.userservice.entity.User;
import com.example.userservice.exceptions.SpecificationException;
import com.example.userservice.specification.SpecificationManager;
import com.example.userservice.specification.SpecificationProvider;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class UserSpecificationManager implements SpecificationManager<User> {

    private final Map<String, SpecificationProvider<User>> providersMap;

    public UserSpecificationManager(List<SpecificationProvider<User>> userSpecifications) {
        this.providersMap = userSpecifications.stream().collect(Collectors.toMap(SpecificationProvider::getFilterKey, Function.identity()));
    }

    @Override
    public Specification<User> get(String filterKey, List<String> params) {
        if (providersMap.get(filterKey) == null) {
            throw new SpecificationException("По полю '" + filterKey + "' фильтровать нельзя");
        }

        return providersMap.get(filterKey).getSpecification(params);
    }
}