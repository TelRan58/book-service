package telran.java58.book.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.*;

import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = "fullName")
@Builder
@Entity
public class Author {
    @Id
    private String fullName;
    @Singular
    @ManyToMany(mappedBy = "authors")
    private Set<Book> books;

    public Author(String fullName) {
        this.fullName = fullName;
    }
}
