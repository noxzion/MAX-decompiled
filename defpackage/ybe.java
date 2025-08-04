package defpackage;

import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class ybe implements qbe {
    public static final String F0 = qbe.class.getName();
    public final t97 A0;
    public final t97 B0;
    public volatile r7e C0;
    public final r7e D0;
    public final t97 E0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public volatile CountDownLatch b;
    public final t97 w0;
    public final g15 x0;
    public final t97 y0;
    public final t97 z0;
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final AtomicLong c = new AtomicLong(0);
    public final CopyOnWriteArraySet o = new CopyOnWriteArraySet();

    public ybe(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, g15 g15Var, t97 t97Var5, t97 t97Var6, t97 t97Var7, bce bceVar, t97 t97Var8, f3d f3dVar, t97 t97Var9) {
        this.X = t97Var;
        this.Y = t97Var2;
        this.Z = t97Var3;
        this.w0 = t97Var4;
        this.x0 = g15Var;
        this.y0 = t97Var5;
        this.z0 = t97Var6;
        this.A0 = t97Var7;
        this.B0 = t97Var8;
        this.E0 = t97Var9;
        this.D0 = new r7e(new r9c(8, t97Var5));
        this.C0 = new r7e(new r9c(9, t97Var5));
        ((h3d) f3dVar).a(this);
        bceVar.o = this;
    }

    public static void a(ybe ybeVar, ol olVar) {
        ybeVar.getClass();
        String str = F0;
        String name = olVar.getClass().getName();
        long j = olVar.a;
        udd.p(str, "onTaskSuccess: %s, requestId: %s", name, Long.valueOf(j));
        boolean z = olVar instanceof go7;
        t97 t97Var = ybeVar.z0;
        t97 t97Var2 = ybeVar.B0;
        if (z) {
            dce dceVar = (dce) t97Var2.getValue();
            AtomicLong atomicLong = dceVar.w0;
            ((rf4) dceVar.X.getValue()).getClass();
            atomicLong.set(SystemClock.elapsedRealtime());
            o1d.y((luf) t97Var.getValue());
        }
        if (olVar instanceof tna) {
            ((jee) ybeVar.X.getValue()).d(j);
        }
        if (olVar instanceof d99) {
            o1d.y((luf) t97Var.getValue());
        }
        i03 i03Var = ((j2b) ((g2b) ybeVar.Y.getValue())).a;
        i03Var.getClass();
        if (i03Var.g.getBoolean("app.forceConnection", false) && olVar.s().V()) {
            udd.q(str, "onTaskSuccess: set force connection to false after success tam task");
            i03Var.w(false);
        }
        if (olVar.s().V()) {
            ((rf4) ybeVar.Z.getValue()).getClass();
            i03Var.k("app.lastSuccessfulRequestTime", Long.valueOf(SystemClock.elapsedRealtime()));
        }
        ((dce) t97Var2.getValue()).h();
    }

    public final long b(ol olVar, qce qceVar, boolean z) {
        udd.q(F0, "executeTask: " + olVar.getClass().getName() + " isRetry=" + z);
        ((dce) this.B0.getValue()).f(false);
        if (olVar instanceof ip7) {
            this.b = new CountDownLatch(1);
        }
        it4 it4Var = new it4();
        it4Var.c = this;
        it4Var.a = olVar;
        it4Var.b = qceVar;
        ((ExecutorService) this.D0.getValue()).execute(new g88(this, olVar, z, it4Var, qceVar));
        return olVar.a;
    }

    @Override // defpackage.e3d
    public final void c(int i) {
        if (i == 2) {
            i2d i2dVar = new i2d(((j2b) ((g2b) this.Y.getValue())).a.n(), 0);
            b(i2dVar, i2dVar, false);
        }
    }

    public final long d(ibe ibeVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        xbe xbeVar = (xbe) this.a.get(ibeVar.getClass().getName());
        if (xbeVar == null) {
            return jCurrentTimeMillis;
        }
        kxb.a.getClass();
        float fE = kxb.b.e() * 0.2f;
        return ibeVar.P().n(xbeVar.a, xbeVar.b, fE);
    }

    public final void e(boolean z) {
        u1d u1dVar;
        AtomicLong atomicLong = this.c;
        ((rf4) this.Z.getValue()).getClass();
        atomicLong.set(SystemClock.elapsedRealtime());
        if (z) {
            this.a.clear();
            t97 t97Var = this.B0;
            if (!t97Var.a() || (u1dVar = (u1d) ((dce) t97Var.getValue()).Z.get()) == null) {
                return;
            }
            u1dVar.i.set(0L);
            u1dVar.h.set(0);
            udd.q(u1dVar.a, "resetConnectionTimeout");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(ol olVar, uae uaeVar) {
        String str = F0;
        dae daeVar = uaeVar.X;
        String name = olVar.getClass().getName();
        long j = olVar.a;
        udd.u(str, daeVar, "onTaskFailed: %s, requestId: %s, error %s", name, Long.valueOf(j), uaeVar);
        String str2 = uaeVar.b;
        if ("proto.ver".equals(str2)) {
            udd.q(str, "got version error: mark current version as deprecated, close connection");
            u1d u1dVar = (u1d) ((dce) this.B0.getValue()).Z.get();
            if (u1dVar != null) {
                u1dVar.n(false);
            }
            ((tt0) this.w0.getValue()).c(new wt(5));
        }
        if (olVar instanceof tna) {
            ((jee) this.X.getValue()).c(j);
            if ("proto.payload".equals(str2)) {
                tna tnaVar = (tna) olVar;
                try {
                    tnaVar.f();
                } catch (Throwable th) {
                    ((r4a) this.x0).c(new HandledException("TaskRunnable: failed to execute onMaxFailCount method for task " + tnaVar.getId() + " type " + tnaVar.getType(), th), true);
                }
            }
            ((gee) this.A0.getValue()).a();
            o1d.y((luf) this.z0.getValue());
        }
        if (!(olVar instanceof ip7) || this.b == null) {
            return;
        }
        udd.n(str, "countDownSyncLogoutLatch");
        this.b.countDown();
    }
}
