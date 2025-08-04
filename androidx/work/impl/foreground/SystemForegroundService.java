package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import defpackage.a24;
import defpackage.a8e;
import defpackage.b8e;
import defpackage.itf;
import defpackage.p36;
import defpackage.qc7;
import defpackage.sv1;
import java.util.UUID;

/* loaded from: classes.dex */
public class SystemForegroundService extends qc7 implements a8e {
    public static final String Y = a24.e0("SystemFgService");
    public NotificationManager X;
    public Handler b;
    public boolean c;
    public b8e o;

    public final void a() {
        this.b = new Handler(Looper.getMainLooper());
        this.X = (NotificationManager) getApplicationContext().getSystemService("notification");
        b8e b8eVar = new b8e(getApplicationContext());
        this.o = b8eVar;
        if (b8eVar.x0 != null) {
            a24.B().x(b8e.y0, "A callback already exists.");
        } else {
            b8eVar.x0 = this;
        }
    }

    @Override // defpackage.qc7, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a();
    }

    @Override // defpackage.qc7, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.o.g();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        boolean z = this.c;
        String str = Y;
        if (z) {
            a24.B().P(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.o.g();
            a();
            this.c = false;
        }
        if (intent == null) {
            return 3;
        }
        b8e b8eVar = this.o;
        b8eVar.getClass();
        String action = intent.getAction();
        boolean zEquals = "ACTION_START_FOREGROUND".equals(action);
        String str2 = b8e.y0;
        if (zEquals) {
            a24.B().P(str2, "Started foreground service " + intent);
            b8eVar.b.c(new p36((Object) b8eVar, (Object) intent.getStringExtra("KEY_WORKSPEC_ID"), false, 25));
            b8eVar.e(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            b8eVar.e(intent);
            return 3;
        }
        if (!"ACTION_CANCEL_WORK".equals(action)) {
            if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            }
            a24.B().P(str2, "Stopping foreground service");
            a8e a8eVar = b8eVar.x0;
            if (a8eVar == null) {
                return 3;
            }
            SystemForegroundService systemForegroundService = (SystemForegroundService) a8eVar;
            systemForegroundService.c = true;
            a24.B().t(str, "All commands completed.");
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf();
            return 3;
        }
        a24.B().P(str2, "Stopping foreground work for " + intent);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return 3;
        }
        UUID uuidFromString = UUID.fromString(stringExtra);
        itf itfVar = b8eVar.a;
        itfVar.getClass();
        itfVar.d.c(new sv1(itfVar, uuidFromString));
        return 3;
    }
}
