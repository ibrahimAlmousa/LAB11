package inspringboot.lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @NotEmpty(message = "username cannot be empty")
    @Size(min = 4, max = 25, message = "username must be between 4-25 characters")
    @Column(columnDefinition = "varchar(25) not null")
    private String userName;

    @NotEmpty(message = "password cannot be empty")
    @Size(min = 8, max = 50, message = "password must be between 8-50 characters")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,50}$", message = "password must contain uppercase, lowercase, number, and special character")
    @Column(columnDefinition = "varchar(50) not null")
    private String password;


    @NotEmpty(message = "email cannot be empty")
    @Email(message = "email must be valid")
    @Column(columnDefinition = "varchar(50) not null unique")
    private String email;

    @Column(columnDefinition = "date not null")
    private LocalDate registrationDate;
}
