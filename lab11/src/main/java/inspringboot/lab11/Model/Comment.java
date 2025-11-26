package inspringboot.lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @NotNull
    @Column(columnDefinition = "int not null")
    private Integer userID;

    @NotNull
    @Column(columnDefinition = "int not null")
    private Integer postID;

    @NotEmpty
    @Column(columnDefinition = "varchar(255) not null")
    private String content;

    @NotNull
    @Column(columnDefinition = "date not null")
    private LocalDate commentDate;
}
