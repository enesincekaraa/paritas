package dev.enes.paritas.purchasingpower.worldbank;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.List;

@JsonFormat(shape = JsonFormat.Shape.ARRAY)
@JsonPropertyOrder({"metadata", "observations"})
public record WorldBankResponse(Metadata metadata, List<WorldBankObservation> observations) {

    public record Metadata(Integer pages) {
    }
}