package com.springBoot.Spring.Mvc.Project.DTO;

import jakarta.validation.constraints.Email;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AddStudentDto {
    @NotBlank(message = "Name should be filled")
    @Size(min = 3,max=20)
    private String name;
    @Email
    private String email;


}