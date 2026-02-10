package net.pic_technology.pic_technology_site_backend.exception;

import java.util.Date;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AccountStatusException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.security.SignatureException;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import net.pic_technology.pic_technology_site_backend.dto.ErrorMessageDTO;

@RestControllerAdvice
public class ExceptionControllerHandler {
    @ExceptionHandler(EntityExistsException.class)
    @ResponseStatus(value = HttpStatus.CONFLICT)
    public ErrorMessageDTO handleEntityExistExceptions(EntityExistsException ex) {
        return new ErrorMessageDTO(
                HttpStatus.CONFLICT.value(),
                new Date(),
                ex.getMessage());
    }

    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    public ErrorMessageDTO handleEntityNotFoundException(EntityNotFoundException ex) {
        return new ErrorMessageDTO(
                HttpStatus.NOT_FOUND.value(),
                new Date(),
                ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    public ErrorMessageDTO handleValidationExceptions(MethodArgumentNotValidException ex) {
        String messageError = "";
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            // messageError += (fieldError.getField() + " : " + fieldError.getDefaultMessage()+", ");
            messageError += fieldError.getDefaultMessage()+", ";
        }
        return new ErrorMessageDTO(
                HttpStatus.BAD_REQUEST.value(),
                new Date(),
                messageError);
    }

    @ExceptionHandler(BadCredentialsException.class)
    @ResponseStatus(value = HttpStatus.UNAUTHORIZED)
    public ErrorMessageDTO handleBadCredentialsException(BadCredentialsException ex) {
        return new ErrorMessageDTO(
                HttpStatus.UNAUTHORIZED.value(),
                new Date(),
                "Adresse ou mot de passe incorrect");
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    @ResponseStatus(value = HttpStatus.NOT_FOUND)
    public ErrorMessageDTO handleUsernameNotFoundException(UsernameNotFoundException ex) {
        return new ErrorMessageDTO(
                HttpStatus.NOT_FOUND.value(),
                new Date(),
                ex.getMessage());
    }

    @ExceptionHandler(BadRequestException.class)
    @ResponseStatus(value = HttpStatus.BAD_REQUEST)
    public ErrorMessageDTO handleBadRequestException(BadRequestException ex) {
        return new ErrorMessageDTO(
                HttpStatus.BAD_REQUEST.value(),
                new Date(),
                ex.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(value = HttpStatus.FORBIDDEN)
    public ErrorMessageDTO handleAccessDeniedException(AccessDeniedException ex) {
        return new ErrorMessageDTO(
                HttpStatus.FORBIDDEN.value(),
                new Date(),
                ex.getMessage());
    }

    @ExceptionHandler(AccountStatusException.class)
    @ResponseStatus(value = HttpStatus.FORBIDDEN)
    public ErrorMessageDTO handleAccountStatusException(AccountStatusException ex) {
        return new ErrorMessageDTO(
                HttpStatus.FORBIDDEN.value(),
                new Date(),
                ex.getMessage());
    }

    @ExceptionHandler(SignatureException.class)
    @ResponseStatus(value = HttpStatus.FORBIDDEN)
    public ErrorMessageDTO handleSignatureException(SignatureException ex) {
        return new ErrorMessageDTO(
                HttpStatus.FORBIDDEN.value(),
                new Date(),
                ex.getMessage());
    }

    @ExceptionHandler(value = { ExpiredJwtException.class })
    @ResponseStatus(value = HttpStatus.FORBIDDEN)
    public ErrorMessageDTO handleExpiredJwtException(ExpiredJwtException ex) {
        return new ErrorMessageDTO(
                HttpStatus.FORBIDDEN.value(),
                new Date(),
                "token expired");
    }

    // @ExceptionHandler(value = {ExpiredRefreshTokenException.class})
    // @ResponseStatus(value = HttpStatus.FORBIDDEN)
    // public ErrorMessageDTO
    // handleExpiredRefreshTokenException(ExpiredRefreshTokenException ex,
    // WebRequest request){
    // return new ErrorMessageDTO(
    // HttpStatus.FORBIDDEN.value(),
    // new Date(),
    // ex.getMessage(),

    // );
    // }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
    public ErrorMessageDTO globalException(Exception exception) {

        return new ErrorMessageDTO(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                new Date(),
                exception.getMessage());
    }
}
