package com.magicapp.backend.pojos.SearchResponsePojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SearchBase {

    @JsonProperty("object")
    @Getter @Setter public String object;
    @JsonProperty("total_cards")
    @Getter @Setter public Integer totalCards;
    @JsonProperty("has_more")
    @Getter @Setter public Boolean hasMore;
    @JsonProperty("data")
    @Getter @Setter public List<Data> data;
}


