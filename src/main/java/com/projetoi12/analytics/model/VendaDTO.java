package com.projetoi12.analytics.model;

import java.time.LocalDate;

public class VendaDTO {
    private Long id;
    private String filial;
    private LocalDate data;
    private Double valorVenda;
    private Double valorComissao;

    private String categoria;
    private String produto;
    public VendaDTO(Long id, String filial, LocalDate data, Double
            valorVenda, Double valorComissao, String categoria, String produto){
        this.id = id;
        this.filial = filial;
        this.valorVenda = valorVenda;
        this.valorComissao = valorComissao;
        this.data = data;
        this.categoria = categoria;
        this.produto = produto;
    }

   public Long getId() {return id; }
   public String getFilial() { return filial; }
   public LocalDate getData() { return data; }
   public Double getValorVenda() { return valorVenda; }
   public Double getValorComissao() { return valorComissao;}

   public  String getCategoria() {return categoria; }
   public String getProduto() { return produto; }
}
