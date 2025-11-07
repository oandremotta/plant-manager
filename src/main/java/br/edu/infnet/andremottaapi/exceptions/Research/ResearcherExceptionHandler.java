package br.edu.infnet.andremottaapi.exceptions.Research;

import br.edu.infnet.andremottaapi.controllers.ResearcherController;
import br.edu.infnet.andremottaapi.exceptions.Research.EmailAlreadyUsedException;
import br.edu.infnet.andremottaapi.exceptions.Research.OrcidAlreadyUsedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice(assignableTypes = ResearcherController.class)
public class ResearcherExceptionHandler {

    @ExceptionHandler(EmailAlreadyUsedException.class)
    public ResponseEntity<Map<String, Object>> handleEmailAlreadyUsed(EmailAlreadyUsedException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", OffsetDateTime.now().toString());
        body.put("status", HttpStatus.CONFLICT.value());
        body.put("error", ex.getMessage());
        body.put("code", "EMAIL_ALREADY_USED");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    @ExceptionHandler(OrcidAlreadyUsedException.class)
    public ResponseEntity<Map<String, Object>> handleOrcidAlreadyUsed(OrcidAlreadyUsedException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", OffsetDateTime.now().toString());
        body.put("status", HttpStatus.CONFLICT.value());
        body.put("error", ex.getMessage());
        body.put("code", "ORCID_ALREADY_USED");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }
}
