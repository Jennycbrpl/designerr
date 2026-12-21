package com.designerr.api.designer;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/designers")
public class DesignerController {

    private final DesignerRepository designerRepository;

    public DesignerController(DesignerRepository designerRepository) {
        this.designerRepository = designerRepository;
    }

    @GetMapping
    public List<DesignerProfile> getAllDesigners() {
        return designerRepository.findAll();
    }
    @GetMapping("/{id}")
    public DesignerProfile getDesignerById(@PathVariable Integer id) {
        return designerRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Designer not found"));
}

    @PostMapping
    public DesignerProfile createDesigner(@RequestBody DesignerProfile designer) {
        return designerRepository.save(designer);
    }
}