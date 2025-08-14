package dev.andersonGilvan.devFoods.Modules.Food.ErrorHandle;


import dev.andersonGilvan.devFoods.Modules.Food.ErrorHandle.DTO.MethodArgumentNotValidExceptionDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class ErrorHandle {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<MethodArgumentNotValidExceptionDTO>> methodArgumentNotValidException
            (MethodArgumentNotValidException ex) {
        List<MethodArgumentNotValidExceptionDTO> errs = new ArrayList<>();

        var errorsField = ex.getFieldErrors();

        errorsField.forEach((e) -> errs.add(new MethodArgumentNotValidExceptionDTO(e.getField(),
                e.getDefaultMessage()
        )));

        return ResponseEntity.badRequest().body(errs);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity methodArgumentTypeMismatchException(MethodArgumentTypeMismatchException ex) {

        return ResponseEntity.notFound().build();

    }

}
