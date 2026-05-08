package com.TransCarga.Projeto.Service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.TransCarga.Projeto.Model.Fretes;
import com.TransCarga.Projeto.Repository.FretesRepository;



@Service
public class FreteService {
    
    private final FretesRepository fretesRepository;

    public FreteService(FretesRepository fretesRepository){
        this.fretesRepository = fretesRepository;
    }

    
    public List<Fretes> listarFrestes(){
        return fretesRepository.findAll();
    }

    public Fretes SalvarFrete(Fretes fretes){
        return fretesRepository.save(fretes);
    }
    
    public void deletarFrete(Long id){
        fretesRepository.deleteById(id);
    }

    public void editarFrete(Fretes fretes,Double peso, String destino, String transportadora){
        
        fretes.setPeso(peso);
        fretes.setDestino(destino);
        fretes.setTransportadora(transportadora);
        fretesRepository.save(fretes);
        
    }


    

}
