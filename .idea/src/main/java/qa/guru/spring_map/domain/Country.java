package qa.guru.spring_map.domain;

import lombok.Data;
import qa.guru.spring_map.data.CountryEntity;

import java.util.UUID;

@Data
public class Country {
    private UUID id;
    private String name;
    private String code;
    private String coordinates;

    public Country() {
    }

    public Country(CountryEntity countryEntity) {
        this.id = countryEntity.getId();
        this.name = countryEntity.getName();
        this.code = countryEntity.getCode();
        this.coordinates = countryEntity.getCoordinates();
    }
}
