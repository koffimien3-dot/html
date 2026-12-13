package app.atelier;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import java.io.InputStream;
import java.util.Scanner;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        WebView web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        setContentView(web);
        try (InputStream in = getAssets().open("index.html")) {
            String html = new Scanner(in, "UTF-8").useDelimiter("\\A").next();
            web.loadDataWithBaseURL("https://atelier.invalid/", html, "text/html", "UTF-8", null);
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }
}
