package com.qswqn.liquidos18;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
public class MainActivity extends Activity {
 private int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+0.5f);}
 @Override public void onCreate(Bundle b){
  super.onCreate(b); getWindow().getDecorView().setBackgroundColor(Color.rgb(12,16,27));
  LinearLayout root=new LinearLayout(this); root.setOrientation(1); root.setPadding(dp(24),dp(42),dp(24),dp(24));
  TextView title=new TextView(this); title.setText("LiquidOS 18"); title.setTextColor(Color.WHITE); title.setTextSize(30); title.setTypeface(Typeface.DEFAULT,Typeface.BOLD); root.addView(title);
  TextView sub=new TextView(this); sub.setText("Realme UI • Liquid Glass concept • Alpha 0.1.1"); sub.setTextColor(Color.LTGRAY); sub.setTextSize(14); sub.setPadding(0,dp(8),0,dp(24)); root.addView(sub);
  addCard(root,"Module status","Companion app installed. LSPosed entry point included.");
  addCard(root,"Current build","Alpha scaffold only. SystemUI visual hooks are not enabled yet.");
  addCard(root,"Safety","Do not enable experimental SystemUI hooks until tested for your exact firmware.");
  TextView footer=new TextView(this); footer.setText("Realme LiquidOS 18 | qswqn01-art"); footer.setTextColor(0xff8c9bb8); footer.setTextSize(12); footer.setGravity(Gravity.CENTER); footer.setPadding(0,dp(28),0,0); root.addView(footer); setContentView(root);
 }
 private void addCard(LinearLayout root,String heading,String body){
  LinearLayout card=new LinearLayout(this); card.setOrientation(1); card.setPadding(dp(18),dp(16),dp(18),dp(16)); card.setBackgroundColor(0xff202b40);
  LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2); lp.bottomMargin=dp(14); root.addView(card,lp);
  TextView h=new TextView(this); h.setText(heading); h.setTextColor(Color.WHITE); h.setTextSize(17); h.setTypeface(Typeface.DEFAULT,Typeface.BOLD); card.addView(h);
  TextView t=new TextView(this); t.setText(body); t.setTextColor(0xffd4deef); t.setTextSize(14); t.setPadding(0,dp(7),0,0); card.addView(t);
 }
}
