//package com.asdevelopers.freeflix;
//
//import android.content.Context;
//
//import com.android.volley.Request;
//import com.android.volley.RequestQueue;
//import com.android.volley.toolbox.Volley;
//
//public class SingletonClassForQueue {
//    private static SingletonClassForQueue instance;
//    private RequestQueue requestQueue;
//    private static Context context;
//
//
//    public SingletonClassForQueue(Context ctx) {
//        context = ctx;
//        requestQueue = getRequestQueue();
//    }
//
//    public static synchronized SingletonClassForQueue getInstance(Context context) {
//        if (instance == null)
//            instance = new SingletonClassForQueue(context);
//
//        return instance;
//    }
//
//    public RequestQueue getRequestQueue() {
//        if (requestQueue == null)
//            requestQueue = Volley.newRequestQueue(context.getApplicationContext());
//
//        return requestQueue;
//    }
//
//    public <T> void addToRequestQueue(Request<T> req) {
//        getRequestQueue().add(req);
//    }
//}
