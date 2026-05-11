package com.example.sit305_7_1p;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.sit305_7_1p.data.DatabaseHelper;
import com.example.sit305_7_1p.model.Post;

import org.w3c.dom.Text;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link OpenPostFrag#newInstance} factory method to
 * create an instance of this fragment.
 */
public class OpenPostFrag extends Fragment {

    private Post openedPost;
    DatabaseHelper db;

    public OpenPostFrag() {
        // Required empty public constructor
    }

    public static OpenPostFrag newInstance() {
        OpenPostFrag fragment = new OpenPostFrag();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            openedPost = (Post) getArguments().getSerializable("post");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_open_post, container, false);

        Context context = requireContext();
        db = new DatabaseHelper(context);
        String id = String.valueOf(openedPost.getId());
        Log.i("postsID", id);
        TextView typeAndName = (TextView) view.findViewById(R.id.typeAndName);
        TextView timeDisplay = (TextView) view.findViewById(R.id.timeDisplay);
        TextView locationDisplay = (TextView) view.findViewById(R.id.locationDisplay);
        TextView descriptionDisplay = (TextView) view.findViewById(R.id.descriptionDisplay);
        TextView phoneDisplay = (TextView) view.findViewById(R.id.phoneDisplay);
        Button removeBtn = (Button) view.findViewById(R.id.removeBtn);
        ImageView itemImg = (ImageView) view.findViewById(R.id.itemImg);

        if (openedPost.getImageURL() != "") {
            itemImg.setImageURI(Uri.parse(openedPost.getImageURL()));
        }
        typeAndName.setText(getString(R.string.typeAndName, openedPost.getType(), openedPost.getName()));
        locationDisplay.setText(getString(R.string.locationDisplay, openedPost.getLocation()));
        phoneDisplay.setText(getString(R.string.phoneDisplay, openedPost.getPhone()));
        descriptionDisplay.setText(openedPost.getDescription());


        LocalDateTime postDate = LocalDateTime.parse(openedPost.getTimeStamp());
        LocalDateTime currentTime = LocalDateTime.now();

        int hoursBetween = (int) Duration.between(postDate, currentTime).toHours();
        String displayText;
        Log.i("posts", String.valueOf(hoursBetween));
        if (hoursBetween < 1) {
            timeDisplay.setText("Posted just now.");
        }
        else {
            int daysBetween = hoursBetween / 24;
            if (hoursBetween < 24) {
                displayText = "Posted " + hoursBetween + " hours ago.";
                timeDisplay.setText(displayText);
            }
            else if (daysBetween < 7) {
                displayText = "Posted " + daysBetween + " days ago.";
                timeDisplay.setText(displayText);
            }
            else {
                int weeksBetween = daysBetween / 7;
                if (weeksBetween < 52) {
                    displayText = "Posted " + weeksBetween + " weeks ago.";
                    timeDisplay.setText(displayText);
                }
                else {
                    displayText = "Posted " + (weeksBetween / 52) + " years ago.";
                }
            }

        }

        removeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                db.deletePost(openedPost);
                getActivity().onBackPressed();
            }
        });

        return view;
    }
}