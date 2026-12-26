package dev.enes.paritas.purchasingpower.web;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class PurchasingPowerApiTest {

    private static final String URL = "/api/v1/purchasing-power";

    @Autowired
    private MockMvc mockMvc;

    @Test
    void returnsEquivalentAmount() throws Exception {
        mockMvc.perform(get(URL)
                        .param("amount", "60000")
                        .param("from", "TUR")
                        .param("to", "DEU")
                        .param("year", "2025"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.equivalentAmount").value(2430.80));
    }

    @Test
    void returnsNotFoundWhenPppDataIsMissing() throws Exception {
        mockMvc.perform(get(URL)
                        .param("amount", "60000")
                        .param("from", "TUR")
                        .param("to", "USA")
                        .param("year", "2025"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("No PPP factor found for USA in 2025"));
    }

    @Test
    void returnsBadRequestWhenAmountIsNegative() throws Exception {
        mockMvc.perform(get(URL)
                        .param("amount", "-5")
                        .param("from", "TUR")
                        .param("to", "DEU")
                        .param("year", "2025"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("amount must be positive"));
    }

    @Test
    void reportsAllInvalidParameters() throws Exception {
        mockMvc.perform(get(URL)
                        .param("amount", "-5")
                        .param("from", "tur")
                        .param("to", "DEU")
                        .param("year", "2025"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value(containsString("amount must be positive")))
                .andExpect(jsonPath("$.detail").value(
                        containsString("from must be a three-letter uppercase code")));
    }

    @Test
    void usesPppDataOfRequestedYear() throws Exception {
        mockMvc.perform(get(URL)
                        .param("amount", "10000")
                        .param("from", "TUR")
                        .param("to", "DEU")
                        .param("year", "2020"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.equivalentAmount").value(2958.87));
    }
}