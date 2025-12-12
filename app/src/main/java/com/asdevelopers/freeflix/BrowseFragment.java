package com.asdevelopers.freeflix;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import com.asdevelopers.freeflix.adapter.BrowseAdapter;
import com.asdevelopers.freeflix.models.TVShow;

import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BrowseFragment extends Fragment {

    private MainActivity mainActivity;
    private ArrayList<File> videoFiles;
    private ArrayList<String> fileNames;
    private HashMap<String, TVShow> tvShowHashMap;
    private RecyclerView browseRecyclerView;

    public BrowseFragment(MainActivity mainActivity) {
        this.mainActivity = mainActivity;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_browse, container, false);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        final String regex = "^(.+?)[-. ]{0,3}s?(\\d?\\d)[ex](\\d\\d)[-. ]{0,3}(.*?)[-. ]?(?:(?=pulcione|eng|ita|\\w+Mux|\\w+dl|\\d+p|XviD|NovaRip).+)?\\.([\\w]{2,3})$";
        final Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE | Pattern.MULTILINE);

        Matcher matcher;

        videoFiles = findVideos(new File("/sdcard/Movies/TVShows"));
        fileNames = new ArrayList<>();

        for (File file : videoFiles)
            fileNames.add(file.getName());



        BrowseAdapter ba = new BrowseAdapter(fileNames);
        browseRecyclerView = mainActivity.findViewById(R.id.browse_recycler_view);
        browseRecyclerView.setLayoutManager(new LinearLayoutManager(mainActivity));
        browseRecyclerView.setAdapter(ba);




        tvShowHashMap = new HashMap<>();

//        WebConnection webConnection = new WebConnection(getActivity());

        String fileName, showName, id = "";
        int seasonNumber, episodeNumber;
        TVShow tvShow;

        for (File file : videoFiles) {
            fileName = file.getName();
            matcher = pattern.matcher(fileName);
            matcher.find();
            showName = matcher.group(1);
            seasonNumber = Integer.parseInt(matcher.group(2));
            episodeNumber = Integer.parseInt(matcher.group(3));

            String finalShowName = showName;

            Thread thread = new Thread(() -> {
                JSONObject jsonObject = WebConnection2.getID(finalShowName);
            });

            thread.start();
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            Log.v("", "");
        }


    }

    @Override
    public void onStop() {
        super.onStop();
    }


    private ArrayList<File> findVideos(File file) {
        ArrayList<File> videos = new ArrayList<>();

        File[] allFiles = file.listFiles();

        for (File fileItem : allFiles) {
            if (fileItem.isDirectory() && !fileItem.isHidden())
                videos.addAll(findVideos(fileItem));
            else if (fileItem.getName().toLowerCase().endsWith(".mp4") || fileItem.getName().toLowerCase().endsWith(".m4v") || fileItem.getName().toLowerCase().endsWith(".mkv") || fileItem.getName().toLowerCase().endsWith(".avi"))
                videos.add(fileItem);
        }
        return videos;
    }
}