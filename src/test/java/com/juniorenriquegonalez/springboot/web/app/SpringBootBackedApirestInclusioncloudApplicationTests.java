package com.juniorenriquegonalez.springboot.web.app;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.juniorenriquegonalez.springboot.web.app.utils.Metodos;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SpringBootBackedApirestInclusioncloudApplicationTests {

	@Autowired
	private MockMvc mvc;

	@ParameterizedTest
	@CsvSource({"7,5,12345,12339", "5,0,4,0", "10,5,15,15", "17,8,54321,54306", "499999993,9,1000000000,999999995",
			"10,5,187,185", "2,0,999999999,999999998"})
	void calculaElMayorK(int x, int y, int n, int esperado) {
		assertEquals(esperado, Metodos.findMaxK(x, y, n));
	}

	@Test
	void guardaYValida() throws Exception {
		mvc.perform(post("/api/valores").contentType(MediaType.APPLICATION_JSON).content("{\"x\":7,\"y\":5,\"n\":12345}"))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.calculate_response").value(12339));
		mvc.perform(get("/api/valores")).andExpect(jsonPath("$.length()").value(1));
		for (String body : new String[] {"{\"x\":7,\"y\":7,\"n\":10}", "{\"x\":\"a\",\"y\":1,\"n\":10}", "{\"y\":1,\"n\":10}"}) {
			mvc.perform(post("/api/valores").contentType(MediaType.APPLICATION_JSON).content(body))
					.andExpect(status().isBadRequest());
		}
	}
}
