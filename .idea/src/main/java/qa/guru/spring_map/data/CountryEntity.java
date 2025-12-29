package qa.guru.spring_map.data;

import jakarta.persistence.*;
import qa.guru.spring_map.domain.Country;

import java.util.Objects;
import java.util.UUID;


@Entity
@Table(name = "country", schema = "spring_map")
public class CountryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id", nullable = false, columnDefinition = "UUID default gen_random_uuid()")
    private UUID id;

    @Column(nullable = false)
    String name;

    @Column(nullable = false)
    String code;

    @Column(nullable = false, columnDefinition = "text")
    String coordinates;

    public CountryEntity() {
    }

    public CountryEntity(Country country) {
        this.id = country.getId();
        this.name = country.getName();
        this.coordinates = country.getCoordinates();
        this.code = country.getCode();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(String coordinates) {
        this.coordinates = coordinates;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CountryEntity that = (CountryEntity) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(code, that.code) && Objects.deepEquals(coordinates, that.coordinates);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, code, coordinates);
    }
}
