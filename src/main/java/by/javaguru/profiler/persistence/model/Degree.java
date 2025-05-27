package by.javaguru.profiler.persistence.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.Objects;

@Builder(setterPrefix = "with")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "degrees")
public class Degree {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "degree_name", nullable = false)
    private String name;

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || getClass() !=obj.getClass()) return false;
        Degree degree = (Degree) obj;
        return Objects.equals(id, degree.id) && Objects.equals(name, degree.name) ;
    }

    @Override
    public String toString() {
        return "Degree{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

}
