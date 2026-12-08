# App code (decompiled Java, base APK only)

Files: app classes (com.orangeleaf.orange_leaf) and small Flutter plugin glue. Payment (Razorpay) and Play-licence (pairip) code is NOT included.

## com/orangeleaf/orange_leaf/MainActivity.java
```java
package com.orangeleaf.orange_leaf;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import h3.i;
import java.util.LinkedHashMap;
import x2.AbstractActivityC0578c;

/* loaded from: /tmp/w/apk/classes.dex */
public final class MainActivity extends AbstractActivityC0578c {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f3251m = 0;

    /* renamed from: l, reason: collision with root package name */
    public LinkedHashMap f3252l;

    public final void n(Intent intent) {
        if (intent != null) {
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
                this.f3252l = linkedHashMap;
                Log.d("MainActivity", "Cached intent data from notification: " + linkedHashMap);
                intent.removeExtra("launched_from_notification");
            }
        }
    }

    @Override // x2.AbstractActivityC0578c, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n(getIntent());
    }

    @Override // x2.AbstractActivityC0578c, android.app.Activity
    public final void onNewIntent(Intent intent) {
        i.e(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        n(intent);
    }
}
```

## com/orangeleaf/orange_leaf/MyFirebaseMessagingService.java
```java
package com.orangeleaf.orange_leaf;

import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingService;

/* loaded from: /tmp/w/apk/classes.dex */
public final class MyFirebaseMessagingService extends FlutterFirebaseMessagingService {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0262, code lost:
    
        if (r9 == null) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0265, code lost:
    
        r8 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x026b, code lost:
    
        if (r2.equals("project_campaign_ready") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x027c, code lost:
    
        r9 = (java.lang.String) r1.get("campaign_id");
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0284, code lost:
    
        if (r9 != null) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0272, code lost:
    
        if (r2.equals("project_campaign_failed") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0279, code lost:
    
        if (r2.equals("project_campaign_rejected") == false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x028f, code lost:
    
        if (r9 == null) goto L169;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x00da. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x024b  */
    @Override // io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingService, com.google.firebase.messaging.FirebaseMessagingService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(i2.C0323x r19) {
        /*
            Method dump skipped, instructions count: 978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.orangeleaf.orange_leaf.MyFirebaseMessagingService.c(i2.x):void");
    }
}
```

## com/orangeleaf/orange_leaf/BrokerKingApplication.java
```java
package com.orangeleaf.orange_leaf;

import android.app.Application;
import android.app.NotificationManager;
import android.os.Build;
import h3.i;
import java.util.Iterator;
import java.util.LinkedHashMap;
import q2.AbstractC0486b;
import q2.C0485a;

/* loaded from: /tmp/w/apk/classes.dex */
public class BrokerKingApplication extends Application {
    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        LinkedHashMap linkedHashMap = AbstractC0486b.f4612a;
        if (Build.VERSION.SDK_INT >= 26) {
            Object systemService = getSystemService("notification");
            i.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            Iterator it = AbstractC0486b.f4612a.values().iterator();
            while (it.hasNext()) {
                notificationManager.createNotificationChannel(AbstractC0486b.a((C0485a) it.next()));
            }
        }
    }
}
```

## com/crazecoder/openfile/FileProvider.java
```java
package com.crazecoder.openfile;

import t.AbstractC0521b;

/* loaded from: /tmp/w/apk/classes.dex */
public class FileProvider extends AbstractC0521b {
}
```

## dev/fluttercommunity/plus/share/ShareFileProvider.java
```java
package dev.fluttercommunity.plus.share;

import t.AbstractC0521b;

/* loaded from: /tmp/w/apk/classes.dex */
public final class ShareFileProvider extends AbstractC0521b {
}
```

