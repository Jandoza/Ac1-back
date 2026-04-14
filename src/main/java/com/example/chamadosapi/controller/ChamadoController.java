package com.example.chamadosapi.controller;

import com.example.chamadosapi.model.Chamado;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/chamados")
public class ChamadoController {

    List<Chamado> lista = new ArrayList<>();
    int contador = 1;

   
    @PostMapping("/cadastrar")
public Chamado cadastrar(@RequestBody Chamado chamado) {
    chamado.setId(contador++);
    chamado.setStatus("ABERTO");
    lista.add(chamado);
    return chamado;
}
  
    @GetMapping("/listar")
    public List<Chamado> listar() {
        return lista;
    }

   
    @GetMapping("/buscar/{id}")
    public Chamado buscar(@PathVariable int id) {
        for (Chamado c : lista) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    
    @PutMapping("/atualizar/{id}")
    public String atualizar(@PathVariable int id, @RequestBody Chamado chamado) {
        for (Chamado c : lista) {
            if (c.getId() == id) {
                c.setSolicitante(chamado.getSolicitante());
                c.setEquipamento(chamado.getEquipamento());
                c.setDescricao(chamado.getDescricao());
                c.setDataAbertura(chamado.getDataAbertura());
                c.setPrioridade(chamado.getPrioridade());

                if (chamado.getStatus() != null && !chamado.getStatus().isEmpty()) {
                    c.setStatus(chamado.getStatus());
                }

                return "Atualizado com sucesso";
            }
        }
        return "Chamado não encontrado";
    }

  
    @DeleteMapping("/remover/{id}")
    public String remover(@PathVariable int id) {
        for (Chamado c : lista) {
            if (c.getId() == id) {
                lista.remove(c);
                return "Removido com sucesso";
            }
        }
        return "Chamado não encontrado";
    }

  
    @PatchMapping("/cancelar/{id}")
    public String cancelar(@PathVariable int id) {
        for (Chamado c : lista) {
            if (c.getId() == id) {
                c.setStatus("FECHADO");
                return "Chamado fechado";
            }
        }
        return "Chamado não encontrado";
    }

 
    @GetMapping("/abertos")
public List<Chamado> abertos() {
    List<Chamado> resultado = new ArrayList<>();

    for (Chamado c : lista) {
        if ("ABERTO".equals(c.getStatus())) {
            resultado.add(c);
        }
    }

    return resultado;
}
   
    @GetMapping("/solicitante/{solicitante}")
    public List<Chamado> porSolicitante(@PathVariable String solicitante) {
        List<Chamado> resultado = new ArrayList<>();

        for (Chamado c : lista) {
            if (c.getSolicitante() != null && c.getSolicitante().equalsIgnoreCase(solicitante)) {
                resultado.add(c);
            }
        }

        return resultado;
        }
    @GetMapping("/equipamento/{equipamento}")
public List<Chamado> porEquipamento(@PathVariable String equipamento) {

    List<Chamado> resultado = new ArrayList<>();

    for (Chamado c : lista) {
        if (c.getEquipamento() != null && c.getEquipamento().equalsIgnoreCase(equipamento)) {
            resultado.add(c);
        }
    }

    return resultado;
}
     }