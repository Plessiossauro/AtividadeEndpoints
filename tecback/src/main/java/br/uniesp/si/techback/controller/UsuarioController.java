package br.uniesp.si.techback.controller;

import br.uniesp.si.techback.model.Usuario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.ArrayList;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/usuarios")

public class UsuarioController {
    private List<Usuario> listaU = new ArrayList<>();
    private long contadorU = 1;
    @PostMapping
    public Usuario incluir(Usuario usuario){
        usuario.setId(contadorU);
        ++contadorU;
        listaU.add(usuario);
        return usuario;
    }
    @GetMapping
    public List<Usuario> listar(){
        return listaU;
    }

}
