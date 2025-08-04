package defpackage;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.http.HttpStatus;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class dce implements dd3, e3d {
    public static final short[] y0;
    public final t97 X;
    public final t97 Y;
    public final AtomicReference Z;
    public final h2d a;
    public final Executor b;
    public final t97 c;
    public final t97 o;
    public final AtomicLong w0;
    public final String x0;

    static {
        jk9 jk9Var = dfa.c;
        jk9 jk9Var2 = dfa.c;
        jk9 jk9Var3 = dfa.c;
        jk9 jk9Var4 = dfa.c;
        y0 = new short[]{1, 5, 6, 89};
    }

    public dce(h2d h2dVar, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, f3d f3dVar, ExecutorService executorService) {
        this.a = h2dVar;
        this.b = executorService;
        this.c = t97Var;
        this.o = t97Var2;
        this.X = t97Var3;
        this.Y = t97Var4;
        AtomicReference atomicReference = new AtomicReference(null);
        this.Z = atomicReference;
        this.w0 = new AtomicLong(0L);
        this.x0 = "SessionController";
        ((h3d) f3dVar).a(this);
        ((ad3) t97Var4.getValue()).a().c(this);
        atomicReference.set(g());
    }

    public static u1d d(dce dceVar, u1d u1dVar) {
        u1d u1dVar2;
        kb5 kb5Var = ((j2b) ((g2b) dceVar.c.getValue())).e;
        kb5Var.getClass();
        if (!kb5Var.m(PmsKey.f86newsessionlogic, false) || u1dVar == null || !u1dVar.k.get()) {
            return u1dVar;
        }
        String str = dceVar.x0;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.Z, str, "old_session=" + u1dVar + " in connect process", null);
        }
        String str2 = u1dVar.a;
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.X, str2, "fork, " + u1dVar, null);
        }
        if (u1dVar.l.compareAndSet(false, true)) {
            zz2 zz2Var = u1dVar.m;
            k3d k3dVar = u1dVar.C;
            ypc ypcVar = u1dVar.n;
            wl9 wl9Var = u1dVar.t;
            kd3 kd3Var = u1dVar.s;
            yz9 yz9Var = u1dVar.o;
            i0a i0aVar = u1dVar.B;
            int i = u1dVar.z;
            sf8 sf8Var = new sf8(zz2Var, k3dVar, ypcVar, wl9Var, kd3Var, yz9Var, i0aVar);
            sf8Var.a = i;
            sf8Var.i = u1dVar;
            u1dVar2 = new u1d(sf8Var);
            u1dVar.x.a();
        } else {
            udd.s(u1dVar.a, "failed to fork " + u1dVar + " because has ALREADY been marked for destroy", null);
            u1dVar2 = null;
        }
        if (u1dVar2 == null) {
            String str3 = dceVar.x0;
            fn6 fn6Var3 = udd.e;
            if (fn6Var3 == null || !fn6Var3.c()) {
                return u1dVar;
            }
            fn6Var3.d(tn7.Z, str3, "seems new session creation was already scheduled", null);
            return u1dVar;
        }
        String str4 = dceVar.x0;
        fn6 fn6Var4 = udd.e;
        if (fn6Var4 != null && fn6Var4.c()) {
            fn6Var4.d(tn7.X, str4, "new_session=" + u1dVar2 + " was created, old_session=" + u1dVar, null);
        }
        dceVar.b.execute(new zbe(u1dVar, 1, dceVar));
        return u1dVar2;
    }

    @Override // defpackage.dd3
    public final void a() {
        f(false);
    }

    @Override // defpackage.dd3
    public final void b() {
        u1d u1dVar;
        udd.q(this.x0, "onConnectionTypeChange");
        AtomicReference atomicReference = this.Z;
        u1d u1dVar2 = (u1d) atomicReference.get();
        if (u1dVar2 == null) {
            return;
        }
        t97 t97Var = this.Y;
        if (!((ad3) t97Var.getValue()).a().f()) {
            u1dVar2.n(false);
            u1dVar2.f(true, false);
        } else if (((ad3) t97Var.getValue()).f() && (u1dVar = (u1d) atomicReference.updateAndGet(new cce(this, 1))) != null) {
            u1dVar.n(true);
        }
    }

    @Override // defpackage.e3d
    public final void c(int i) {
        AtomicReference atomicReference = this.Z;
        String str = this.x0;
        if (i == 0) {
            udd.T(str, "onNoNet", new Object[0]);
            u1d u1dVar = (u1d) atomicReference.get();
            if (u1dVar != null) {
                j(u1dVar);
                return;
            }
            return;
        }
        if (i == 1) {
            udd.q(str, "onDisconnected");
            u1d u1dVar2 = (u1d) atomicReference.get();
            if (u1dVar2 == null) {
                udd.T(str, "onDisconnected, has NO active session!", new Object[0]);
                return;
            } else {
                j(u1dVar2);
                return;
            }
        }
        if (i == 2) {
            udd.q(str, "onConnected");
        } else if (i == 3) {
            udd.q(str, "onLoggedIn");
        } else {
            throw new IllegalStateException(("Unknown session state=" + i).toString());
        }
    }

    public final boolean e(ibe ibeVar, iae iaeVar) {
        if (!((zy9) this.o.getValue()).e()) {
            return false;
        }
        short sN = ibeVar.N();
        short[] sArr = y0;
        if (Arrays.binarySearch(sArr, 0, sArr.length, sN) >= 0) {
            return false;
        }
        iaeVar.d(new uae("session.forbidden.opcode.in.external.auth", "forbidden opcode in external authorization", null));
        return true;
    }

    public final void f(boolean z) {
        if (!z) {
            t97 t97Var = this.Y;
            if (!((ad3) t97Var.getValue()).a().f() || !((ad3) t97Var.getValue()).f()) {
                return;
            }
        }
        u1d u1dVar = (u1d) this.Z.updateAndGet(new cce(this, 1));
        if (u1dVar != null) {
            u1dVar.n(true);
        }
    }

    public final u1d g() {
        h2d h2dVar = this.a;
        k3d k3dVar = (k3d) ((r7e) h2dVar.Z).getValue();
        ypc ypcVar = (ypc) ((t97) h2dVar.o).getValue();
        wl9 wl9Var = (wl9) ((t97) h2dVar.c).getValue();
        kd3 kd3Var = (kd3) ((t97) h2dVar.b).getValue();
        yz9 yz9Var = (yz9) ((t97) h2dVar.X).getValue();
        i0a i0aVar = (i0a) ((t97) h2dVar.Y).getValue();
        yzc yzcVar = ((j2b) ((g2b) this.c.getValue())).b;
        yzcVar.getClass();
        int iO = (int) yzcVar.o(PmsKey.f105sendqueuesize, 30);
        sf8 sf8Var = new sf8((g2d) h2dVar.a, k3dVar, ypcVar, wl9Var, kd3Var, yz9Var, i0aVar);
        sf8Var.a = iO;
        sf8Var.i = null;
        return new u1d(sf8Var);
    }

    public final void h() {
        int size;
        u1d u1dVar = (u1d) this.Z.get();
        if (u1dVar == null) {
            return;
        }
        yzc yzcVar = ((j2b) ((g2b) this.c.getValue())).b;
        yzcVar.getClass();
        int iO = (int) yzcVar.o(PmsKey.f27disconnecttimeout, HttpStatus.SC_MULTIPLE_CHOICES);
        if (iO <= 0 || !((zy9) this.o.getValue()).d() || ((rf4) this.X.getValue()).d() || ((rf4) this.X.getValue()).c()) {
            return;
        }
        long j = this.w0.get();
        int i = zp4.o;
        ((rf4) this.X.getValue()).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        eq4 eq4Var = eq4.MILLISECONDS;
        boolean z = zp4.c(zp4.g(mt0.Q(jElapsedRealtime, eq4Var), mt0.Q(j, eq4Var)), mt0.P(iO, eq4Var)) > 0;
        if (j <= 0 || !z) {
            return;
        }
        synchronized (u1dVar.w) {
            size = u1dVar.v.size();
        }
        if (size != 0) {
            return;
        }
        udd.q(this.x0, "disconnectIfNeeded: timeout expired, disconnect");
        u1dVar.n(false);
        u1dVar.f(true, false);
    }

    public final void i() {
        this.Z.getAndUpdate(new cce(this, 0));
    }

    public final void j(u1d u1dVar) {
        String str = this.x0;
        udd.q(str, "updateSession");
        t97 t97Var = this.Y;
        if (!((ad3) t97Var.getValue()).a().f()) {
            udd.T(str, "updateSession, seems there is NO net", new Object[0]);
            u1dVar.n(false);
        } else if (((ad3) t97Var.getValue()).f()) {
            u1dVar.n(true);
        } else {
            udd.T(str, "updateSession, connection is NOT permitted", new Object[0]);
            u1dVar.n(false);
        }
    }
}
