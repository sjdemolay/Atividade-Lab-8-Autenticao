package br.ufpb.dcx.dsc.repositorios.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PrefixoRepoValidator implements ConstraintValidator<PrefixoRepo, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.trim().isEmpty()) {
            return false; // Se for nulo ou vazio, já falha a validação
        }

        // Verifica se a string em minúsculo começa com "repo"
        return value.toLowerCase().startsWith("repo");
    }
}