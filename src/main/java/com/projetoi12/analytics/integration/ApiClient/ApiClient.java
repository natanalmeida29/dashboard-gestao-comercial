package com.projetoi12.analytics.integration.ApiClient; // Corrigido para o nome da pasta (sem o nome da classe no final)

import com.projetoi12.analytics.model.VendaDTO;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class ApiClient {

    public List<VendaDTO> buscarDadosApi() {
        System.out.println("Buscando Dados da 'API'...");

        List<VendaDTO> lista = new ArrayList<>();

        // Usando o novo molde completo de 7 itens
        VendaDTO venda1 = new VendaDTO(1L, "Filial Norte", LocalDate.parse("2026-06-01"), 1500.00, 300.00, "Eletrônicos", "Smartphone Galaxy");
        VendaDTO venda2 = new VendaDTO(2L, "Filial Norte", LocalDate.parse("2026-06-05"), 2000.00, 400.00, "Móveis", "Mesa de Escritório");
        VendaDTO venda3 = new VendaDTO(3L, "Filial Sul", LocalDate.parse("2026-06-08"), 850.00, 170.00, "Acessórios", "Mouse Sem Fio");
        VendaDTO venda4 = new VendaDTO(4L, "Filial Leste", LocalDate.parse("2026-06-09"), 3200.00, 640.00, "Eletrônicos", "Notebook Dell");

        lista.add(venda1);
        lista.add(venda2);
        lista.add(venda3);
        lista.add(venda4);

        return lista;
    }
}