package com.cydeo.Exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExceptionWrapper {

    private LocalDateTime timestamp;
    private Integer status;
    private String message;

    private String path;
    private Integer errorCount;
    private List<ValidationException> validationExceptionList;

    public ExceptionWrapper(String message, Integer status) {
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }
}