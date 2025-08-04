package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class kd4 implements usf, euf {
    public static final String B0 = a24.e0("DelayMetCommandHandler");
    public final nqd A0;
    public final ydc X;
    public final Object Y;
    public int Z;
    public final Context a;
    public final int b;
    public final btf c;
    public final w7e o;
    public final qm w0;
    public final m30 x0;
    public PowerManager.WakeLock y0;
    public boolean z0;

    public kd4(Context context, int i, w7e w7eVar, nqd nqdVar) {
        this.a = context;
        this.b = i;
        this.o = w7eVar;
        this.c = nqdVar.a;
        this.A0 = nqdVar;
        j8e j8eVar = w7eVar.X.j;
        duf dufVar = (duf) w7eVar.b;
        this.w0 = (qm) dufVar.a;
        this.x0 = (m30) dufVar.c;
        this.X = new ydc(j8eVar, this);
        this.z0 = false;
        this.Z = 0;
        this.Y = new Object();
    }

    public static void b(kd4 kd4Var) {
        btf btfVar = kd4Var.c;
        String str = btfVar.a;
        int i = kd4Var.Z;
        String str2 = B0;
        if (i >= 2) {
            a24.B().t(str2, "Already stopped work for " + str);
            return;
        }
        kd4Var.Z = 2;
        a24.B().t(str2, "Stopping work for WorkSpec " + str);
        Context context = kd4Var.a;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        u33.d(intent, btfVar);
        w7e w7eVar = kd4Var.o;
        int i2 = kd4Var.b;
        fo foVar = new fo(w7eVar, intent, i2, 4);
        m30 m30Var = kd4Var.x0;
        m30Var.execute(foVar);
        if (!w7eVar.o.d(btfVar.a)) {
            a24.B().t(str2, "Processor does not have WorkSpec " + str + ". No need to reschedule");
            return;
        }
        a24.B().t(str2, "WorkSpec " + str + " needs to be rescheduled");
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        u33.d(intent2, btfVar);
        m30Var.execute(new fo(w7eVar, intent2, i2, 4));
    }

    @Override // defpackage.usf
    public final void a(List list) {
        this.w0.execute(new jd4(this, 0));
    }

    public final void c() {
        synchronized (this.Y) {
            try {
                this.X.H();
                this.o.c.a(this.c);
                PowerManager.WakeLock wakeLock = this.y0;
                if (wakeLock != null && wakeLock.isHeld()) {
                    a24.B().t(B0, "Releasing wakelock " + this.y0 + "for WorkSpec " + this.c);
                    this.y0.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        String str = this.c.a;
        this.y0 = lef.a(this.a, wn6.j(me4.n(str, " ("), this.b, ")"));
        a24 a24VarB = a24.B();
        String str2 = "Acquiring wakelock " + this.y0 + "for WorkSpec " + str;
        String str3 = B0;
        a24VarB.t(str3, str2);
        this.y0.acquire();
        ztf ztfVarL = this.o.X.c.y().l(str);
        if (ztfVarL == null) {
            this.w0.execute(new jd4(this, 0));
            return;
        }
        boolean zC = ztfVarL.c();
        this.z0 = zC;
        if (zC) {
            this.X.G(Collections.singletonList(ztfVarL));
            return;
        }
        a24.B().t(str3, "No constraints for " + str);
        f(Collections.singletonList(ztfVarL));
    }

    public final void e(boolean z) {
        a24 a24VarB = a24.B();
        StringBuilder sb = new StringBuilder("onExecuted ");
        btf btfVar = this.c;
        sb.append(btfVar);
        sb.append(", ");
        sb.append(z);
        a24VarB.t(B0, sb.toString());
        c();
        int i = this.b;
        w7e w7eVar = this.o;
        m30 m30Var = this.x0;
        Context context = this.a;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            u33.d(intent, btfVar);
            m30Var.execute(new fo(w7eVar, intent, i, 4));
        }
        if (this.z0) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            m30Var.execute(new fo(w7eVar, intent2, i, 4));
        }
    }

    @Override // defpackage.usf
    public final void f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (vx3.o((ztf) it.next()).equals(this.c)) {
                this.w0.execute(new jd4(this, 1));
                return;
            }
        }
    }
}
