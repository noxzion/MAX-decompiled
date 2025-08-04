package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class oo3 {
    public final tt0 a;
    public final qmc b;
    public final di3 c;
    public final kn3 d;
    public final gsc e;
    public final qmc h;
    public final ajb i;
    public volatile List f = Collections.emptyList();
    public volatile List g = Collections.emptyList();
    public final HashSet j = new HashSet();
    public volatile String k = "";
    public final AtomicBoolean l = new AtomicBoolean(false);
    public final AtomicBoolean m = new AtomicBoolean(false);
    public final AtomicBoolean n = new AtomicBoolean(true);

    public oo3(g15 g15Var, tt0 tt0Var, qmc qmcVar, qmc qmcVar2, di3 di3Var, kn3 kn3Var, gsc gscVar) {
        this.a = tt0Var;
        this.b = qmcVar;
        this.c = di3Var;
        this.d = kn3Var;
        this.e = gscVar;
        this.h = qmcVar2;
        ajb ajbVar = new ajb();
        this.i = ajbVar;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        qmc qmcVarA = cnc.a();
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(qmcVarA, "scheduler is null");
        new kv9(ajbVar, 1L, timeUnit, qmcVarA, false).n(qmcVar2).a(new c97(new zx1(22, this), new zx1(23, g15Var), z3d.i));
        a();
    }

    public final void a() {
        if (this.l.get()) {
            this.i.c(0);
            return;
        }
        String str = this.k;
        if (!r1g.c(this.k, str)) {
            this.n.set(true);
        }
        this.k = str;
        tic.a(new f5(5, this), this.h, null, new no3(0), null);
        this.l.set(true);
    }

    public final void b() {
        udd.q("oo3", "updateDataWorker: start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.c.b();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        List listK = this.c.k();
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        if (r1g.p(this.k)) {
            kn3 kn3Var = this.d;
            kn3Var.getClass();
            Collections.sort(listK, new i63(2, kn3Var));
            udd.p("oo3", "updateDataWorker: update %d contacts. fetchTime=%dms, sortTime=%dms", Integer.valueOf(listK.size()), Long.valueOf(jCurrentTimeMillis4 - jCurrentTimeMillis3), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis4));
            this.f = listK;
        } else if (this.n.compareAndSet(true, false)) {
            String str = this.k;
            gsc gscVar = this.e;
            if (!r1g.p(str)) {
                if ((listK instanceof Collection) && listK.isEmpty()) {
                    listK = Collections.emptyList();
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listK) {
                        try {
                            if (gscVar.g((tf3) obj, str)) {
                                arrayList.add(obj);
                            }
                        } catch (Throwable th) {
                            throw new RuntimeException(th);
                        }
                    }
                    listK = arrayList;
                }
            }
            this.d.b(listK);
            this.g = listK;
        }
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        udd.p("oo3", "updateDataWorker: done. awaitLoading=%dms, update=%dms, total=%dms", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis5 - jCurrentTimeMillis2), Long.valueOf(jCurrentTimeMillis5 - jCurrentTimeMillis));
        this.m.set(true);
        this.b.b(new ds1(17, this));
    }

    @a1e
    public void onEvent(to7 to7Var) {
        a();
    }

    @a1e
    public void onEvent(lp3 lp3Var) {
        this.n.set(true);
        a();
    }

    @a1e
    public void onEvent(fve fveVar) {
        a();
    }
}
