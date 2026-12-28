package com.juniorenriquegonalez.springboot.web.app.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.juniorenriquegonalez.springboot.web.app.models.entitys.Entrada;
import com.juniorenriquegonalez.springboot.web.app.models.services.IEntradaService;
import com.juniorenriquegonalez.springboot.web.app.utils.Metodos;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class PrincipalRestController {

	private final IEntradaService entradaService;

	public PrincipalRestController(IEntradaService entradaService) {
		this.entradaService = entradaService;
	}

	@GetMapping("/valores")
	public List<Entrada> index() {
		return Metodos.caculo_entradas(entradaService.findAll());
	}

	@PostMapping("/valores")
	@ResponseStatus(HttpStatus.CREATED)
	public Entrada create(@Valid @RequestBody Entrada entrada) {
		return Metodos.caculo_entradas(List.of(entradaService.save(entrada))).get(0);
	}
}
