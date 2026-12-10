package com.storm.chess;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.graphics.Color;
public class MainActivity extends Activity {
  @Override public void onCreate(Bundle b) {
    super.onCreate(b);
    getWindow().requestFeature(Window.FEATURE_NO_TITLE);
    getWindow().setStatusBarColor(Color.rgb(12,8,12));
    getWindow().setNavigationBarColor(Color.rgb(12,8,12));
    WebView web = new WebView(this);
    web.setBackgroundColor(Color.rgb(9,9,13));
    WebSettings settings = web.getSettings();
    settings.setJavaScriptEnabled(true);
    settings.setDomStorageEnabled(true);
    settings.setAllowFileAccess(true);
    web.setOverScrollMode(View.OVER_SCROLL_NEVER);
    setContentView(web);
    web.loadUrl("file:///android_asset/index.html");
  }
  @Override public void onBackPressed() { super.onBackPressed(); }
}