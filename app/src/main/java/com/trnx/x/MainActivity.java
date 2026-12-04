package com.trnx.x;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.view.View;
import android.graphics.Color;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b) {
  super.onCreate(b);
  getWindow().setStatusBarColor(Color.rgb(10,10,14));
  getWindow().setNavigationBarColor(Color.rgb(10,10,14));
  WebView w=new WebView(this);
  w.setBackgroundColor(Color.rgb(10,10,14));
  w.getSettings().setJavaScriptEnabled(true);
  w.getSettings().setDomStorageEnabled(true);
  w.setOverScrollMode(View.OVER_SCROLL_NEVER);
  w.loadUrl("file:///android_asset/index.html");
  setContentView(w);
 }
}
