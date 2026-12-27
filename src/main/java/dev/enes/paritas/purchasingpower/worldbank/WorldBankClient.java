package dev.enes.paritas.purchasingpower.worldbank;


import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

@Component
public class WorldBankClient {

    private static final String BASE_URL = "https://api.worldbank.org/v2";
    private static final String PPP_PATH =
            "/country/all/indicator/PA.NUS.PRVT.PP?format=json&date={from}:{to}&per_page=2000";

    private final RestClient restClient;

    public WorldBankClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl(BASE_URL)
                .build();
    }

    public List<WorldBankObservation> fetchPppObservations(int fromYear, int toYear){
        WorldBankResponse response = restClient.get()
                .uri(PPP_PATH,fromYear,toYear)
                .retrieve()
                .body(WorldBankResponse.class);

        if (response == null || response.observations() == null){
            throw new IllegalStateException("World Bank response contains no observations");
        }

        if (response.metadata().pages() != 1){
            throw new IllegalStateException("World Bank response does not fit into a single page");

        }

        return response.observations();
    }
}
