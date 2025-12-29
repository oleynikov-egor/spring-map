package qa.guru.spring_map.services;

import qa.guru.spring_map.domain.Country;

public interface CountryService {
    Country addCountry(Country country);

    Country editCountryName(String oldName, String newName);
}
