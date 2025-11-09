package com.malachi.reactive_api.student;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "students") //in reactive programming there is no entity, use table.
public class Student {
    @Id
    private Integer id;
    private String firstname;
    private String lastname;
    private Integer age;
}
