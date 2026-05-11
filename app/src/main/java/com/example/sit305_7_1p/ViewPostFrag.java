package com.example.sit305_7_1p;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import com.example.sit305_7_1p.data.DatabaseHelper;
import com.example.sit305_7_1p.model.Post;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ViewPostFrag#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ViewPostFrag extends Fragment implements OnItemClickListener {
    DatabaseHelper db;
    boolean filterToggle;
    List<String> filters = new ArrayList<>();
    List<Post> postList = new ArrayList<>();
    PostRecyclerAdapter postRecyclerAdapter;
    RecyclerView recyclerView;
    TextView nullLabel;


    public ViewPostFrag() {
        // Required empty public constructor
    }

    public static ViewPostFrag newInstance() {
        ViewPostFrag fragment = new ViewPostFrag();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
        }
    }

    private void fetchAndDisplayPosts() {
        postList = db.filteredFetch(filters);
        if (postList != null) {
            recyclerView.setVisibility(VISIBLE);
            nullLabel.setVisibility(INVISIBLE);
            postRecyclerAdapter.setPosts(postList);
        }
        else {
            nullLabel.setVisibility(VISIBLE);
            recyclerView.setVisibility(INVISIBLE);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_view_post, container, false);

        filterToggle = false;
        Context context = requireContext();
        db = new DatabaseHelper(context);

        nullLabel = (TextView) view.findViewById(R.id.nullLabel);
        CheckBox checkbox = (CheckBox) view.findViewById(R.id.checkBox);
        CheckBox checkbox2 = (CheckBox) view.findViewById(R.id.checkBox2);
        CheckBox checkbox3 = (CheckBox) view.findViewById(R.id.checkBox3);
        CheckBox checkbox4 = (CheckBox) view.findViewById(R.id.checkBox4);
        CheckBox checkbox5 = (CheckBox) view.findViewById(R.id.checkBox5);
        CheckBox checkbox6 = (CheckBox) view.findViewById(R.id.checkBox6);
        ConstraintLayout checkBoxCard = (ConstraintLayout) view.findViewById(R.id.checkBoxCard);
        ConstraintLayout parent = (ConstraintLayout) view.findViewById(R.id.frameLayout2);
        Button filterBtn = (Button) view.findViewById(R.id.filterBtn);

        checkBoxCard.setVisibility(INVISIBLE);

        ConstraintSet closedFilter = new ConstraintSet();
        closedFilter.clone(parent);
        closedFilter.connect(R.id.posts, ConstraintSet.TOP, R.id.filterBtn, ConstraintSet.BOTTOM,16);
        ConstraintSet openFilter = new ConstraintSet();
        openFilter.clone(parent);
        openFilter.connect(R.id.posts, ConstraintSet.TOP, R.id.checkBoxCard, ConstraintSet.BOTTOM, 16);
        closedFilter.applyTo(parent);

        recyclerView = (RecyclerView) view.findViewById(R.id.posts);
        postRecyclerAdapter = new PostRecyclerAdapter(this, context);
        recyclerView.setAdapter(postRecyclerAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));

        fetchAndDisplayPosts();

        filterBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterToggle = !filterToggle;
                if (filterToggle) {
                    openFilter.applyTo(parent);
                    checkBoxCard.setVisibility(VISIBLE);
                }
                else {
                    closedFilter.applyTo(parent);
                    checkBoxCard.setVisibility(INVISIBLE);
                }
                if (postList == null) { nullLabel.setVisibility(VISIBLE); }
                else { nullLabel.setVisibility(INVISIBLE); }
            }
        });

        checkbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    filters.add("Electronics");
                }
                else {
                    filters.remove("Electronics");
                }
                fetchAndDisplayPosts();

            }
        });
        checkbox2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    filters.add("Pets");
                }
                else {
                    filters.remove("Pets");
                }
                fetchAndDisplayPosts();

            }
        });
        checkbox3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    filters.add("Phones");
                }
                else {
                    filters.remove("Phones");
                }
                fetchAndDisplayPosts();

            }
        });
        checkbox4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    filters.add("Wallets");
                }
                else {
                    filters.remove("Wallets");
                }
                fetchAndDisplayPosts();

            }
        });
        checkbox5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    filters.add("Keys");
                }
                else {
                    filters.remove("Keys");
                }
                fetchAndDisplayPosts();

            }
        });
        checkbox6.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    filters.add("Clothes");
                }
                else {
                    filters.remove("Clothes");
                }
                fetchAndDisplayPosts();

            }
        });


        return view;
    }


    @Override
    public void onItemClick(int position) {
        OpenPostFrag openPostFrag = new OpenPostFrag();
        Post post = postList.get(position);

        Bundle args = new Bundle();
        args.putSerializable("post", post);
        openPostFrag.setArguments(args);

        getParentFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainerView, openPostFrag)
                .setReorderingAllowed(true)
                .addToBackStack(null)
                .commit();
    }
}