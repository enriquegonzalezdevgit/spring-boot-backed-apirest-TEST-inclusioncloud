package com.juniorenriquegonalez.springboot.web.app.models.entitys;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.persistence.Transient;
import com.juniorenriquegonalez.springboot.web.app.utils.Metodos;


@Entity
@Table(name="entradas")
public class Entrada implements Serializable{	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;


	@NotNull
	@Min(2)
	@Max(1_000_000_000)
	@Column(nullable=false)
	private Integer x;
	

	@NotNull
	@Min(0)
	@Column(nullable=false)
	private Integer y;
	
	
	@NotNull
	@Max(1_000_000_000)
	@Column(nullable=false)
	private Integer n;

	@JsonIgnore
	@AssertTrue(message = "debe cumplirse 0 <= y < x e y <= n")
	public boolean isRangoValido() {
		return x == null || y == null || n == null || (y < x && y <= n);
	}
	
	@Transient 
	private int calculate_response;
	
	 
	public int getCalculate_response() {
		return calculate_response;
	}

	public void setCalculate_response(int calculate_response) {
		this.calculate_response = calculate_response;
	}

	public Entrada () {}

	public Entrada( int x,
		int y,
		int n) {
		
		this.x = x;
		this.y = y;
		this.n = n;
	}


	public Integer getX() {
		return x;
	}

	public void setX(Integer x) {
		this.x = x;
	}

	public Integer getY() {
		return y;
	}

	public void setY(Integer y) {
		this.y = y;
	}

	public Integer getN() {
		return n;
	}

	public void setN(Integer n) {
		this.n = n;
	}
	
	
	
	
}

