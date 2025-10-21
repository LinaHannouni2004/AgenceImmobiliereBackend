package ma.emsi.linahannouni.agenceimmo.web;


import ma.emsi.linahannouni.agenceimmo.dtos.AppartementDto;
import ma.emsi.linahannouni.agenceimmo.services.AppartementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/appartements")
public class AppartementController {

    @Autowired
    private AppartementService appartementService;

    @GetMapping
    public List<AppartementDto> getAppartements() {
       return appartementService.getAppartements();

    }

    @GetMapping("/{id}")
    public AppartementDto getAppartement(@PathVariable Long id) {
        return appartementService.getAppartement(id);
    }

    @PostMapping
    public AppartementDto save(@RequestBody AppartementDto appartementDto) {
        return appartementService.save(appartementDto);
    }

    @PutMapping("/{id}")
    public AppartementDto update(@PathVariable Long id ,@RequestBody AppartementDto appartementDto) {
        return appartementService.update(id, appartementDto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        appartementService.deleteAppartement(id);
    }
}
