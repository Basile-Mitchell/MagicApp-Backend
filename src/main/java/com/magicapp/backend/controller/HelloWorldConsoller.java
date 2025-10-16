package com.magicapp.backend.controller;
import java.io.IOException;
import java.lang.String;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.magicapp.backend.pojos.SearchResponsePojo.Data;
import com.magicapp.backend.pojos.SearchResponsePojo.SearchBase;
import io.micrometer.core.instrument.search.Search;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Marking this class as a REST controller
@RestController
public class HelloWorldConsoller {

    // Mapping the root URL ("/") to this method
    @RequestMapping("/hello")
    public String helloWorld() {

        // Returning a simple "Hello World" response
        return "Hello World";
    }

    @RequestMapping("/search")
    public List<Data> search(@RequestParam(name = "q", required = false) String q) throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();
        String param = URLEncoder.encode(q, "UTF-8");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.scryfall.com/cards/search?q=" + param)) // Example API endpoint
                .GET() // Or .POST(HttpRequest.BodyPublishers.ofString("{\"key\": \"value\"}"))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        ObjectMapper objectMapper = new ObjectMapper();
        SearchBase SearchJson = new SearchBase();
        List<Data> names = new ArrayList<Data>();

        try
        {
            SearchJson = objectMapper.readValue(response.body(), SearchBase.class);
            System.out.println("SearchJson");
            System.out.println(SearchJson.data);
        } catch (Exception e){
            e.printStackTrace();
        }
        names = SearchJson.data;

        names.sort(Comparator.comparing(Data::getName));

        //If there is an excat match Set it to the first Element in the list
        if(getIndexByName(names, q) != -1) {
            System.out.println("Found exact match");
            Data exact = names.get(getIndexByName(names, q));
            names.remove(getIndexByName(names, q));
            names.add(0, exact);
        }

        System.out.println("Status Code: " + response.statusCode());
        return names;
    }

    public static int getIndexByName(List<Data> list, String targetName) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getName().equalsIgnoreCase(targetName)) {
                return i; // Return the index if a match is found
            }
        }
        return -1; // Return -1 if no matching object is found
    }

    public static String addQuotesIfMissing(String str) {
        if (str == null || str.isEmpty()) {
            return "\"\""; // Return an empty quoted string for null or empty input
        }

        boolean startsWithQuote = str.startsWith("\"");
        boolean endsWithQuote = str.endsWith("\"");

        if (startsWithQuote && endsWithQuote) {
            return str; // Already quoted, return as is
        } else if (startsWithQuote) {
            return str + "\""; // Starts with quote but doesn't end with one, add closing quote
        } else if (endsWithQuote) {
            return "\"" + str; // Ends with quote but doesn't start with one, add opening quote
        } else {
            return "\"" + str + "\""; // No quotes, add both
        }
    }
}