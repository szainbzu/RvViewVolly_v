package com.example.rvviewvolley;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

/**
 * MainActivity:
 * - initializes RecyclerView
 * - makes a Volley request to fetch JSON
 * - parses JSON into Post objects and feeds the adapter
 */
public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerPosts;
    private PostsAdapter adapter;
    private ProgressBar progressBar;
    private RequestQueue requestQueue;

    // Endpoint to fetch posts (sample public API)
    private static final String POSTS_URL = "https://jsonplaceholder.typicode.com/posts";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set the content view
        setContentView(R.layout.activity_main);

        // Initialize UI references
        recyclerPosts = findViewById(R.id.recyclerPosts);
        progressBar = findViewById(R.id.progressBar);

        // Setup RecyclerView with a LinearLayoutManager and empty adapter
        recyclerPosts.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PostsAdapter(new ArrayList<Post>());
        recyclerPosts.setAdapter(adapter);

        // Initialize Volley request queue
        requestQueue = Volley.newRequestQueue(this);

        // Start loading data
        loadPosts();
    }

    /**
     * loadPosts:
     * - Shows progress bar
     * - Makes a GET request (JsonArrayRequest) to the POSTS_URL
     * - Parses the JSONArray response into a list of Post objects
     * - Updates adapter on success, shows Toast on error
     */
    private void loadPosts() {
        // Show progress indicator
        progressBar.setVisibility(View.VISIBLE);

        // Create a JsonArrayRequest — the endpoint returns a JSON array
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                POSTS_URL,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        // Parse JSON array and update adapter
                        ArrayList<Post> list = parsePostsWithGson(response);
                        adapter.setPosts(list);

                        // Hide progress indicator
                        progressBar.setVisibility(View.GONE);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // On error, hide progress and show a message
                        progressBar.setVisibility(View.GONE);
                        Toast.makeText(MainActivity.this,
                                "Failed to load posts: " + error.getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                }
        );

        // Optionally set a tag and retry policy here
        jsonArrayRequest.setTag("GET_POSTS");

        // Add request to the queue to execute it
        requestQueue.add(jsonArrayRequest);
    }

    private ArrayList<Post> parsePostsWithGson(JSONArray jsonArray) {
        ArrayList<Post> list = new ArrayList<>();
        Gson gson = new Gson();

        for (int i = 0; i < jsonArray.length(); i++) {
            try {
                String jsonObjectString = jsonArray.getJSONObject(i).toString();
                Post post = gson.fromJson(jsonObjectString, Post.class);
                list.add(post);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return list;
    }

    /**
     * onStop:
     * - Cancel any pending Volley requests (prevent leaks)
     */
    @Override
    protected void onStop() {
        super.onStop();
        if (requestQueue != null) {
            // Cancel requests with the tag we used
            requestQueue.cancelAll("GET_POSTS");
        }
    }
}