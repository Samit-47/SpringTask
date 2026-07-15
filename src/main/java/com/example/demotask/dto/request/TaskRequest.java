package com.example.demotask.dto.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.aspectj.bridge.IMessage;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public  class TaskRequest {
    @NotBlank(message = "Title is must required")
    private String title;

    private String description;

    @NotBlank(message = "Status is must required")
    private String status;

    @NotNull(message = "Due Date to be set")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date dueDate;
}
