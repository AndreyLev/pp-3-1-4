package academy.kata.abalashov.pp_3_1_1.dao;

import academy.kata.abalashov.pp_3_1_1.model.User;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.json.JsonMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Repository
public class GenerateUserDaoImpl implements GenerateUserDao {
    
    private final String ENDPOINT = "https://randomuser.me/api/?results=";
    private final PasswordEncoder passwordEncoder;
    
    public GenerateUserDaoImpl(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }
    
    @Override
    public List<User> generateUsers(int count) {
        
        if (count < 1) {
            return Collections.EMPTY_LIST;
        }
        
       try {
           HttpClient client = HttpClient.newHttpClient();
           HttpRequest httpRequest = HttpRequest.newBuilder()
               .uri(URI.create(new StringBuilder(ENDPOINT).append(count).toString()))
               .build();
           HttpResponse response = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
           
           JsonNode root = new JsonMapper().readTree(response.body().toString());
           JsonNode resultsArray = root.get("results");
           List<User> users = new ArrayList<>();
           for (JsonNode jsonNode : resultsArray) {
               users.add(
                   new User(
                       jsonNode.get("email").asText(),
                       passwordEncoder.encode(jsonNode.get("login").get("password").asText()),
                       jsonNode.get("name").get("first").asText(),
                       jsonNode.get("name").get("last").asText(),
                       Byte.valueOf(jsonNode.get("dob").get("age").asText())
                   )
               );
           }
           
           return users;
       } catch (Exception e) {
           // пропускаем, в дальнейшем просто возвращаем пустой список
       }
        
        return Collections.EMPTY_LIST;
    }
}
