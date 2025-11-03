package tp1.app_burnout.controllers;

import tp1.app_burnout.entities.Pregunta;
import tp1.app_burnout.dtos.PreguntaDTO;
import tp1.app_burnout.serviceinterfaces.IPreguntaService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pregunta")
public class PreguntaController {
    @Autowired
    private IPreguntaService pregS;

    @GetMapping
    public List<PreguntaDTO> listar() {
        return pregS.list().stream().map( x->{
            ModelMapper m=new ModelMapper();
            return m.map(x,PreguntaDTO.class);
        }).collect(Collectors.toList());
    }
    @PostMapping
    public void registrar(@RequestBody PreguntaDTO pregdto) {
        ModelMapper m=new ModelMapper();
        Pregunta preg=m.map(pregdto,Pregunta.class);
        pregS.insert(preg);
    }
    @PutMapping
    public void modificar(@RequestBody PreguntaDTO pregdto) {
        ModelMapper m=new ModelMapper();
        Pregunta preg =m.map(pregdto,Pregunta.class);
        pregS.update(preg);
    }
    @DeleteMapping("/{idPregunta}")
    public void eliminar(@PathVariable("idPregunta") Integer idPregunta) {
        pregS.delete(idPregunta);
    }
}
