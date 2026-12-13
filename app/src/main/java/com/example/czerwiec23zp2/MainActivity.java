package com.example.czerwiec23zp2;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final String[] quotes = {
            "Dzień dobry",
            "Good morning",
            "Buenos dias"
    };


    private final Typeface[] fontFamilies = {
            Typeface.SANS_SERIF,
            Typeface.SERIF,
            Typeface.MONOSPACE,
            Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD_ITALIC)
    };

    private final String[] fontFamilyNames = {
            "Sans-Serif",
            "Serif",
            "Monospace",
            "Sans-Serif Bold Italic"
    };

    private int currentQuoteIndex = 0;
    private int currentFontIndex = 0;

    private TextView tvSizeLabel;
    private TextView tvQuote;
    private TextView tvFontFamilyInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvSizeLabel = findViewById(R.id.tvSizeLabel);
        SeekBar sbFontSize = findViewById(R.id.sbFontSize);
        tvQuote = findViewById(R.id.tvQuote);
        Button btnNextQuote = findViewById(R.id.btnNextQuote);
        tvFontFamilyInfo = findViewById(R.id.tvFontFamilyInfo);
        Button btnNextFont = findViewById(R.id.btnNextFont);

        tvQuote.setText(quotes[currentQuoteIndex]);
        tvFontFamilyInfo.setText("Krój pisma: " + fontFamilyNames[currentFontIndex]);

        sbFontSize.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvSizeLabel.setText("Rozmiar: " + progress);
                tvQuote.setTextSize((float) progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        btnNextQuote.setOnClickListener(v -> {
            currentQuoteIndex = (currentQuoteIndex + 1) % quotes.length;
            tvQuote.setText(quotes[currentQuoteIndex]);
        });

        btnNextFont.setOnClickListener(v -> {
            currentFontIndex = (currentFontIndex + 1) % fontFamilies.length;
            tvQuote.setTypeface(fontFamilies[currentFontIndex]);
            tvFontFamilyInfo.setText("Krój pisma: " + fontFamilyNames[currentFontIndex]);
        });
    }
}