## dev/fluttercommunity/plus/share/SharePlusPendingIntent.java
```java
package dev.fluttercommunity.plus.share;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import h3.i;

/* loaded from: /tmp/w/apk/classes.dex */
public final class SharePlusPendingIntent extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static String f3314a = "";

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ComponentName componentName;
        Object parcelableExtra;
        i.e(context, "context");
        i.e(intent, "intent");
        if (Build.VERSION.SDK_INT >= 33) {
            parcelableExtra = intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT", ComponentName.class);
            componentName = (ComponentName) parcelableExtra;
        } else {
            componentName = (ComponentName) intent.getParcelableExtra("android.intent.extra.CHOSEN_COMPONENT");
        }
        if (componentName != null) {
            String flattenToString = componentName.flattenToString();
            i.d(flattenToString, "flattenToString(...)");
            f3314a = flattenToString;
        }
    }
}
```

## com/github/dart_lang/jni/JniPlugin.java
```java
package com.github.dart_lang.jni;

import E2.b;

/* loaded from: /tmp/w/apk/classes.dex */
public class JniPlugin implements b {
    static {
        System.loadLibrary("dartjni");
        setClassLoader(JniPlugin.class.getClassLoader());
    }

    public static native void setClassLoader(ClassLoader classLoader);

    @Override // E2.b
    public void onAttachedToEngine(E2.a aVar) {
    }

    @Override // E2.b
    public void onDetachedFromEngine(E2.a aVar) {
    }
}
```

## com/github/dart_lang/jni/JniUtils.java
```java
package com.github.dart_lang.jni;

/* loaded from: /tmp/w/apk/classes.dex */
public class JniUtils {
    static {
        System.loadLibrary("dartjni");
    }

    public static native Object fromReferenceAddress(long j4);
}
```

## com/github/dart_lang/jni/PortCleaner.java
```java
package com.github.dart_lang.jni;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /tmp/w/apk/classes.dex */
public class PortCleaner {
    private final ReferenceQueue<Object> queue = new ReferenceQueue<>();
    private final PortPhantom list = new PortPhantom();

    static {
        System.loadLibrary("dartjni");
    }

    public PortCleaner() {
        Thread thread = new Thread(new Runnable() { // from class: com.github.dart_lang.jni.a
            @Override // java.lang.Runnable
            public final void run() {
                PortCleaner.this.lambda$new$0();
            }
        }, "PortCleaner");
        thread.setDaemon(true);
        thread.start();
    }

    private static native void clean(long j4);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        while (true) {
            try {
                PortPhantom portPhantom = (PortPhantom) this.queue.remove();
                portPhantom.remove();
                long j4 = portPhantom.port;
                if (j4 != 0) {
                    clean(j4);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void register(Object obj, long j4) {
        new PortPhantom(obj, j4);
    }

    /* loaded from: /tmp/w/apk/classes.dex */
    public class PortPhantom extends PhantomReference<Object> {
        PortPhantom next;
        final long port;
        PortPhantom prev;

        public PortPhantom(Object obj, long j4) {
            super(obj, PortCleaner.this.queue);
            this.prev = this;
            this.next = this;
            this.port = j4;
            insert();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void remove() {
            synchronized (PortCleaner.this.list) {
                PortPhantom portPhantom = this.next;
                portPhantom.prev = this.prev;
                this.prev.next = portPhantom;
                this.prev = this;
                this.next = this;
            }
        }

        public void insert() {
            synchronized (PortCleaner.this.list) {
                this.prev = PortCleaner.this.list;
                PortPhantom portPhantom = PortCleaner.this.list.next;
                this.next = portPhantom;
                portPhantom.prev = this;
                PortCleaner.this.list.next = this;
            }
        }

        public PortPhantom() {
            super(null, null);
            this.prev = this;
            this.next = this;
            this.port = 0L;
        }
    }
}
```

