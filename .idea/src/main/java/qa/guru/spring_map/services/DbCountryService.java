package qa.guru.spring_map.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import qa.guru.spring_map.data.CountryEntity;
import qa.guru.spring_map.data.CountryRepository;
import qa.guru.spring_map.domain.Country;

@Component
public class DbCountryService implements CountryService {

    private final CountryRepository countryRepository;

    @Autowired
    public DbCountryService(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    public Country findByCode(String code) {
        return new Country(countryRepository.findByCode(code));
    }

    @Override
    public Country addCountry(Country country) {
        CountryEntity countryEntity = new CountryEntity(country);
        countryRepository.save(countryEntity);
        return new Country(countryRepository.findByCode(country.getCode()));
    }

    @Override
    public Country editCountryName(String code, String newName) {
        CountryEntity entity = countryRepository.findByCode(code);
        entity.setName(newName);
        countryRepository.save(entity);
        return new Country(countryRepository.findByCode(code));
    }

    public void deleteCountryByName(String name) {
        countryRepository.delete(countryRepository.findByName(name));
    }
}
