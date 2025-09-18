package br.com.carstore.controller;

import br.com.carstore.dto.CarDTO;
import br.com.carstore.service.CarService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    private final CarService service;

    public HomeController(CarService service) {
        this.service = service;
    }

    @GetMapping("/cars")
    public String getCars(Model model) {
        model.addAttribute("cars", service.findAll());
        return "dashboard";
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("carDTO", new CarDTO());
        return "index";
    }

    @GetMapping("/sucesso")
    public String sucesso() {
        return "sucesso";
    }

    @GetMapping("/cars/delete/{id}")
    public String deleteCar(@PathVariable String id) {
        service.deleteById(id);
        return "redirect:/cars";
    }

    @PostMapping("/cars")
    public String createCar(@Valid @ModelAttribute("carDTO") CarDTO carDTO,
                            BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("carDTO", carDTO);
            return "index";
        }
        service.save(carDTO);
        return "redirect:/cars";
    }

    @GetMapping("/cars/edit/{id}")
    public String editCar(@PathVariable String id, Model model) {
        CarDTO carToEdit = service.findAll().stream()
                .filter(car -> car.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (carToEdit != null) {
            model.addAttribute("carDTO", carToEdit);
            return "edit";
        }
        return "redirect:/cars";
    }

    @PostMapping("/cars/update")
    public String updateCar(@Valid @ModelAttribute("carDTO") CarDTO carDTO,
                            BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("carDTO", carDTO);
            return "edit";
        }
        service.update(carDTO.getId(), carDTO);
        return "redirect:/cars";
    }
}