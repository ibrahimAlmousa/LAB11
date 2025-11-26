package inspringboot.lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Entity
@Table
@AllArgsConstructor
@NoArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @NotNull
    @Column(columnDefinition = "int not null")
    private Integer categoryID;

    @NotEmpty
    @Size(min = 3, max = 50)
    @Column(columnDefinition = "varchar(50) not null")
    private String title;

    @NotEmpty
    @Size(min = 3, max = 255)
    @Column(columnDefinition = "varchar(255) not null")
    private String content;

    @NotNull
    @Column(columnDefinition = "int not null")
    private Integer userID;

    @NotNull
    @Column(columnDefinition = "date not null")
    private LocalDate publishDate;
}
