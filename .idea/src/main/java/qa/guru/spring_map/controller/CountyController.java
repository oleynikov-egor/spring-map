package qa.guru.spring_map.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import qa.guru.spring_map.domain.Country;
import qa.guru.spring_map.services.CountryService;
import qa.guru.spring_map.services.DbCountryService;

@RestController
@RequestMapping("api/country")
public class CountyController {

    private final DbCountryService countryService;

    @Autowired
    public CountyController(CountryService countryService) {
        this.countryService = (DbCountryService) countryService;
    }

    @GetMapping()
    public Country findByCode(@RequestParam String code) {
        return countryService.findByCode(code);
    }

    @PostMapping()
    public Country addCountry(@RequestBody Country country) {
        return countryService.addCountry(country);
    }

    @PatchMapping()
    public Country editCountry(@RequestParam String code, @RequestParam String newName) {
        return countryService.editCountryName(code, newName);
    }

    @DeleteMapping()
    public void deleteCountry(@RequestParam String name) {
        countryService.deleteCountryByName(name);
    }
}
