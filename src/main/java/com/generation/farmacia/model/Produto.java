package com.generation.farmacia.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "tb_produtos")
public class Produto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "O nome do produto é obrigatório!")
	@Size(min = 3, max= 100, message = "O nome deve ter entre 3 e 100 caracteres.")
	private String nome;
	
	 @NotBlank(message = "A descrição é obrigatória!")
	 @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
	 private String descricao;

	 @NotNull(message = "O preço é obrigatório!")
	 @DecimalMin(value = "0.0", inclusive = false, message = "O preço deve ser maior que zero.")
	 private Double preco;

	 @NotNull(message = "O estoque é obrigatório!")
	 private Integer estoque;

	 @ManyToOne
	 @JoinColumn(name = "categoria_id")
	 @JsonIgnoreProperties("produtos")
	 private Categoria categoria;

	 public Long getId() {
		 return id;
	 }

	 public void setId(Long id) {
		 this.id = id;
	 }

	 public String getNome() {
		 return nome;
	 }

	 public void setNome(String nome) {
		 this.nome = nome;
	 }

	 public String getDescricao() {
		 return descricao;
	 }

	 public void setDescricao(String descricao) {
		 this.descricao = descricao;
	 }

	 public Double getPreco() {
		 return preco;
	 }

	 public void setPreco(Double preco) {
		 this.preco = preco;
	 }

	 public Integer getEstoque() {
		 return estoque;
	 }

	 public void setEstoque(Integer estoque) {
		 this.estoque = estoque;
	 }

	 public Categoria getCategoria() {
		 return categoria;
	 }

	 public void setCategoria(Categoria categoria) {
		 this.categoria = categoria;
	 }
	 
	 

}
