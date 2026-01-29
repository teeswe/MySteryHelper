package com.example.mysteryhelper;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mysteryhelper.databinding.ActivityMainBinding;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private String[] plotFragments;
    private Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        plotFragments = getResources().getStringArray(R.array.plot_fragments);

        binding.btnGetHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int index = random.nextInt(plotFragments.length);
                binding.tvOutput.setText(plotFragments[index]);
            }
        });
    }


    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        //  output TextView
        outState.putString("KEY_PLOT", binding.tvOutput.getText().toString());
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        //  text back into the TextView
        String savedPlot = savedInstanceState.getString("KEY_PLOT");
        binding.tvOutput.setText(savedPlot);
    }
}