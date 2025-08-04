package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class qb6 implements rmc, usf, p15 {
    public static final String y0 = a24.e0("GreedyScheduler");
    public final qd4 X;
    public boolean Y;
    public final Context a;
    public final itf b;
    public final ydc c;
    public Boolean x0;
    public final HashSet o = new HashSet();
    public final f2b w0 = new f2b(8);
    public final Object Z = new Object();

    public qb6(Context context, sa3 sa3Var, j8e j8eVar, itf itfVar) {
        this.a = context;
        this.b = itfVar;
        this.c = new ydc(j8eVar, this);
        this.X = new qd4(this, sa3Var.e);
    }

    @Override // defpackage.usf
    public final void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            btf btfVarO = vx3.o((ztf) it.next());
            a24.B().t(y0, "Constraints not met: Cancelling work ID " + btfVarO);
            nqd nqdVarK = this.w0.k(btfVarO);
            if (nqdVarK != null) {
                itf itfVar = this.b;
                itfVar.d.c(new uyd(itfVar, nqdVarK, false));
            }
        }
    }

    @Override // defpackage.p15
    public final void b(btf btfVar, boolean z) {
        this.w0.k(btfVar);
        synchronized (this.Z) {
            try {
                Iterator it = this.o.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ztf ztfVar = (ztf) it.next();
                    if (vx3.o(ztfVar).equals(btfVar)) {
                        a24.B().t(y0, "Stopping tracking for " + btfVar);
                        this.o.remove(ztfVar);
                        this.c.G(this.o);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.rmc
    public final boolean c() {
        return false;
    }

    @Override // defpackage.rmc
    public final void d(String str) {
        Runnable runnable;
        Boolean bool = this.x0;
        itf itfVar = this.b;
        if (bool == null) {
            sa3 sa3Var = itfVar.b;
            int i = o4b.a;
            this.x0 = Boolean.valueOf(hhd.f(rk.a.a(), this.a.getApplicationInfo().processName));
        }
        boolean zBooleanValue = this.x0.booleanValue();
        String str2 = y0;
        if (!zBooleanValue) {
            a24.B().P(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.Y) {
            itfVar.f.a(this);
            this.Y = true;
        }
        a24.B().t(str2, "Cancelling work ID " + str);
        qd4 qd4Var = this.X;
        if (qd4Var != null && (runnable = (Runnable) qd4Var.c.remove(str)) != null) {
            ((Handler) qd4Var.b.b).removeCallbacks(runnable);
        }
        Iterator it = this.w0.l(str).iterator();
        while (it.hasNext()) {
            itfVar.d.c(new uyd(itfVar, (nqd) it.next(), false));
        }
    }

    @Override // defpackage.rmc
    public final void e(ztf... ztfVarArr) {
        boolean zContainsKey;
        boolean zContainsKey2;
        boolean z = false;
        if (this.x0 == null) {
            sa3 sa3Var = this.b.b;
            int i = o4b.a;
            this.x0 = Boolean.valueOf(hhd.f(rk.a.a(), this.a.getApplicationInfo().processName));
        }
        if (!this.x0.booleanValue()) {
            a24.B().P(y0, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.Y) {
            this.b.f.a(this);
            this.Y = true;
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (ztf ztfVar : ztfVarArr) {
            btf btfVarO = vx3.o(ztfVar);
            f2b f2bVar = this.w0;
            synchronized (f2bVar.b) {
                zContainsKey = ((LinkedHashMap) f2bVar.c).containsKey(btfVarO);
            }
            if (!zContainsKey) {
                long jA = ztfVar.a();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (ztfVar.b != ctf.a) {
                    continue;
                } else if (jCurrentTimeMillis < jA) {
                    qd4 qd4Var = this.X;
                    if (qd4Var != null) {
                        HashMap map = qd4Var.c;
                        Runnable runnable = (Runnable) map.remove(ztfVar.a);
                        gvf gvfVar = qd4Var.b;
                        if (runnable != null) {
                            ((Handler) gvfVar.b).removeCallbacks(runnable);
                        }
                        p36 p36Var = new p36(qd4Var, ztfVar, z, 5);
                        map.put(ztfVar.a, p36Var);
                        ((Handler) gvfVar.b).postDelayed(p36Var, ztfVar.a() - System.currentTimeMillis());
                    }
                } else if (ztfVar.c()) {
                    if (ztfVar.j.c) {
                        a24.B().t(y0, "Ignoring " + ztfVar + ". Requires device idle.");
                    } else if (!r7.h.isEmpty()) {
                        a24.B().t(y0, "Ignoring " + ztfVar + ". Requires ContentUri triggers.");
                    } else {
                        hashSet.add(ztfVar);
                        hashSet2.add(ztfVar.a);
                    }
                } else {
                    f2b f2bVar2 = this.w0;
                    btf btfVarO2 = vx3.o(ztfVar);
                    synchronized (f2bVar2.b) {
                        zContainsKey2 = ((LinkedHashMap) f2bVar2.c).containsKey(btfVarO2);
                    }
                    if (!zContainsKey2) {
                        a24.B().t(y0, "Starting work for " + ztfVar.a);
                        this.b.h(this.w0.m(vx3.o(ztfVar)), null);
                    }
                }
            }
        }
        synchronized (this.Z) {
            try {
                if (!hashSet.isEmpty()) {
                    a24.B().t(y0, "Starting tracking for " + TextUtils.join(",", hashSet2));
                    this.o.addAll(hashSet);
                    this.c.G(this.o);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.usf
    public final void f(List list) {
        boolean zContainsKey;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            btf btfVarO = vx3.o((ztf) it.next());
            f2b f2bVar = this.w0;
            synchronized (f2bVar.b) {
                zContainsKey = ((LinkedHashMap) f2bVar.c).containsKey(btfVarO);
            }
            if (!zContainsKey) {
                a24.B().t(y0, "Constraints met: Scheduling work ID " + btfVarO);
                this.b.h(f2bVar.m(btfVarO), null);
            }
        }
    }
}
