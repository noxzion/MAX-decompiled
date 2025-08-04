package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class w7e implements p15 {
    public static final String y0 = a24.e0("SystemAlarmDispatcher");
    public final itf X;
    public final u33 Y;
    public final ArrayList Z;
    public final Context a;
    public final bee b;
    public final guf c;
    public final t4b o;
    public Intent w0;
    public v7e x0;

    public w7e(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.Y = new u33(applicationContext, new f2b(8));
        itf itfVarD = itf.d(context);
        this.X = itfVarD;
        this.c = new guf(itfVarD.b.e);
        t4b t4bVar = itfVarD.f;
        this.o = t4bVar;
        this.b = itfVarD.d;
        t4bVar.a(this);
        this.Z = new ArrayList();
        this.w0 = null;
    }

    public static void c() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public final void a(Intent intent, int i) {
        a24 a24VarB = a24.B();
        String str = y0;
        a24VarB.t(str, "Adding command " + intent + " (" + i + ")");
        c();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            a24.B().k0(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            c();
            synchronized (this.Z) {
                try {
                    Iterator it = this.Z.iterator();
                    while (it.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                            return;
                        }
                    }
                } finally {
                }
            }
        }
        intent.putExtra("KEY_START_ID", i);
        synchronized (this.Z) {
            try {
                boolean z = !this.Z.isEmpty();
                this.Z.add(intent);
                if (!z) {
                    d();
                }
            } finally {
            }
        }
    }

    @Override // defpackage.p15
    public final void b(btf btfVar, boolean z) {
        m30 m30Var = (m30) ((duf) this.b).c;
        String str = u33.X;
        Intent intent = new Intent(this.a, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        u33.d(intent, btfVar);
        m30Var.execute(new fo(this, intent, 0, 4));
    }

    public final void d() {
        c();
        PowerManager.WakeLock wakeLockA = lef.a(this.a, "ProcessCommand");
        try {
            wakeLockA.acquire();
            this.X.d.c(new u7e(this, 0));
        } finally {
            wakeLockA.release();
        }
    }
}
