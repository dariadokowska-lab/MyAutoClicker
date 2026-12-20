package pl.private.autoclicker;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.provider.Settings;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(28, 36, 28, 28); root.setGravity(Gravity.CENTER_HORIZONTAL);
        TextView title = new TextView(this); title.setText("My AutoClicker"); title.setTextSize(27); title.setTextColor(0xff172033); title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(-1, -2));
        TextView info = new TextView(this); info.setText("Automatyczne pojedyncze kliknięcie co 100 ms.\n\n1. Włącz usługę dostępności.\n2. Wróć do tej aplikacji.\n3. Przejdź do aplikacji, w której chcesz klikać.\n4. Przeciągnij cel na wybrany przycisk i naciśnij START.\n5. Naciśnij STOP, aby zakończyć."); info.setTextSize(16); info.setTextColor(0xff303846); info.setPadding(0,28,0,28);
        root.addView(info, new LinearLayout.LayoutParams(-1,-2));
        Button settings = new Button(this); settings.setText("WŁĄCZ USŁUGĘ DOSTĘPNOŚCI"); settings.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        root.addView(settings, new LinearLayout.LayoutParams(-1,-2));
        TextView note = new TextView(this); note.setText("Po włączeniu usługi pływający panel pojawi się na ekranie. Android może wymagać dodatkowego potwierdzenia."); note.setTextSize(13); note.setTextColor(0xff606978); note.setPadding(0,22,0,0); root.addView(note);
        setContentView(root);
    }
}
