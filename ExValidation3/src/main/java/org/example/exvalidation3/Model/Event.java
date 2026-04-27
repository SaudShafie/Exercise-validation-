package org.example.exvalidation3.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.hibernate.validator.constraints.UniqueElements;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Event {
    @NotNull
    @Size(min = 2, message = "Id should be at least 2 character")

    private String id;
    @NotNull
    @Size(min = 15, message = "Description should be at least 15 character")
    private String description;
    @NotNull
    @Min(25)
    private int capacity;
    //The start and end date can be in the past, present or future (Can not use the @PastOrPresent or @Future)
    //what if the user have an event in the past and want to docoment it ??

    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd")

    private LocalDate startDate;
    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;
}
