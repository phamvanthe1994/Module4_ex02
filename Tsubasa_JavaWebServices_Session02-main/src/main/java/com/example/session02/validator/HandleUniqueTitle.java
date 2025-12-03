package com.example.session02.validator;

import com.example.session02.service.MovieService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class HandleUniqueTitle implements ConstraintValidator<UniqueTitle, String> {
    @Autowired
    private MovieService movieService;

    @Override
    public boolean isValid(String title, ConstraintValidatorContext constraintValidatorContext) {
        return !movieService.existsByTitle(title);
    }
}
