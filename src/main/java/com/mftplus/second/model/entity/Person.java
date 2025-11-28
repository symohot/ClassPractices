package com.mftplus.second.model.entity;


import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Person {
    private String nationalCode;
    private String firstName;
    private String lastName;
    private String Address;
}
