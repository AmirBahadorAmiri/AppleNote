package ir.amirbahadoramiri.applenotebook;

import android.app.Application;

import ir.amirbahadoramiri.applenotebook.tools.sharedhelper.SharedHelper;

public class AppManager extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        SharedHelper.init(this);
    }
}
