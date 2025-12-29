package qa.guru.spring_map.data;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CountryRepository extends JpaRepository<CountryEntity, UUID> {
    CountryEntity findByCode(String code);

    CountryEntity findByName(String name);
}
