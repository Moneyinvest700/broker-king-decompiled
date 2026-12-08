package com.orangeleaf.orange_leaf;

import F2.h;
import X1.AbstractActivityC0120d;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends AbstractActivityC0120d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f2719l = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinkedHashMap f2720k;

    public final void m(Intent intent) {
        if (intent == null) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("launched_from_notification", false);
        Log.d("MainActivity", "handleIntent: launchedFromNotification = " + booleanExtra);
        if (booleanExtra) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle extras = intent.getExtras();
            if (extras != null) {
                for (String str : extras.keySet()) {
                    Object obj = extras.get(str);
                    if (obj != null) {
                        linkedHashMap.put(str, obj.toString());
                    }
                }
            }
            this.f2720k = linkedHashMap;
            Log.d("MainActivity", "Cached intent data from notification: " + linkedHashMap);
            intent.removeExtra("launched_from_notification");
        }
    }

    @Override // X1.AbstractActivityC0120d, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 27) {
            setShowWhenLocked(true);
            setTurnScreenOn(true);
        } else {
            getWindow().addFlags(2621440);
        }
        m(getIntent());
    }

    @Override // X1.AbstractActivityC0120d, android.app.Activity
    public final void onNewIntent(Intent intent) {
        h.e(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        m(intent);
    }
}
