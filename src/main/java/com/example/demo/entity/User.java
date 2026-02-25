package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "enter username")
    @Column(unique = true)
    private String username;

    @NotBlank(message = "enter password")
    @JsonIgnore
    private String password;

    @NotBlank(message = "enter email")
    @Email(message = "invalid email")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "enter fullname")
    private String fullname;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Expense> expenseList;
}
