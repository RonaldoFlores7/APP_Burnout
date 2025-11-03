package tp1.app_burnout.controllers;

import tp1.app_burnout.entities.Respuesta;
import tp1.app_burnout.dtos.RespuestaDTO;
import tp1.app_burnout.serviceinterfaces.IRespuestaService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/respuesta")
public class RespuestaController {
    @Autowired
    private IRespuestaService rptaS;

    @GetMapping
    public List<RespuestaDTO> listar() {
        return rptaS.list().stream().map( x->{
            ModelMapper m=new ModelMapper();
            return m.map(x,RespuestaDTO.class);
        }).collect(Collectors.toList());
    }
    @PostMapping
    public void registrar(@RequestBody RespuestaDTO rptadto) {
        ModelMapper m=new ModelMapper();
        Respuesta rpta =m.map(rptadto,Respuesta.class);
        rptaS.insert(rpta);
    }
    @PutMapping
    public void modificar(@RequestBody RespuestaDTO rptadto) {
        ModelMapper m=new ModelMapper();
        Respuesta rpta =m.map(rptadto,Respuesta.class);
        rptaS.update(rpta);
    }
    @DeleteMapping("/{idRespuesta}")
    public void eliminar(@PathVariable("idRespuesta") Integer idRespuesta) {
        rptaS.delete(idRespuesta);
    }
}
