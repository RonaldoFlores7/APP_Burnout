package tp1.app_burnout.controllers;

import tp1.app_burnout.entities.Recomendacion;
import tp1.app_burnout.dtos.RecomendacionDTO;
import tp1.app_burnout.serviceinterfaces.IRecomendacionService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/recomendacion")
public class RecomendacionController {
    @Autowired
    private IRecomendacionService recS;

    @GetMapping
    public List<RecomendacionDTO> listar() {
        return recS.list().stream().map( x->{
            ModelMapper m=new ModelMapper();
            return m.map(x,RecomendacionDTO.class);
        }).collect(Collectors.toList());
    }
    @PostMapping
    public void registrar(@RequestBody RecomendacionDTO recdto) {
        ModelMapper m=new ModelMapper();
        Recomendacion rec=m.map(recdto,Recomendacion.class);
        recS.insert(rec);
    }
    @PutMapping
    public void modificar(@RequestBody RecomendacionDTO recdto) {
        ModelMapper m=new ModelMapper();
        Recomendacion rec =m.map(recdto,Recomendacion.class);
        recS.update(rec);
    }
    @DeleteMapping("/{idRecomendacion}")
    public void eliminar(@PathVariable("idRecomendacion") Integer idRecomendacion) {
        recS.delete(idRecomendacion);
    }
}
