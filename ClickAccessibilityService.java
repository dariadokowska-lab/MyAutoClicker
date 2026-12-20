package pl.private.autoclicker;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;

public class ClickAccessibilityService extends AccessibilityService {
    private WindowManager wm;
    private View panel, target;
    private WindowManager.LayoutParams panelLp, targetLp;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private boolean running = false, gestureBusy = false;
    private static final long INTERVAL_MS = 100;
    private TextView status;

    @Override public void onServiceConnected() {
        super.onServiceConnected(); wm = (WindowManager)getSystemService(WINDOW_SERVICE); showOverlay();
    }
    private int overlayType() { return WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY; }
    private GradientDrawable bg(int color, int radius) { GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d; }

    private void showOverlay() {
        if (panel != null) return;
        LinearLayout box = new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL); box.setPadding(12,8,12,8); box.setBackground(bg(0xee172033,24));
        TextView heading = new TextView(this); heading.setText("MY AUTOCLICKER · 100 ms"); heading.setTextColor(Color.WHITE); heading.setTextSize(12); heading.setPadding(4,2,4,8); box.addView(heading);
        status = new TextView(this); status.setText("Przeciągnij cel na przycisk"); status.setTextColor(0xffdce5ff); status.setTextSize(11); status.setPadding(4,0,4,5); box.addView(status);
        LinearLayout buttons = new LinearLayout(this); buttons.setOrientation(LinearLayout.HORIZONTAL);
        Button start = new Button(this); start.setText("START"); start.setOnClickListener(v -> startClicking()); buttons.addView(start, new LinearLayout.LayoutParams(0,-2,1));
        Button stop = new Button(this); stop.setText("STOP"); stop.setOnClickListener(v -> stopClicking()); buttons.addView(stop, new LinearLayout.LayoutParams(0,-2,1)); box.addView(buttons);
        panel = box; panelLp = new WindowManager.LayoutParams(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT, overlayType(), WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, PixelFormat.TRANSLUCENT); panelLp.gravity=Gravity.TOP|Gravity.LEFT; panelLp.x=12; panelLp.y=100;
        wm.addView(panel,panelLp);
        TextView dot = new TextView(this); dot.setText("✛"); dot.setTextColor(Color.WHITE); dot.setTextSize(27); dot.setGravity(Gravity.CENTER); dot.setBackground(bg(0xff2457d6,100)); target=dot;
        targetLp = new WindowManager.LayoutParams(dp(54),dp(54),overlayType(),WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE|WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,PixelFormat.TRANSLUCENT); targetLp.gravity=Gravity.TOP|Gravity.LEFT; targetLp.x=160; targetLp.y=420;
        dot.setOnTouchListener(new View.OnTouchListener(){ float sx,sy; int ox,oy; public boolean onTouch(View v,MotionEvent e){ if(running) return true; if(e.getAction()==MotionEvent.ACTION_DOWN){sx=e.getRawX();sy=e.getRawY();ox=targetLp.x;oy=targetLp.y;return true;} if(e.getAction()==MotionEvent.ACTION_MOVE){targetLp.x=ox+(int)(e.getRawX()-sx);targetLp.y=oy+(int)(e.getRawY()-sy);wm.updateViewLayout(target,targetLp);return true;} return true; }});
        wm.addView(target,targetLp);
    }
    private int dp(int n){return (int)(n*getResources().getDisplayMetrics().density+0.5f);}
    private final Runnable clickLoop = new Runnable(){ public void run(){ if(!running)return; if(!gestureBusy){gestureBusy=true; float x=targetLp.x+dp(27), y=targetLp.y+dp(27); Path p=new Path();p.moveTo(x,y); GestureDescription.StrokeDescription s=new GestureDescription.StrokeDescription(p,0,45); dispatchGesture(new GestureDescription.Builder().addStroke(s).build(),new GestureResultCallback(){@Override public void onCompleted(GestureDescription g){gestureBusy=false;} @Override public void onCancelled(GestureDescription g){gestureBusy=false;}},null); } handler.postDelayed(this,INTERVAL_MS); }};
    private void startClicking(){ if(target==null)return; running=true; target.setAlpha(.65f); status.setText("DZIAŁA · naciśnij STOP"); handler.removeCallbacks(clickLoop); handler.post(clickLoop); }
    private void stopClicking(){running=false;handler.removeCallbacks(clickLoop);if(target!=null)target.setAlpha(1f);if(status!=null)status.setText("ZATRZYMANO · przesuń cel");}
    @Override public void onAccessibilityEvent(android.view.accessibility.AccessibilityEvent e){}
    @Override public void onInterrupt(){stopClicking();}
    @Override public void onDestroy(){stopClicking();if(wm!=null){if(panel!=null)wm.removeView(panel);if(target!=null)wm.removeView(target);}panel=null;target=null;super.onDestroy();}
}
