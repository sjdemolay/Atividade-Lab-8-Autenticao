package br.ufpb.dcx.dsc.repositorios.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PrefixoRepoValidator.class) // Aponta para a classe que fará a lógica
@Target({ElementType.FIELD}) // Diz que essa anotação só pode ser usada em atributos/campos
@Retention(RetentionPolicy.RUNTIME)
public @interface PrefixoRepo {

    // A mensagem de erro padrão caso a validação falhe
    String message() default "O nome do repositório deve obrigatoriamente começar com o prefixo 'repo'";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}