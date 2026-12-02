package com.isnacademy.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final int INK = Color.rgb(35, 35, 40);
    private static final int ORANGE = Color.rgb(242, 157, 25);
    private static final int PALE = Color.rgb(255, 248, 231);
    private static final int MUTED = Color.rgb(115, 116, 121);
    private LinearLayout page;
    private int xp;
    private int completed;
    private final String[][] questions = {
        {"‘Günaydın’ İngilizcede nasıl söylenir?", "Good morning", "Good night", "Goodbye", "Good morning"},
        {"‘Teşekkür ederim’ karşılığını seç.", "Please", "Thank you", "Excuse me", "Thank you"},
        {"Doğru tanışma cümlesini bul.", "My name is Ada.", "I name Ada.", "I am name Ada.", "My name is Ada."},
        {"‘Nasılsın?’ sorusuna uygun cevap hangisi?", "I'm fine, thanks.", "See you yesterday.", "I am 20 years.", "I'm fine, thanks."},
        {"‘Bir kahve alabilir miyim?’ cümlesini seç.", "Can I have a coffee, please?", "I coffee want yesterday.", "Where coffee are?", "Can I have a coffee, please?"},
        {"Boşluğu tamamla: She ___ a student.", "are", "is", "am", "is"}
    };
    private final String[] lessonTitles = {
        "Selamlaşma", "Nazik ifadeler", "Kendini tanıt", "Nasılsın?", "Kafede", "Ben kimim?"
    };
    private final String[] lessonSubtitles = {
        "Hello, good morning", "Please & thank you", "My name is…", "How are you?", "Sipariş ver", "Am / is / are"
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.WHITE);
        getWindow().setNavigationBarColor(Color.WHITE);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR);
        xp = getPreferences(MODE_PRIVATE).getInt("xp", 0);
        completed = getPreferences(MODE_PRIVATE).getInt("completed", 0);
        render();
    }

    private void render() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(Color.WHITE);
        page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(8), dp(20), dp(30));
        scroll.addView(page);
        setContentView(scroll);

        LinearLayout top = row();
        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.isn_logo);
        logo.setScaleType(ImageView.ScaleType.FIT_CENTER);
        top.addView(logo, new LinearLayout.LayoutParams(dp(102), dp(58)));
        View spacer = new View(this);
        top.addView(spacer, new LinearLayout.LayoutParams(0, 1, 1));
        TextView streak = pill("🔥  " + (1 + completed / 3) + " gün");
        top.addView(streak);
        TextView points = pill("✦  " + xp + " XP");
        LinearLayout.LayoutParams pp = new LinearLayout.LayoutParams(-2, dp(38));
        pp.leftMargin = dp(8);
        points.setLayoutParams(pp);
        top.addView(points);
        page.addView(top);

        TextView eyebrow = text("İNGİLİZCE  ·  A1 BAŞLANGIÇ", 12, ORANGE, true);
        eyebrow.setLetterSpacing(.08f);
        add(eyebrow, 18, 0, 0, 6);
        add(text("Her gün biraz daha ileri.", 27, INK, true), 0, 0, 0, 4);
        add(text("Kısa derslerle İngilizce öğrenmeye başla.", 15, MUTED, false), 0, 0, 0, 16);

        LinearLayout progressCard = card(PALE);
        LinearLayout head = row();
        TextView progressTitle = text("A1 · İlk adımlar", 16, INK, true);
        head.addView(progressTitle, new LinearLayout.LayoutParams(0, -2, 1));
        head.addView(text(completed + " / " + lessonTitles.length + " ders", 13, MUTED, true));
        progressCard.addView(head);
        ProgressBar bar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        bar.setMax(lessonTitles.length);
        bar.setProgress(Math.min(completed, lessonTitles.length));
        bar.setProgressTintList(android.content.res.ColorStateList.valueOf(ORANGE));
        bar.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.rgb(235, 226, 207)));
        LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(-1, dp(8));
        bp.topMargin = dp(13);
        progressCard.addView(bar, bp);
        add(progressCard, 4, 0, 0, 21);

        add(text("ÖĞRENME YOLUN", 12, MUTED, true), 0, 0, 0, 8);
        add(text("Ünite 1 · Günlük İngilizce", 20, INK, true), 0, 0, 0, 12);
        for (int i = 0; i < lessonTitles.length; i++) addLesson(i);

        LinearLayout footer = card(Color.rgb(247, 248, 250));
        addTo(footer, text("Küçük adımlar, kalıcı öğrenme.", 15, INK, true), 0, 0, 0, 5);
        addTo(footer, text("İlerlemen bu cihazda saklanır.", 13, MUTED, false), 0, 0, 0, 0);
        add(footer, 18, 0, 0, 0);
    }

    private void addLesson(final int index) {
        boolean done = index < completed;
        boolean open = index <= completed;
        LinearLayout card = card(open ? Color.WHITE : Color.rgb(249, 249, 249));
        card.setBackground(background(open ? Color.WHITE : Color.rgb(249, 249, 249), Color.rgb(235, 235, 235), 18));
        LinearLayout line = row();
        TextView num = text(done ? "✓" : (open ? "▶" : "·"), 18, done ? Color.WHITE : (open ? INK : MUTED), true);
        num.setGravity(Gravity.CENTER);
        num.setBackground(background(done ? ORANGE : (open ? PALE : Color.rgb(241, 241, 241)), Color.TRANSPARENT, 30));
        line.addView(num, new LinearLayout.LayoutParams(dp(42), dp(42)));
        LinearLayout copy = new LinearLayout(this);
        copy.setOrientation(LinearLayout.VERTICAL);
        copy.setPadding(dp(12), dp(1), dp(4), 0);
        copy.addView(text(lessonTitles[index], 16, INK, true));
        copy.addView(text(lessonSubtitles[index], 13, MUTED, false));
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(0, -2, 1);
        line.addView(copy, cp);
        TextView action = text(done ? "TEKRAR" : (open ? "BAŞLA" : "KİLİTLİ"), 10, open ? ORANGE : MUTED, true);
        action.setLetterSpacing(.05f);
        line.addView(action);
        card.addView(line);
        card.setAlpha(open ? 1f : .72f);
        card.setOnClickListener(v -> {
            if (!open) {
                Toast.makeText(this, "Önce önceki dersi tamamla.", Toast.LENGTH_SHORT).show();
            } else {
                showQuestion(index);
            }
        });
        add(card, 0, 0, 0, 10);
    }

    private void showQuestion(int index) {
        String[] q = questions[index % questions.length];
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(8), dp(8), dp(8), dp(4));
        TextView prompt = text(q[0], 20, INK, true);
        content.addView(prompt);
        content.addView(text("Doğru cevabı seç", 14, MUTED, false));
        AlertDialog dialog = new AlertDialog.Builder(this)
            .setTitle("Ders " + (index + 1) + " · Mini alıştırma")
            .setView(content)
            .setNegativeButton("Kapat", (d, w) -> d.dismiss())
            .create();
        String[] choices = {q[1], q[2], q[3]};
        for (String choice : choices) {
            Button button = new Button(this);
            button.setAllCaps(false);
            button.setText(choice);
            button.setTextColor(INK);
            button.setTextSize(15);
            button.setBackground(background(PALE, Color.rgb(241, 224, 188), 14));
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, dp(50));
            p.topMargin = dp(10);
            content.addView(button, p);
            button.setOnClickListener(v -> {
                boolean correct = choice.equals(q[4]);
                if (correct) {
                    xp += 10;
                    if (index == completed && completed < lessonTitles.length) completed++;
                    getPreferences(MODE_PRIVATE).edit().putInt("xp", xp).putInt("completed", completed).apply();
                    Toast.makeText(this, "Harika! +10 XP kazandın.", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Bir kez daha düşün; öğrenmek denemekle başlar.", Toast.LENGTH_SHORT).show();
                }
                dialog.dismiss();
                render();
            });
        }
        dialog.show();
    }

    private LinearLayout card(int color) {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(dp(15), dp(14), dp(15), dp(14));
        l.setBackground(background(color, Color.rgb(238, 238, 238), 18));
        return l;
    }
    private LinearLayout row() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }
    private TextView pill(String value) {
        TextView t = text(value, 13, INK, true);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(10), 0, dp(10), 0);
        t.setBackground(background(PALE, Color.rgb(248, 235, 205), 30));
        return t;
    }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private void add(View v, int top, int left, int right, int bottom) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(dp(left), dp(top), dp(right), dp(bottom));
        page.addView(v, p);
    }
    private void addTo(LinearLayout parent, View v, int top, int left, int right, int bottom) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(dp(left), dp(top), dp(right), dp(bottom));
        parent.addView(v, p);
    }
    private GradientDrawable background(int color, int stroke, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        if (stroke != Color.TRANSPARENT) d.setStroke(dp(1), stroke);
        return d;
    }
    private int dp(int value) { return Math.round(value * getResources().getDisplayMetrics().density); }
}