## com/github/dart_lang/jni/PortContinuation.java
```java
package com.github.dart_lang.jni;

import Y2.d;
import Y2.j;
import p3.B;
import w3.e;

/* loaded from: /tmp/w/apk/classes.dex */
public class PortContinuation<T> implements d {
    private final long port;

    static {
        System.loadLibrary("dartjni");
    }

    public PortContinuation(long j4) {
        this.port = j4;
    }

    private native void _resumeWith(long j4, Object obj);

    @Override // Y2.d
    public j getContext() {
        e eVar = B.f4519a;
        return w3.d.f5092i;
    }

    @Override // Y2.d
    public void resumeWith(Object obj) {
        _resumeWith(this.port, obj);
    }
}
```

## com/github/dart_lang/jni/PortProxyBuilder.java
```java
package com.github.dart_lang.jni;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: /tmp/w/apk/classes.dex */
public class PortProxyBuilder implements InvocationHandler {
    private static final PortCleaner cleaner = new PortCleaner();
    private static final Method equals;
    private static final Method hashCode;
    private static final Method toString;
    private final long isolateId;
    private final long mainPortId;
    private boolean built = false;
    private final HashMap<String, DartImplementation> implementations = new HashMap<>();
    private final HashSet<String> asyncMethods = new HashSet<>();

    /* loaded from: /tmp/w/apk/classes.dex */
    public static final class DartException extends Exception {
        Throwable cause;

        private DartException(String str, Throwable th) {
            super(str);
            this.cause = th;
        }
    }

    /* loaded from: /tmp/w/apk/classes.dex */
    public static final class DartImplementation {
        final long pointer;
        final long port;

        public DartImplementation(long j4, long j5) {
            this.port = j4;
            this.pointer = j5;
        }
    }

    static {
        try {
            equals = Object.class.getDeclaredMethod("equals", Object.class);
            hashCode = Object.class.getDeclaredMethod("hashCode", null);
            toString = Object.class.getDeclaredMethod("toString", null);
            System.loadLibrary("dartjni");
        } catch (NoSuchMethodException unused) {
            throw new Error();
        }
    }

    public PortProxyBuilder(long j4, long j5) {
        this.isolateId = j4;
        this.mainPortId = j5;
    }

    private static native void _cleanUp(long j4);

    private static native Object[] _invoke(long j4, long j5, long j6, long j7, Object obj, String str, Object[] objArr, boolean z3);

    private static void appendType(StringBuilder sb, Class<?> cls) {
        if (cls == Void.TYPE) {
            sb.append('V');
            return;
        }
        if (cls == Boolean.TYPE) {
            sb.append('Z');
            return;
        }
        if (cls == Byte.TYPE) {
            sb.append('B');
            return;
        }
        if (cls == Character.TYPE) {
            sb.append('C');
            return;
        }
        if (cls == Short.TYPE) {
            sb.append('S');
            return;
        }
        if (cls == Integer.TYPE) {
            sb.append('I');
            return;
        }
        if (cls == Long.TYPE) {
            sb.append('J');
            return;
        }
        if (cls == Float.TYPE) {
            sb.append('F');
            return;
        }
        if (cls == Double.TYPE) {
            sb.append('D');
            return;
        }
        if (cls.isArray()) {
            sb.append('[');
            appendType(sb, cls.getComponentType());
        } else {
            sb.append('L');
            sb.append(cls.getName().replace('.', '/'));
            sb.append(';');
        }
    }

    private static String getDescriptor(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        sb.append('(');
        for (Class<?> cls : method.getParameterTypes()) {
            appendType(sb, cls);
        }
        sb.append(')');
        appendType(sb, method.getReturnType());
        return sb.toString();
    }

    public void addImplementation(String str, long j4, long j5, List<String> list) {
        this.implementations.put(str, new DartImplementation(j4, j5));
        this.asyncMethods.addAll(list);
    }

    public Object build() {
        if (!this.implementations.isEmpty()) {
            if (!this.built) {
                this.built = true;
                ArrayList arrayList = new ArrayList();
                Iterator<String> it = this.implementations.keySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(Class.forName(it.next()));
                }
                Object newProxyInstance = Proxy.newProxyInstance(((Class) arrayList.get(0)).getClassLoader(), (Class[]) arrayList.toArray(new Class[0]), this);
                Iterator<DartImplementation> it2 = this.implementations.values().iterator();
                while (it2.hasNext()) {
                    cleaner.register(newProxyInstance, it2.next().port);
                }
                return newProxyInstance;
            }
            throw new IllegalStateException("This proxy has already been built");
        }
        throw new IllegalStateException("No interface implementation added");
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        boolean z3 = true;
        if (method.equals(equals)) {
            if (obj != objArr[0]) {
                z3 = false;
            }
            return Boolean.valueOf(z3);
        }
        if (method.equals(hashCode)) {
            return Integer.valueOf(System.identityHashCode(obj));
        }
        if (method.equals(toString)) {
            return obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
        }
        DartImplementation dartImplementation = this.implementations.get(method.getDeclaringClass().getName());
        String descriptor = getDescriptor(method);
        boolean contains = this.asyncMethods.contains(descriptor);
        Object[] _invoke = _invoke(dartImplementation.port, this.isolateId, this.mainPortId, dartImplementation.pointer, obj, descriptor, objArr, !contains);
        if (contains) {
            return null;
        }
        _cleanUp(((Long) _invoke[0]).longValue());
        Object obj2 = _invoke[1];
        if (obj2 instanceof DartException) {
            Throwable th = ((DartException) obj2).cause;
            if (th != null) {
                throw th;
            }
            throw ((DartException) obj2);
        }
        return obj2;
    }
}
```

