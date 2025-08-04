package defpackage;

import android.content.Context;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class jc4 implements r96 {
    public final gvf a;
    public final q96 b;
    public final h96 c;
    public final lk9 d;
    public final w4g e;
    public final ew0 f;
    public boolean h;
    public z23 l;
    public EGLDisplay m;
    public EGLSurface n;
    public int o = -1;
    public final SparseArray g = new SparseArray();
    public final bq0 i = new bq0(false, 1);
    public final xx j = new xx(1);
    public final xx k = new xx(1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.concurrent.ExecutorService] */
    public jc4(Context context, h96 h96Var, lk9 lk9Var, ScheduledExecutorService scheduledExecutorService, gvf gvfVar, la9 la9Var) {
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadExecutor;
        this.a = gvfVar;
        this.b = la9Var;
        this.c = h96Var;
        this.d = lk9Var;
        this.e = new w4g(context, 6);
        int i = 0;
        boolean z = scheduledExecutorService == null;
        if (z) {
            int i2 = oze.a;
            scheduledExecutorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new v93(2, "Effect:DefaultVideoCompositor:GlThread"));
        } else {
            scheduledExecutorService.getClass();
            scheduledExecutorServiceNewSingleThreadExecutor = scheduledExecutorService;
        }
        ew0 ew0Var = new ew0(scheduledExecutorServiceNewSingleThreadExecutor, z, new r34(4, gvfVar));
        this.f = ew0Var;
        ew0Var.v(new ec4(this, i));
    }

    public final synchronized e8c a() {
        if (this.i.f() == 0) {
            po5 po5Var = ws6.b;
            return e8c.X;
        }
        for (int i = 0; i < this.g.size(); i++) {
            if (((ic4) this.g.valueAt(i)).a.isEmpty()) {
                po5 po5Var2 = ws6.b;
                return e8c.X;
            }
        }
        ts6 ts6Var = new ts6(4);
        hc4 hc4Var = (hc4) ((ic4) this.g.get(this.o)).a.element();
        ts6Var.a(hc4Var);
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            if (this.g.keyAt(i2) != this.o) {
                ic4 ic4Var = (ic4) this.g.valueAt(i2);
                if (ic4Var.a.size() == 1 && !ic4Var.b) {
                    po5 po5Var3 = ws6.b;
                    return e8c.X;
                }
                Iterator it = ic4Var.a.iterator();
                long j = Long.MAX_VALUE;
                hc4 hc4Var2 = null;
                while (it.hasNext()) {
                    hc4 hc4Var3 = (hc4) it.next();
                    long j2 = hc4Var3.c;
                    long jAbs = Math.abs(j2 - hc4Var.c);
                    if (jAbs < j) {
                        hc4Var2 = hc4Var3;
                        j = jAbs;
                    }
                    if (j2 > hc4Var.c || (!it.hasNext() && ic4Var.b)) {
                        hc4Var2.getClass();
                        ts6Var.a(hc4Var2);
                        break;
                    }
                }
            }
        }
        e8c e8cVarJ = ts6Var.j();
        if (e8cVarJ.o == this.g.size()) {
            return e8cVarJ;
        }
        return e8c.X;
    }

    public final synchronized void b() {
        try {
            e8c e8cVarA = a();
            if (e8cVarA.isEmpty()) {
                return;
            }
            hc4 hc4Var = (hc4) e8cVarA.get(this.o);
            ts6 ts6Var = new ts6();
            for (int i = 0; i < e8cVarA.size(); i++) {
                p96 p96Var = ((hc4) e8cVarA.get(i)).b;
                ts6Var.d(new gjd(p96Var.c, p96Var.d));
            }
            gjd gjdVarI = this.d.i(ts6Var.j());
            this.i.e(this.c, gjdVarI.b(), gjdVarI.a());
            p96 p96VarH = this.i.h();
            long j = hc4Var.c;
            this.j.e(j);
            this.e.q(e8cVarA, p96VarH);
            this.k.e(gt0.n());
            this.b.a(this, p96VarH, j);
            ic4 ic4Var = (ic4) this.g.get(this.o);
            f(ic4Var, 1);
            c();
            if (this.h && ic4Var.a.isEmpty()) {
                this.a.k();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        for (int i = 0; i < this.g.size(); i++) {
            if (this.g.keyAt(i) != this.o) {
                e((ic4) this.g.valueAt(i));
            }
        }
    }

    @Override // defpackage.r96
    public final void d(long j) {
        this.f.v(new fc4(this, j, 0));
    }

    public final synchronized void e(ic4 ic4Var) {
        int iF;
        ic4 ic4Var2 = (ic4) this.g.get(this.o);
        if (ic4Var2.a.isEmpty() && ic4Var2.b) {
            f(ic4Var, ic4Var.a.size());
            return;
        }
        hc4 hc4Var = (hc4) ic4Var2.a.peek();
        final long j = hc4Var != null ? hc4Var.c : -9223372036854775807L;
        ArrayDeque arrayDeque = ic4Var.a;
        u1b u1bVar = new u1b() { // from class: gc4
            @Override // defpackage.u1b
            public final boolean apply(Object obj) {
                return ((hc4) obj).c <= j;
            }
        };
        arrayDeque.getClass();
        Iterable t27Var = new t27(arrayDeque, u1bVar);
        if (t27Var instanceof Collection) {
            iF = ((Collection) t27Var).size();
        } else {
            Iterator it = t27Var.iterator();
            long j2 = 0;
            while (true) {
                p1 p1Var = (p1) it;
                if (!p1Var.hasNext()) {
                    break;
                }
                p1Var.next();
                j2++;
            }
            iF = xie.F(j2);
        }
        f(ic4Var, Math.max(iF - 1, 0));
    }

    public final synchronized void f(ic4 ic4Var, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            hc4 hc4Var = (hc4) ic4Var.a.remove();
            hc4Var.a.d(hc4Var.c);
        }
    }
}
