package tp1.app_burnout.controllers;

import tp1.app_burnout.entities.Cuestionario;
import tp1.app_burnout.dtos.CuestionarioDTO;
import tp1.app_burnout.serviceinterfaces.ICuestionarioService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/cuestionario")
public class CuestionarioController {
    @Autowired
    private ICuestionarioService cuesS;

    @GetMapping
    public List<CuestionarioDTO> listar() {
        return cuesS.list().stream().map( x->{
            ModelMapper m=new ModelMapper();
            return m.map(x,CuestionarioDTO.class);
        }).collect(Collectors.toList());
    }
    @PostMapping
    public void registrar(@RequestBody CuestionarioDTO cuesdto) {
        ModelMapper m=new ModelMapper();
        Cuestionario cues=m.map(cuesdto,Cuestionario.class);
        cuesS.insert(cues);
    }
    @PutMapping
    public void modificar(@RequestBody CuestionarioDTO cuesdto) {
        ModelMapper m=new ModelMapper();
        Cuestionario cues =m.map(cuesdto,Cuestionario.class);
        cuesS.update(cues);
    }
    @DeleteMapping("/{idCuestionario}")
    public void eliminar(@PathVariable("idCuestionario") Integer idCuestionario) {
        cuesS.delete(idCuestionario);
    }
}
