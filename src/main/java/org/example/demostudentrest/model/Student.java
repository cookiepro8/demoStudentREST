package org.example.demostudentrest.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ModelAttribute;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class Student {
    private int sId;
    private String sName;
    private int marks;
}
