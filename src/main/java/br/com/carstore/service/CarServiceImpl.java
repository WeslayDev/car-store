package br.com.carstore.service;

import br.com.carstore.dto.CarDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class CarServiceImpl implements CarService {

    private final List<CarDTO> carList;

    public CarServiceImpl() {
        this.carList = new ArrayList<>();
    }

    @Override
    public void save(CarDTO carDTO) {
        if (carDTO.getId() == null || carDTO.getId().isBlank()) {
            carDTO.setId(UUID.randomUUID().toString());
        }
        this.carList.add(carDTO);
    }

    @Override
    public void update(String id, CarDTO carDTO) {
        for (CarDTO existing : this.carList) {
            if (existing.getId() != null && existing.getId().equals(id)) {
                existing.setName(carDTO.getName());
                existing.setColor(carDTO.getColor());
                return;
            }
        }
    }

    @Override
    public List<CarDTO> findAll() {
        return new ArrayList<>(this.carList);
    }

    @Override
    public void deleteById(String id) {
        this.carList.removeIf(car -> car.getId() != null && car.getId().equals(id));
    }
}