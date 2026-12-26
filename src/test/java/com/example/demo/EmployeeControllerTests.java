package com.example.demo;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class EmployeeControllerTests {

	private final MockMvc mvc = MockMvcBuilders.standaloneSetup(new EmployeeController()).build();

	@Test
	void createReadUpdateDelete() throws Exception {
		mvc.perform(post("/api/employees").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"Asha\"}"))
				.andExpect(status().isCreated()).andExpect(jsonPath("$.empId").value(1));
		mvc.perform(put("/api/employees/1").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"Ravi\"}"))
				.andExpect(status().isOk());
		mvc.perform(get("/api/employees/1")).andExpect(jsonPath("$.name").value("Ravi"));
		mvc.perform(get("/api/employees")).andExpect(jsonPath("$.length()").value(1));
		mvc.perform(delete("/api/employees/1")).andExpect(status().isNoContent());
		mvc.perform(get("/api/employees/1")).andExpect(status().isNotFound());
	}

	@Test
	void rejectsInvalidAndUnknown() throws Exception {
		for (String body : new String[] { "{}", "{\"name\":\" \"}", "{\"name\":\"a\",\"age\":-1}",
				"{\"name\":\"a\",\"salary\":-1}", "bad" }) {
			mvc.perform(post("/api/employees").contentType(MediaType.APPLICATION_JSON).content(body))
					.andExpect(status().isBadRequest());
		}
		mvc.perform(put("/api/employees/9").contentType(MediaType.APPLICATION_JSON).content("{\"name\":\"a\"}"))
				.andExpect(status().isNotFound());
		mvc.perform(delete("/api/employees/9")).andExpect(status().isNotFound());
	}

}
