package com.edupulse;
import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;import org.springframework.web.server.ResponseStatusException;import java.util.List;
@RestController @RequestMapping("/api/students") @CrossOrigin(origins="*")
public class StudentController {
 private final StudentRepository repository;
 public StudentController(StudentRepository repository){this.repository=repository;}
 @GetMapping public List<Student> all(){return repository.findAll();}
 @GetMapping("/{id}") public Student one(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Student create(@RequestBody Student body){body.id=null;return repository.save(body);}
 @PutMapping("/{id}") public Student update(@PathVariable Long id,@RequestBody Student body){if(!repository.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found");body.id=id;return repository.save(body);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){if(!repository.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found");repository.deleteById(id);}
}
