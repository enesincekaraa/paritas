package dev.enes.paritas.purchasingpower.worldbank;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

class WorldBankClientTest {

    private static final String EXPECTED_URL = "https://api.worldbank.org/v2/country/all/indicator/"
            + "PA.NUS.PRVT.PP?format=json&date=2020:2025&per_page=2000";

    private final RestClient.Builder builder = RestClient.builder();
    private final MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
    private final WorldBankClient client = new WorldBankClient(builder);

    @Test
    void fetchesObservations() {
        respondWith("""
                [
                  {"page": 1, "pages": 1, "per_page": 2000, "total": 2},
                  [
                    {"countryiso3code": "TUR", "date": "2025", "value": 17.744381, "unit": ""},
                    {"countryiso3code": "ARB", "date": "2025", "value": null, "unit": ""}
                  ]
                ]
                """);

        List<WorldBankObservation> observations = client.fetchPppObservations(2020, 2025);

        assertThat(observations).containsExactly(
                new WorldBankObservation("TUR", "2025", new BigDecimal("17.744381")),
                new WorldBankObservation("ARB", "2025", null)
        );
    }

    @Test
    void rejectsResponseWithoutObservations() {
        respondWith("""
                [{"message": [{"id": "120", "value": "Invalid value"}]}]
                """);

        assertThatThrownBy(() -> client.fetchPppObservations(2020, 2025))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("World Bank response contains no observations");
    }

    @Test
    void rejectsResponseWithMultiplePages() {
        respondWith("""
                [
                  {"page": 1, "pages": 2, "per_page": 2000, "total": 2500},
                  [{"countryiso3code": "TUR", "date": "2025", "value": 17.744381}]
                ]
                """);

        assertThatThrownBy(() -> client.fetchPppObservations(2020, 2025))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("World Bank response does not fit into a single page");
    }

    private void respondWith(String json) {
        server.expect(requestTo(EXPECTED_URL))
                .andRespond(withSuccess(json, MediaType.APPLICATION_JSON));
    }
}