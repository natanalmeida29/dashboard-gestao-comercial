package com.projetoi12.analytics.service;

import com.projetoi12.analytics.model.VendaDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    public List<VendaDTO> obterTodasVendas() {
        List<VendaDTO> vendas = new ArrayList<>();


        vendas.add(new VendaDTO(1L, "Filial Norte", LocalDate.of(2026, 6, 1), 4500.0, 450.0, "Eletrônicos", "Smartphone Galaxy"));
        vendas.add(new VendaDTO(2L, "Filial Norte", LocalDate.of(2026, 6, 2), 3200.0, 320.0, "Eletrônicos", "Notebook Dell"));
        vendas.add(new VendaDTO(3L, "Filial Norte", LocalDate.of(2026, 6, 3), 1500.0, 150.0, "Móveis", "Cadeira Gamer"));
        vendas.add(new VendaDTO(4L, "Filial Norte", LocalDate.of(2026, 6, 4), 800.0, 80.0, "Acessórios", "Teclado Mecânico"));

        vendas.add(new VendaDTO(5L, "Filial Sul", LocalDate.of(2026, 6, 1), 5000.0, 500.0, "Eletrônicos", "Notebook Dell"));
        vendas.add(new VendaDTO(6L, "Filial Sul", LocalDate.of(2026, 6, 2), 1200.0, 120.0, "Móveis", "Mesa de Escritório"));
        vendas.add(new VendaDTO(7L, "Filial Sul", LocalDate.of(2026, 6, 3), 4500.0, 450.0, "Eletrônicos", "Smartphone Galaxy"));
        vendas.add(new VendaDTO(8L, "Filial Sul", LocalDate.of(2026, 6, 4), 2000.0, 200.0, "Eletrônicos", "Monitor Ultrawide"));
        vendas.add(new VendaDTO(9L, "Filial Sul", LocalDate.of(2026, 6, 5), 300.0, 30.0, "Acessórios", "Mouse Sem Fio"));

        vendas.add(new VendaDTO(10L, "Filial Leste", LocalDate.of(2026, 6, 1), 2500.0, 250.0, "Eletrônicos", "Monitor Ultrawide"));
        vendas.add(new VendaDTO(11L, "Filial Leste", LocalDate.of(2026, 6, 2), 600.0, 60.0, "Acessórios", "Teclado Mecânico"));
        vendas.add(new VendaDTO(12L, "Filial Leste", LocalDate.of(2026, 6, 3), 1500.0, 150.0, "Móveis", "Cadeira Gamer"));
        vendas.add(new VendaDTO(13L, "Filial Leste", LocalDate.of(2026, 6, 4), 4500.0, 450.0, "Eletrônicos", "Smartphone Galaxy"));
        vendas.add(new VendaDTO(14L, "Filial Leste", LocalDate.of(2026, 6, 5), 3200.0, 320.0, "Eletrônicos", "Notebook Dell"));
        vendas.add(new VendaDTO(15L, "Filial Leste", LocalDate.of(2026, 6, 6), 900.0, 90.0, "Móveis", "Mesa de Escritório"));

        return vendas;
    }

    public List<VendaDTO> obterVendasPorFilial(String filial) {
        return obterTodasVendas().stream()
                .filter(venda -> venda.getFilial().equalsIgnoreCase(filial))
                .collect(Collectors.toList());
    }
}