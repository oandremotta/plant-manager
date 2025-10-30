package br.edu.infnet.andremottaapi.exceptions.handler;

import br.edu.infnet.andremottaapi.domain.PlantSpecie;
import br.edu.infnet.andremottaapi.exceptions.PlantSpecieException.PlantSpecieException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalexceptoinHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        Map<String, String> map = new HashMap<String, String>();

        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String field = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            map.put(field, errorMessage);
        });

        return new ResponseEntity<Map<String, String>>(map, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(PlantSpecieException.class)
    public ResponseEntity<Map<String, String>> handlerPlantSpecieException(PlantSpecieException ex) {
        Map<String, String> map = new HashMap<String, String>();
        map.put("timestamp", LocalDateTime.now().toString());
        map.put("status", HttpStatus.BAD_REQUEST.toString());
        map.put("error", ex.getMessage());
        map.put("details", "Check the data.");

        return new ResponseEntity<Map<String, String>>(map, HttpStatus.BAD_REQUEST);
    }
}
