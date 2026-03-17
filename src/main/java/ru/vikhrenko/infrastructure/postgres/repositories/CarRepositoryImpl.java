package ru.vikhrenko.infrastructure.postgres.repositories;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import ru.vikhrenko.core.ports.mapping.dto.CarDto;
import ru.vikhrenko.core.ports.mapping.dto.ModelDto;
import ru.vikhrenko.core.ports.output.query.CarQuery;
import ru.vikhrenko.core.ports.output.repository.CarRepository;
import ru.vikhrenko.infrastructure.postgres.jpa.CarJpa;
import ru.vikhrenko.infrastructure.postgres.jpa.ModelJpa;
import ru.vikhrenko.infrastructure.postgres.mapping.CarMapper;
import ru.vikhrenko.infrastructure.postgres.repositories.jpa.CarJpaRepository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Repository
public class CarRepositoryImpl implements CarRepository {
    private final CarJpaRepository repository;
    private final CarMapper mapper;

    public CarRepositoryImpl(CarJpaRepository repository, CarMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Collection<CarDto> find(CarQuery query) {
        return repository.findAll(createSpecification(query)).stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public CarDto add(CarDto carDto) {
        return mapper.toDto(repository.save(mapper.toJpa(carDto)));
    }

    @Override
    public void delete(CarDto carDto) {
        CarJpa jpa = repository.findById(carDto.uuid()).get();
        jpa.delete();
        repository.save(jpa);
    }

    private Specification<CarJpa> createSpecification(CarQuery carQuery) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(criteriaBuilder.isFalse(root.get("removed")));
            QueryProcessor.VALUE.predicate(carQuery.price(), criteriaBuilder, root.get("price"), predicates);
            QueryProcessor.VALUE.predicate(carQuery.engineVolume(), criteriaBuilder, root.get("engineVolume"), predicates);
            QueryProcessor.VALUE.predicate(carQuery.power(), criteriaBuilder, root.get("power"), predicates);
            QueryProcessor.VALUE.predicate(carQuery.drive(), root.get("driveType"), predicates);
            QueryProcessor.VALUE.predicate(carQuery.color(), root.get("color"), predicates);
            QueryProcessor.VALUE.predicate(carQuery.bodyTypes(), root.get("bodyType"), predicates);
            QueryProcessor.VALUE.predicate(carQuery.fuelTypes(), root.get("engineType"), predicates);
            QueryProcessor.VALUE.predicate(carQuery.transmissionType(), root.get("transmissionType"), predicates);
            QueryProcessor.VALUE.predicateExact(carQuery.testDrive(), root.get("testDrive"), predicates, criteriaBuilder);
            QueryProcessor.VALUE.predicate(carQuery.uuids(), root.get("uuid"), predicates);
            if (carQuery.models() != null && !carQuery.models().isEmpty()) {
                Join<CarJpa, ModelJpa> join = root.join("model");
                QueryProcessor.VALUE.predicate(carQuery.models().stream().map(ModelDto::firmName).toList(), join.get("firmName"), predicates);
                QueryProcessor.VALUE.predicate(carQuery.models().stream().map(ModelDto::modelName).toList(), join.get("modelName"), predicates);
            }
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
