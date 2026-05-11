package com.example.sit305_7_1p;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.sit305_7_1p.data.DatabaseHelper;
import com.example.sit305_7_1p.model.Post;

import java.time.LocalDateTime;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CreatePostFrag#newInstance} factory method to
 * create an instance of this fragment.
 */
public class CreatePostFrag extends Fragment {

    DatabaseHelper db;
    String[] categories = {
            "Electronics",
            "Pets",
            "Phones",
            "Wallets",
            "Keys",
            "Clothes"
    };
    Uri imageUri;

    public CreatePostFrag() {
        // Required empty public constructor
    }

    public static CreatePostFrag newInstance() {
        CreatePostFrag fragment = new CreatePostFrag();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {}
    }

    private final ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    imageUri = result.getData().getData();
                    if (imageUri != null) {
                        requireContext().getContentResolver()
                                .takePersistableUriPermission(
                                        imageUri,
                                        Intent.FLAG_GRANT_READ_URI_PERMISSION
                                );
                    }
                    ImageView uploadedImg = requireView().findViewById(R.id.uploadedImg);
                    uploadedImg.setImageURI(imageUri);
                }
            }
    );

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view =  inflater.inflate(R.layout.fragment_create_post, container, false);
        Context context = requireContext();

        db = new DatabaseHelper(context);

        RadioGroup radioGroup = (RadioGroup) view.findViewById(R.id.radioGroup);
        EditText nameInput = (EditText) view.findViewById(R.id.nameInput);
        EditText phoneInput = (EditText) view.findViewById(R.id.phoneInput);
        EditText descriptionInput = (EditText) view.findViewById(R.id.descriptionInput);
        EditText locationInput = (EditText) view.findViewById(R.id.locationInput);
        Spinner categorySpinner = (Spinner) view.findViewById(R.id.categorySpinner);
        Button imageBtn = (Button) view.findViewById(R.id.imageBtn);
        Button saveBtn = (Button) view.findViewById(R.id.saveBtn);
        ConstraintLayout parent = (ConstraintLayout) view.findViewById(R.id.linearLayout2);

        ConstraintSet yesImage = new ConstraintSet();
        yesImage.clone(parent);
        yesImage.connect(R.id.saveBtn, ConstraintSet.TOP, R.id.uploadedImg, ConstraintSet.BOTTOM, 35);

        ArrayAdapter<String> ad = new ArrayAdapter<>(
                context,
                android.R.layout.simple_spinner_item,
                categories
        );
        ad.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(ad);

        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        imageBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                intent.setType("image/*");
                intent.addCategory(Intent.CATEGORY_OPENABLE);

                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                intent.addFlags(Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);

                imagePickerLauncher.launch(intent);
                yesImage.applyTo(parent);
                Toast.makeText(context, "Image Uploaded!", Toast.LENGTH_SHORT);
            }
        });

        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LocalDateTime currentTime = LocalDateTime.now();

                int radioId = radioGroup.getCheckedRadioButtonId();
                String strImageUri;
                if (imageUri == null) {
                    strImageUri = "";
                }
                else {
                    strImageUri = imageUri.toString();
                }
                if (radioId != -1 &&
                        !nameInput.getText().toString().isEmpty() &&
                        !phoneInput.getText().toString().isEmpty() &&
                        !descriptionInput.getText().toString().isEmpty() &&
                        !locationInput.getText().toString().isEmpty()) {
                    RadioButton selectedBtn = (RadioButton) view.findViewById(radioId);
                    Post newPost = new Post(selectedBtn.getText().toString(),
                            nameInput.getText().toString(),
                            phoneInput.getText().toString(),
                            descriptionInput.getText().toString(),
                            currentTime.toString(),
                            locationInput.getText().toString(),
                            categorySpinner.getSelectedItem().toString(),
                            strImageUri);
                    long result = db.insertPost(newPost);
                    String logStr = "newPost.getId() in CreatePostFrag: " + newPost.getId();
                    Log.i("posts", logStr);
                    if (result > 0) { Toast.makeText(context, "Posted!", Toast.LENGTH_SHORT).show(); }
                    else { Toast.makeText(context, "Error posting.", Toast.LENGTH_SHORT).show(); }
                    getActivity().onBackPressed();
                }
                else { Toast.makeText(context, "Please fill out all fields", Toast.LENGTH_SHORT).show(); }


            }
        });


        return view;
    }
}