package br.com.carstore.service;

import br.com.carstore.dto.CarDTO;
import java.util.List;

public interface CarService {
    void save(CarDTO carDTO);
    List<CarDTO> findAll();
    void deleteById(String id);
    void update(String id, CarDTO carDTO);
}