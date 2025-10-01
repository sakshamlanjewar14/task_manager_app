package javaproject.task_manager_app.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Getter //for getter method
@Setter //for setter method
@AllArgsConstructor
@NoArgsConstructor
public class TaskDto {
    private Long id;

    private  String name;

    private String description;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date startdate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date enddate;

    private String priority;

    private String status;
}
