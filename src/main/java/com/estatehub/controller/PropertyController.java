package com.estatehub.controller;

import com.estatehub.model.Property;
import com.estatehub.repository.PropertyRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class PropertyController {

    private final PropertyRepository repo;

    public PropertyController(PropertyRepository repo) { this.repo = repo; }

    @ModelAttribute("types")
    public List<String> types() { return List.of("Villa", "Apartment", "House", "Plot", "Commercial"); }

    @ModelAttribute("statuses")
    public List<String> statuses() { return List.of("Available", "Sold"); }

    @GetMapping("/")
    public String home() { return "home"; }

    @GetMapping("/properties")
    public String list(@RequestParam(required = false) String location, Model model) {
        List<Property> list = (location == null || location.isBlank())
                ? repo.findAll() : repo.findByLocationContainingIgnoreCase(location.trim());
        model.addAttribute("properties", list);
        model.addAttribute("location", location);
        return "properties";
    }

    @GetMapping("/properties/new")
    public String addForm(Model model) {
        model.addAttribute("property", new Property());
        return "add-property";
    }

    @PostMapping("/properties")
    public String save(@Valid @ModelAttribute("property") Property property, BindingResult result,
                       RedirectAttributes ra) {
        if (result.hasErrors()) return "add-property";
        repo.save(property);
        ra.addFlashAttribute("msg", "Property added successfully");
        return "redirect:/properties";
    }

    @GetMapping("/properties/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("property", repo.findById(id).orElseThrow());
        return "details";
    }

    @GetMapping("/properties/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("property", repo.findById(id).orElseThrow());
        return "edit-property";
    }

    @PostMapping("/properties/{id}/update")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("property") Property property,
                         BindingResult result, RedirectAttributes ra) {
        if (result.hasErrors()) return "edit-property";
        property.setId(id);
        repo.save(property);
        ra.addFlashAttribute("msg", "Property updated successfully");
        return "redirect:/properties";
    }

    @PostMapping("/properties/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        repo.deleteById(id);
        ra.addFlashAttribute("msg", "Property deleted");
        return "redirect:/properties";
    }
}
