package org.example;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();
        Map<String, String> person = Map.of(
                "name", "Vitalii",
                "lastName", "Kyslytsya");
        System.out.println(gson.toJson(person));
        }
    }