## com/github/dart_lang/jni/R.java
```java
package com.github.dart_lang.jni;

/* loaded from: /tmp/w/apk/classes.dex */
public final class R {
    private R() {
    }
}
```

## com/github/dart_lang/jni_flutter/JniFlutterPlugin.java
```java
package com.github.dart_lang.jni_flutter;

import E2.b;
import F2.a;
import android.app.Activity;
import android.content.Context;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import k.X0;

/* loaded from: /tmp/w/apk/classes.dex */
public class JniFlutterPlugin implements b, a {
    private static Context context;
    private static final ConcurrentHashMap<Long, JniFlutterPlugin> pluginMap = new ConcurrentHashMap<>();
    private volatile Activity activity;
    private long engineId;

    public static Activity getActivity(long j4) {
        JniFlutterPlugin jniFlutterPlugin = pluginMap.get(Long.valueOf(j4));
        Objects.requireNonNull(jniFlutterPlugin);
        return jniFlutterPlugin.activity;
    }

    public static Context getApplicationContext() {
        return context;
    }

    private void setActivity(Activity activity) {
        this.activity = activity;
    }

    @Override // F2.a
    public void onAttachedToActivity(F2.b bVar) {
        setActivity((Activity) ((X0) bVar).g);
    }

    @Override // E2.b
    public void onAttachedToEngine(E2.a aVar) {
        long j4 = aVar.f211b.w;
        this.engineId = j4;
        context = aVar.f210a;
        pluginMap.put(Long.valueOf(j4), this);
    }

    @Override // F2.a
    public void onDetachedFromActivity() {
        setActivity(null);
    }

    @Override // F2.a
    public void onDetachedFromActivityForConfigChanges() {
        setActivity(null);
    }

    @Override // E2.b
    public void onDetachedFromEngine(E2.a aVar) {
        this.activity = null;
        pluginMap.remove(Long.valueOf(this.engineId));
    }

    @Override // F2.a
    public void onReattachedToActivityForConfigChanges(F2.b bVar) {
        setActivity((Activity) ((X0) bVar).g);
    }
}
```

## com/github/dart_lang/jni_flutter/R.java
```java
package com.github.dart_lang.jni_flutter;

/* loaded from: /tmp/w/apk/classes.dex */
public final class R {
    private R() {
    }
}
```
