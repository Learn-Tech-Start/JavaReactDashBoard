package com.jrd.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Expense {

    @JsonProperty("name")
    private String name;

    @JsonProperty("avgPct")
    private Integer avgPct;

    @JsonProperty("total")
    private Long total;

    @JsonProperty("values")
    private List<Long> values;

}
