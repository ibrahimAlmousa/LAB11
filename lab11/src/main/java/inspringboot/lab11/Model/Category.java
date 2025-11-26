package inspringboot.lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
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
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @NotEmpty
    @Size(min = 3, max = 30)
    @Column(columnDefinition = "varchar(30) not null")
    private String name;

    @NotEmpty
    @Size(min = 5, max = 200)
    @Column(columnDefinition = "varchar(200) not null")
    private String description;

    @Column(columnDefinition = "date not null")
    private LocalDate createdAt;
}
