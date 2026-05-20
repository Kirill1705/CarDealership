package ru.vikhrenko.infrastructure.rest;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import reactor.core.publisher.Mono;
import ru.vikhrenko.core.exception.StorageServiceUnavailableException;
import ru.vikhrenko.core.ports.output.rest.StorageService;
import ru.vikhrenko.dto.CarDto;
import ru.vikhrenko.dto.SparePartDto;
import ru.vikhrenko.exception.EntityNotFoundException;

import java.util.UUID;

@Component
@AllArgsConstructor
public class StorageServiceWebImpl implements StorageService {
    private final WebClient webClient;


    @Override
    public SparePartDto getSparePart(UUID uuid) {
        try {
            return webClient.get()
                    .uri(uriBuilder -> uriBuilder.path("/api/stock/sparepart/find")
                            .queryParam("id", uuid)
                            .build())
                    .retrieve()
                    .onStatus(httpStatusCode -> httpStatusCode.value() == 404, clientResponse -> Mono.error(new EntityNotFoundException(SparePartDto.class)))
                    .bodyToMono(SparePartDto.class)
                    .block();
        }
        catch (WebClientRequestException e) {
            throw new StorageServiceUnavailableException();
        }
    }

    @Override
    public CarDto getCar(UUID uuid) {
        try {
            return webClient.get()
                    .uri(uriBuilder -> uriBuilder.path("/api/client/car/get")
                            .queryParam("id", uuid)
                            .build())
                    .retrieve()
                    .onStatus(httpStatusCode -> httpStatusCode.value() == 404, clientResponse -> Mono.error(new EntityNotFoundException(CarDto.class)))
                    .bodyToMono(CarDto.class)
                    .block();
        }
        catch (WebClientRequestException e) {
            throw new StorageServiceUnavailableException();
        }
    }
}
