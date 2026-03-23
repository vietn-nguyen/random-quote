package com.example.myapplication;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class API extends   Thread{
    String quote;
    String author;
    MainActivity activity;

    public API(MainActivity activity) {
        this.quote = quote;
        this.author = author;
        this.activity = activity;
    }

    @Override
    public void run() {
        try {
            String apiUrl = "https://dummyjson.com/quotes/random";

            URL url = new URL(apiUrl);

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();

            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null){
                response.append(line);
            }
            reader.close();

            JSONObject jsonObject = new JSONObject(response.toString());
            String quote = jsonObject.getString("quote");
            String author = jsonObject.getString("author");



            activity.runOnUiThread(() -> {
                activity.textView1.setText(quote);
                activity.textView2.setText("- " + author);
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
