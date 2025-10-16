package com.magicapp.backend.pojos.SearchResponsePojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Data {
    @JsonProperty("name")
    @Getter @Setter public String name;
}
