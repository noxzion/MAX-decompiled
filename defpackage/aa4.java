package defpackage;

import android.net.TrafficStats;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class aa4 implements zz2 {
    public final it4 a;
    public final AtomicBoolean b = new AtomicBoolean();
    public final LinkedHashMap c;
    public final LinkedHashSet d;
    public final yd3 e;
    public final qmc f;
    public final und g;
    public volatile Iterator h;
    public volatile pib i;
    public final cd3 j;
    public rc3 k;

    public aa4(it4 it4Var, String str, String str2, und undVar, zl3 zl3Var, yd3 yd3Var, qmc qmcVar) {
        new AtomicBoolean();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashSet();
        this.k = new rc3(false);
        this.a = it4Var;
        this.e = yd3Var;
        this.f = qmcVar;
        this.g = undVar;
        this.j = new cd3(str, str2, true);
    }

    @Override // defpackage.zz2
    public final yd3 a() {
        return this.e;
    }

    @Override // defpackage.zz2
    public final void c(Socket socket) throws SocketException {
        if (socket != null) {
            TrafficStats.untagSocket(socket);
        }
    }

    @Override // defpackage.zz2
    public final void close() {
        udd.n("aa4", "close request");
        l(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008e A[Catch: all -> 0x0056, TRY_ENTER, TryCatch #1 {all -> 0x0056, blocks: (B:14:0x0043, B:16:0x0050, B:19:0x0059, B:21:0x0081, B:25:0x008e, B:26:0x0093, B:28:0x00a2, B:30:0x00a8, B:31:0x00ad, B:32:0x00d3), top: B:114:0x0043, outer: #3 }] */
    @Override // defpackage.zz2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.net.Socket connect() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 595
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa4.connect():java.net.Socket");
    }

    @Override // defpackage.zz2
    public final int d() {
        if (this.i != null) {
            return ((Number) this.i.f.d.getValue()).intValue();
        }
        return -1;
    }

    @Override // defpackage.zz2
    public final boolean e() {
        return true;
    }

    @Override // defpackage.zz2
    public final void g(boolean z) {
        this.b.set(z);
    }

    @Override // defpackage.zz2
    public final long h(int i) {
        return yg0.p(i, ((rf4) this.a.a).d());
    }

    @Override // defpackage.zz2
    public final String i() {
        return this.i != null ? this.i.f.a : "unresolved";
    }

    @Override // defpackage.zz2
    public final rc3 k() {
        return this.k;
    }

    public final void l(pib pibVar) {
        udd.q("aa4", "cancel tasks".concat(pibVar != null ? rf0.h(", except ", pibVar.f.toString()) : ""));
        synchronized (this.d) {
            try {
                for (Map.Entry entry : this.c.entrySet()) {
                    if (pibVar == null) {
                        ((Future) entry.getValue()).cancel(true);
                    } else if (!((cd3) entry.getKey()).equals(pibVar.f)) {
                        ((Future) entry.getValue()).cancel(true);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final pib m() {
        pib pibVar;
        pib pibVar2;
        Iterator it = this.c.values().iterator();
        while (true) {
            pibVar = null;
            if (!it.hasNext()) {
                break;
            }
            try {
                pibVar2 = (pib) ((Future) it.next()).get();
            } catch (CancellationException e) {
                udd.q("aa4", "skip cancelled task, error: " + e.toString());
            } catch (Exception e2) {
                udd.s("aa4", "execution error: " + e2.toString(), null);
                udd.q("aa4", "connection error");
            }
            if (pibVar2 != null && pibVar2.d != null) {
                pibVar = pibVar2;
                break;
            }
        }
        synchronized (this.d) {
            this.c.clear();
        }
        return pibVar;
    }

    public final void n(cd3 cd3Var, int i, int i2, TimeUnit timeUnit) {
        udd.p("aa4", "schedule connection: delay = %d host = %s", Integer.valueOf(i2), cd3Var.toString());
        pib pibVar = new pib(this.a, cd3Var, this.g, this.e, i);
        mv9 mv9Var = new mv9(1, new e44(this, 2, pibVar));
        qmc qmcVar = this.f;
        o73 o73Var = new o73(new mhd(mv9Var.m(qmcVar), new r34(2, this), 2), 4, new sz(this, 1, pibVar));
        zv9 zv9VarU = ms9.u(i2, timeUnit, qmcVar);
        k36 k36Var = new k36();
        Objects.requireNonNull(k36Var, "observer is null");
        try {
            zv9VarU.a(new khd(k36Var, o73Var));
            this.c.put(cd3Var, k36Var);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ek8.a0(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}
