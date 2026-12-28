package com.juniorenriquegonalez.springboot.web.app.utils;

import java.util.List;

import com.juniorenriquegonalez.springboot.web.app.models.entitys.Entrada;

public class Metodos {
	
	
	public static List<Entrada> caculo_entradas(List<Entrada> entradas) {
	
		   for (Entrada entrada : entradas) {
	            entrada.setCalculate_response(Metodos.findMaxK(
	            		entrada.getX(),
	            		entrada.getY(),
	            		entrada.getN()));
	        }
		
		return entradas;
	}
	
    /** Mayor entero k tal que 0 <= k <= n y k mod x == y, con 0 <= y < x e y <= n. */
    public static int findMaxK(int x, int y, int n) {
        return n - (n - y) % x;
    }
}
