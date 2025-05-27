package by.javaguru.profiler.persistence.model;

import by.javaguru.profiler.persistence.util.YearDateAttributeConverter;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Year;
import java.util.Objects;

@Builder(setterPrefix = "with")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "main_educations")
public class MainEducation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "sequence_number", nullable = false)
    private Integer sequenceNumber;

    @Convert(converter = YearDateAttributeConverter.class)
    @Column(name = "period_from", nullable = false, columnDefinition = "date")
    private Year periodFrom;

    @Convert(converter = YearDateAttributeConverter.class)
    @Column(name = "period_to", columnDefinition = "date")
    private Year periodTo;

    @Column(name = "present_time", nullable = false)
    private Boolean presentTime;

    @Column(name = "institution", nullable = false, length = 100)
    private String institution;

    @Column(name = "faculty", length = 40)
    private String faculty;

    @Column(name = "specialty", nullable = false, length = 100)
    private String specialty;

    @ManyToOne
    @JoinColumn(name = "degree_id")
    private Degree degree;

    @Override
    public String toString() {
        return "MainEducation{" +
                "id=" + id +
                ", sequenceNumber=" + sequenceNumber +
                ", periodFrom=" + periodFrom +
                ", periodTo=" + periodTo +
                ", presentTime=" + presentTime +
                ", institution='" + institution + '\'' +
                ", faculty='" + faculty + '\'' +
                ", specialty='" + specialty + '\'' +
                ", degree=" + degree.toString() +
                '}';
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MainEducation that = (MainEducation) o;
        return Objects.equals(id, that.id) && Objects.equals(sequenceNumber, that.sequenceNumber) && Objects.equals(periodFrom, that.periodFrom) && Objects.equals(periodTo, that.periodTo) && Objects.equals(presentTime, that.presentTime) && Objects.equals(institution, that.institution) && Objects.equals(faculty, that.faculty) && Objects.equals(specialty, that.specialty) && Objects.equals(degree, that.degree);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, sequenceNumber, periodFrom, periodTo, presentTime, institution, faculty, specialty, degree);
    }
}
