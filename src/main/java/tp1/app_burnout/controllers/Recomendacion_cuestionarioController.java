package tp1.app_burnout.controllers;

import tp1.app_burnout.entities.Recomendacion_cuestionario;
import tp1.app_burnout.dtos.Recomendacion_cuestionarioDTO;
import tp1.app_burnout.serviceinterfaces.IRecomendacion_cuestionarioService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/recomendacion_cuestionario")
public class Recomendacion_cuestionarioController {
    @Autowired
    private IRecomendacion_cuestionarioService recueS;

    @GetMapping
    public List<Recomendacion_cuestionarioDTO> listar() {
        return recueS.list().stream().map( x->{
            ModelMapper m=new ModelMapper();
            return m.map(x,Recomendacion_cuestionarioDTO.class);
        }).collect(Collectors.toList());
    }
    @PostMapping
    public void registrar(@RequestBody Recomendacion_cuestionarioDTO recuedto) {
        ModelMapper m=new ModelMapper();
        Recomendacion_cuestionario recue=m.map(recuedto,Recomendacion_cuestionario.class);
        recueS.insert(recue);
    }
    @PutMapping
    public void modificar(@RequestBody Recomendacion_cuestionarioDTO recuedto) {
        ModelMapper m=new ModelMapper();
        Recomendacion_cuestionario recue =m.map(recuedto,Recomendacion_cuestionario.class);
        recueS.update(recue);
    }
    @DeleteMapping("/{idRecomendacion_c}")
    public void eliminar(@PathVariable("idRecomendacion_c") Integer idRecomendacion_c) {
        recueS.delete(idRecomendacion_c);
    }
}
