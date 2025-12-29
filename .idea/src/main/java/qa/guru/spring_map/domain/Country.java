package qa.guru.spring_map.domain;

import qa.guru.spring_map.data.CountryEntity;

import java.util.UUID;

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
}
