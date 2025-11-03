package tp1.app_burnout.controllers;

import tp1.app_burnout.entities.TipoUsuario;
import tp1.app_burnout.dtos.TipoUsuarioDTO;
import tp1.app_burnout.serviceinterfaces.ITipoUsuarioService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tipoUsuarios")
public class TipoUsuarioController {
    @Autowired
    private ITipoUsuarioService tuS;

    @GetMapping
    public List<TipoUsuarioDTO> listar() {
        return tuS.list().stream().map( x->{
            ModelMapper m=new ModelMapper();
            return m.map(x,TipoUsuarioDTO.class);
        }).collect(Collectors.toList());
    }
    @PostMapping
    public void registrar(@RequestBody TipoUsuarioDTO tudto) {
        ModelMapper m=new ModelMapper();
        TipoUsuario tu=m.map(tudto,TipoUsuario.class);
        tuS.insert(tu);
    }
    @PutMapping
    public void modificar(@RequestBody TipoUsuarioDTO tudto) {
        ModelMapper m=new ModelMapper();
        TipoUsuario tu=m.map(tudto,TipoUsuario.class);
        tuS.update(tu);
    }
    @DeleteMapping("/{idTipoUsuario}")
    public void eliminar(@PathVariable("idTipoUsuario") Integer idTipoUsuario) {
        tuS.delete(idTipoUsuario);
    }
}
