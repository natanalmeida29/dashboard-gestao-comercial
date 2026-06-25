package com.projetoi12.analytics.controller;

import com.projetoi12.analytics.model.VendaDTO;
import com.projetoi12.analytics.service.DashboardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;


    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }


    @GetMapping("/vendas")
    public List<VendaDTO> obterTodosOsDados() {
        return dashboardService.obterTodasVendas();
    }


    @GetMapping("/vendas/filial/{nome}")
    public List<VendaDTO> filtrarporFilial(@PathVariable String nome) {
        return dashboardService.obterVendasPorFilial(nome);
    }


    @GetMapping("/total")
    public double mostrarTotalDeVendas() {
        return dashboardService.obterTodasVendas()
                .stream()
                .mapToDouble(VendaDTO::getValorVenda)
                .sum();
    }
}