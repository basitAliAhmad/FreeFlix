//package com.asdevelopers.freeflix;
//
//import android.content.Context;
//
//import com.android.volley.Request;
//import com.android.volley.RequestQueue;
//import com.android.volley.Response;
//import com.android.volley.VolleyError;
//import com.android.volley.toolbox.JsonObjectRequest;
//import com.android.volley.toolbox.Volley;
//import com.asdevelopers.freeflix.models.TVShow;
//
//import org.json.JSONException;
//import org.json.JSONObject;
//
//import java.util.HashMap;
//import java.util.concurrent.atomic.AtomicReference;
//
//
//public interface VolleyCallBack<T> {
//    void onSuccess(T output);
//    void onError(String message);
//}
//
//public class WebConnection {
//
//    private Context context;
//
//    public WebConnection(Context context) {
//        this.context = context;
//    }
//
//    public <T> void getID(String title, VolleyCallBack<T> volleyCallBack) {
//        AtomicReference<String> buffer = new AtomicReference<>("");
//        String url = "https://imdb-api.com/en/API/SearchTitle/k_cxs7vzcy/" + title.replaceAll(" ", "%");
//        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null, (Response.Listener<JSONObject>) response -> {
//            try {
//                String id = response.getJSONArray("results").getJSONObject(0).getString("id");
//
//                volleyCallBack.onSuccess(id);
//
//            } catch (JSONException ignored) {
//
//            }
//        }, error -> volleyCallBack.onError("Something went wrong!"));
//
//        SingletonClassForQueue.getInstance(context).addToRequestQueue(jsonObjectRequest);
//
//    }
//
//    public void getShowDetails(String id) {
//        String url = "https://imdb-api.com/en/API/SeasonEpisodes/k_cxs7vzcy/" + id;
//
//        TVShow tvShow = new TVShow();
//
//        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null, response -> {
//            try {
//                tvShow.setId(id);
//                tvShow.setName(response.getString("title"));
//                tvShow.setYear(response.getString("year"));
//                tvShow.setThumbnailLink(response.getString("image"));
//                tvShow.setCast(response.getString("starList"));
//                tvShow.setPlot(response.getString("plot"));
//                tvShow.setSeasons(response.getJSONArray("seasons").length());
//
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//
//
//        }, error -> {
//
//        });
//
//        requestQueue.add(jsonObjectRequest);
//    }
//
//
//
//}
