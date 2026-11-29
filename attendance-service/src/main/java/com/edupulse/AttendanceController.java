package com.edupulse;
import org.springframework.http.HttpStatus;import org.springframework.web.bind.annotation.*;import org.springframework.web.server.ResponseStatusException;import java.util.List;
@RestController @RequestMapping("/api/attendance") @CrossOrigin(origins="*")
public class AttendanceController {
 private final AttendanceRepository repository;
 public AttendanceController(AttendanceRepository repository){this.repository=repository;}
 @GetMapping public List<Attendance> all(){return repository.findAll();}
 @GetMapping("/{id}") public Attendance one(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Attendance create(@RequestBody Attendance body){body.id=null;return repository.save(body);}
 @PutMapping("/{id}") public Attendance update(@PathVariable Long id,@RequestBody Attendance body){if(!repository.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found");body.id=id;return repository.save(body);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){if(!repository.existsById(id))throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found");repository.deleteById(id);}
}
