package com.orangeleaf.orange_leaf;

import C.d;
import F2.h;
import K1.C;
import android.R;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p056r.e;

/* JADX INFO: loaded from: classes.dex */
public final class MyFirebaseMessagingService extends FlutterFirebaseMessagingService {
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x008c A[EDGE_INSN: B:39:0x008c->B:41:0x0096 BREAK  A[LOOP:0: B:25:0x0066->B:37:0x0086]] */
    /* JADX WARN: Code duplicated, block: B:40:0x0091 A[EDGE_INSN: B:40:0x0091->B:41:0x0096 BREAK  A[LOOP:0: B:25:0x0066->B:37:0x0086]] */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:82:0x008a A[SYNTHETIC] */
    @Override // io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingService, com.google.firebase.messaging.FirebaseMessagingService
    public final void c(C c) {
        int iIntValue;
        Integer numValueOf;
        int i3;
        int i4;
        int i5;
        int iDigit;
        int i6;
        HashMap mapA = c.a();
        Log.d("MyFcmService", "Native FCM onMessageReceived data payload: " + mapA);
        String str = (String) mapA.get("type");
        if (!h.a(str, "new_match")) {
            if (h.a(str, "post_matches_ready")) {
                if (e()) {
                    Log.d("MyFcmService", "App is in foreground, skipping native notification for post_matches_ready");
                    return;
                } else {
                    f(mapA);
                    return;
                }
            }
            return;
        }
        if (e()) {
            Log.d("MyFcmService", "App is in foreground, skipping native notification for new_match");
            return;
        }
        String str2 = (String) mapA.get("match_score");
        if (str2 == null) {
            iIntValue = 0;
        } else {
            int length = str2.length();
            if (length != 0) {
                char cCharAt = str2.charAt(0);
                int i7 = -2147483647;
                if (cCharAt < '0') {
                    if (length != 1) {
                        if (cCharAt == '+') {
                            i3 = 1;
                            i4 = 0;
                            i5 = 0;
                            int i8 = -59652323;
                            while (true) {
                                if (i3 < length) {
                                    if (i4 != 0) {
                                        numValueOf = Integer.valueOf(i5);
                                        break;
                                    } else {
                                        numValueOf = Integer.valueOf(-i5);
                                        break;
                                    }
                                }
                                iDigit = Character.digit((int) str2.charAt(i3), 10);
                                if (iDigit >= 0 && ((i5 >= i8 || (i8 == -59652323 && i5 >= (i8 = i7 / 10))) && (i6 = i5 * 10) >= i7 + iDigit)) {
                                    i5 = i6 - iDigit;
                                    i3++;
                                }
                            }
                        } else if (cCharAt == '-') {
                            i7 = Integer.MIN_VALUE;
                            i3 = 1;
                        }
                    }
                    numValueOf = null;
                    break;
                } else {
                    i3 = 0;
                }
                i4 = i3;
                i5 = 0;
                int i9 = -59652323;
                while (true) {
                    if (i3 < length) {
                        if (i4 != 0) {
                            numValueOf = Integer.valueOf(i5);
                            break;
                        } else {
                            numValueOf = Integer.valueOf(-i5);
                            break;
                        }
                    }
                    iDigit = Character.digit((int) str2.charAt(i3), 10);
                    if (iDigit >= 0) {
                        i5 = i6 - iDigit;
                        i3++;
                    }
                    numValueOf = null;
                    break;
                }
            }
            numValueOf = null;
            break;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 0;
            }
        }
        if (!(iIntValue == 100)) {
            f(mapA);
            return;
        }
        String str3 = (String) mapA.get("broker_name");
        if (str3 == null) {
            str3 = "Unknown Broker";
        }
        String strConcat = (String) mapA.get("matched_post_description");
        if (strConcat == null && (strConcat = (String) mapA.get("body")) == null) {
            strConcat = str3.concat(" matching your requirement");
        }
        String str4 = (String) mapA.get("matched_post_id");
        if (str4 == null) {
            str4 = "";
        }
        Object systemService = getSystemService("notification");
        h.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        Uri defaultUri = RingtoneManager.getDefaultUri(1);
        if (Build.VERSION.SDK_INT >= 26) {
            d.n();
            NotificationChannel notificationChannelB = d.b();
            notificationChannelB.setDescription("Displays fullscreen overlays for new matches");
            notificationChannelB.enableLights(true);
            notificationChannelB.enableVibration(true);
            notificationChannelB.setSound(defaultUri, new AudioAttributes.Builder().setContentType(4).setUsage(6).build());
            notificationManager.createNotificationChannel(notificationChannelB);
        }
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.addFlags(872415232);
        for (Map.Entry entry : mapA.entrySet()) {
            intent.putExtra((String) entry.getKey(), (String) entry.getValue());
        }
        intent.putExtra("launched_from_notification", true);
        PendingIntent activity = PendingIntent.getActivity(this, str4.hashCode(), intent, 201326592);
        e eVar = new e(this, "new_match_call_channel");
        eVar.f4004u.icon = R.drawable.ic_menu_call;
        eVar.f3990e = e.b("New Match Alert");
        eVar.f = e.b(strConcat);
        eVar.f3995k = 1;
        eVar.f3998o = "call";
        eVar.f3992h = activity;
        eVar.c(128, true);
        eVar.c(16, true);
        Notification notification = eVar.f4004u;
        notification.sound = defaultUri;
        notification.audioStreamType = -1;
        notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
        eVar.c(2, true);
        Log.d("MyFcmService", "Triggering native Fullscreen Intent Notification for matchedPostId: ".concat(str4));
        notificationManager.notify(202, eVar.a());
    }

    public final boolean e() {
        Object systemService = getSystemService("activity");
        h.c(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && h.a(runningAppProcessInfo.processName, packageName)) {
                return true;
            }
        }
        return false;
    }

    public final void f(HashMap map) {
        String str = (String) map.get("type");
        String str2 = (String) map.get("title");
        if (str2 == null) {
            str2 = h.a(str, "new_match") ? "New Match Alert" : "Matches Ready";
        }
        String strConcat = (String) map.get("body");
        if (strConcat == null) {
            if (h.a(str, "new_match")) {
                String str3 = (String) map.get("broker_name");
                if (str3 == null) {
                    str3 = "A broker";
                }
                strConcat = str3.concat(" matched your requirement");
            } else {
                strConcat = "Tap to view matches for your post";
            }
        }
        String str4 = (String) map.get("post_id");
        if (str4 == null) {
            str4 = "";
        }
        Log.d("MyFcmService", "showStandardNotification: type=" + str + ", title=" + str2 + ", postId=" + str4);
        Object systemService = getSystemService("notification");
        h.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT >= 26) {
            d.n();
            NotificationChannel notificationChannelV = d.v();
            notificationChannelV.setDescription("Displays standard notifications for match updates");
            notificationChannelV.enableLights(true);
            notificationChannelV.enableVibration(true);
            notificationChannelV.setShowBadge(true);
            notificationChannelV.setLockscreenVisibility(1);
            notificationManager.createNotificationChannel(notificationChannelV);
            Log.d("MyFcmService", "Created/Updated notification channel: standard_notification_channel");
        }
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.addFlags(872415232);
        for (Map.Entry entry : map.entrySet()) {
            intent.putExtra((String) entry.getKey(), (String) entry.getValue());
        }
        intent.putExtra("launched_from_notification", true);
        PendingIntent activity = PendingIntent.getActivity(this, str4.concat("standard").hashCode(), intent, 201326592);
        e eVar = new e(this, "standard_notification_channel");
        eVar.f4004u.icon = com.orangeleaf.bn.R.mipmap.launcher_icon;
        eVar.f3990e = e.b(str2);
        eVar.f = e.b(strConcat);
        eVar.f3995k = 1;
        eVar.f3998o = "msg";
        eVar.f4001r = 1;
        eVar.c(16, true);
        eVar.c(8, false);
        eVar.f3991g = activity;
        int iAbs = Math.abs(str4.length() > 0 ? str4.hashCode() : (int) System.currentTimeMillis()) + 203;
        Log.d("MyFcmService", "Triggering native standard notification with ID: " + iAbs);
        notificationManager.notify(iAbs, eVar.a());
    }
}
