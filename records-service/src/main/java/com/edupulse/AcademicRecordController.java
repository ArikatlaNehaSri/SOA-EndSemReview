package com.edupulse;
import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;import org.springframework.web.server.ResponseStatusException;import java.util.List;
@RestController @RequestMapping("/api/records") @CrossOrigin(origins="*")
public class AcademicRecordController {
 private final AcademicRecordRepository repository;
 public AcademicRecordController(AcademicRecordRepository repository){this.repository=repository;}
 @GetMapping public List<AcademicRecord> all(){return repository.findAll();}
 @GetMapping("/{id}") public AcademicRecord one(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public AcademicRecord create(@RequestBody AcademicRecord body){body.id=null;return repository.save(body);}
 @PutMapping("/{id}") public AcademicRecord update(@PathVariable Long id,@RequestBody AcademicRecord body){if(!repository.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found");body.id=id;return repository.save(body);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){if(!repository.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found");repository.deleteById(id);}
}
