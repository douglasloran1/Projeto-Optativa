package com.TransCarga.Projeto.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.TransCarga.Projeto.Model.Fretes;
import com.TransCarga.Projeto.Repository.FretesRepository;

import jakarta.servlet.http.HttpSession;






@Controller
public class FreteController {
    
    private final FretesRepository fretesRepository;

    public FreteController(FretesRepository fretesRepository){
        this.fretesRepository = fretesRepository;
    }

    @GetMapping("fretes")
    public String listar(Model model) {
        model.addAttribute("fretes", fretesRepository.findAll());
        return "listar";
    }

    @GetMapping("fretes/novo") //aqui quando o usuario entrar nesse get ira abrir a parte de inserir os dados ou seja cadastrar os fretes 
    public String novo() {
        return "cadastrar";
    }

    @PostMapping("/fretes/salvar")
    public String salvar(Fretes frete) {
        fretesRepository.save(frete);
        return "redirect:/fretes";
    }

    @GetMapping("/fretes/editar/{id}") //O model é uma interfaçe do spring que serve como um map chave, valor
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("frete", fretesRepository.findById(id).get());
        return "editar";
    }


    @GetMapping("/fretes/excluir/{id}")
    public String getMethodName(@PathVariable Long id) {
        fretesRepository.deleteById(id);
        return "redirect:/fretes";
    }


    @PostMapping("/fretes/atualizar")
    public String atualiza(Fretes fretes ) {
        fretesRepository.save(fretes);

        return "redirect:/fretes";
    }
    

    @GetMapping("/login")   
    public String login() {
        return "login";
    }
    
    @PostMapping("login")
    public String loginPost(@RequestParam String usuario, @RequestParam String senha, HttpSession session , Model model) {
       if (usuario.equals("admin") && senha.equals("1234")) {
        session.setAttribute("UsuarioLogado", usuario);
        return "redirect:/fretes";
       }
       model.addAttribute("erro", "usuario não logado");
       return "login";
    }


    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
    
    
    

    


    
    
    


} 
