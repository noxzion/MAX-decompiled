package defpackage;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.os.Looper;
import android.os.SystemClock;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes.dex */
public final class kqe {
    public final Context a;
    public final iqe b;
    public final boolean c;
    public final boolean d;
    public final long e;
    public final qh7 f;
    public final ys g;
    public final gf6 h;
    public final k4f i;
    public final l13 j;
    public final vc9 k;
    public final Looper l;
    public final pv0 m;
    public final z7e n;
    public final h8e o;
    public final k2e p;
    public final m55 q;
    public oqe r;
    public ad9 s;
    public j93 t;
    public String u;
    public int v;
    public t79 w;

    static {
        g78.a("media3.transformer");
    }

    public kqe(Context context, iqe iqeVar, long j, qh7 qh7Var, gf6 gf6Var, qc4 qc4Var, m74 m74Var, lhd lhdVar, Looper looper) {
        pv0 pv0Var = pv0.o;
        z7e z7eVar = z7e.a;
        this.a = context;
        this.b = iqeVar;
        this.c = false;
        this.d = false;
        this.e = j;
        this.f = qh7Var;
        this.g = null;
        this.h = gf6Var;
        this.i = qc4Var;
        this.j = m74Var;
        this.k = lhdVar;
        this.l = looper;
        this.m = pv0Var;
        this.n = z7eVar;
        this.v = 0;
        this.o = z7eVar.a(looper, null);
        this.p = new k2e(this);
        m55 m55Var = new m55();
        m55Var.b();
        this.q = m55Var;
    }

    public static void a(kqe kqeVar) {
        kqeVar.v = 0;
        j93 j93Var = kqeVar.t;
        j93Var.getClass();
        String str = kqeVar.u;
        str.getClass();
        kqeVar.f(j93Var, new ad9(str, kqeVar.k, kqeVar.p, 0, false, null, kqeVar.e), kqeVar.p, 0L);
    }

    public static void b(kqe kqeVar) {
        kqeVar.getClass();
        xle xleVar = new xle(1, kqeVar);
        qh7 qh7Var = kqeVar.f;
        qh7Var.c(-1, xleVar);
        qh7Var.b();
        kqeVar.v = 0;
    }

    public final void c() {
        g();
        oqe oqeVar = this.r;
        if (oqeVar == null) {
            return;
        }
        try {
            if (!oqeVar.z) {
                oqeVar.g();
                oqeVar.j.b(null, 4, 1, 0).b();
                oqeVar.g.getClass();
                oqeVar.p.b();
                oqeVar.p.c();
                RuntimeException runtimeException = oqeVar.w;
                if (runtimeException != null) {
                    throw runtimeException;
                }
            }
        } finally {
            this.r = null;
        }
    }

    public final int d(ii5 ii5Var) {
        int iE;
        int iE2;
        g();
        int i = this.v;
        if (i == 1 || i == 2 || i == 3 || i == 4) {
            return 3;
        }
        if (!(i == 5 || i == 6)) {
            oqe oqeVar = this.r;
            if (oqeVar == null) {
                return 0;
            }
            return oqeVar.e(ii5Var);
        }
        if (this.w != null) {
            j93 j93Var = this.t;
            oyb.g(j93Var);
            long j = ((gs4) ((hs4) j93Var.a.get(0)).a.get(0)).a.e.b;
            t79 t79Var = this.w;
            float f = (t79Var.b - j) / t79Var.a;
            if (this.v == 5) {
                oqe oqeVar2 = this.r;
                if (oqeVar2 != null && (iE2 = oqeVar2.e(ii5Var)) != 0 && iE2 != 1) {
                    if (iE2 != 2) {
                        if (iE2 == 3) {
                            return 3;
                        }
                        throw new IllegalStateException();
                    }
                    ii5Var.b = Math.round(ii5Var.b * f);
                }
            } else {
                float f2 = 100.0f * f;
                oqe oqeVar3 = this.r;
                if (oqeVar3 == null || (iE = oqeVar3.e(ii5Var)) == 0 || iE == 1) {
                    ii5Var.b = Math.round(f2);
                } else {
                    if (iE != 2) {
                        if (iE == 3) {
                            return 3;
                        }
                        throw new IllegalStateException();
                    }
                    ii5Var.b = Math.round(((1.0f - f) * ii5Var.b) + f2);
                }
            }
            return 2;
        }
        return 1;
    }

    public final void e(j93 j93Var, String str) {
        g();
        this.t = j93Var;
        this.u = str;
        this.q.b();
        if (this.c) {
            j93 j93Var2 = this.t;
            oyb.g(j93Var2);
            if (j93Var2.a.size() <= 1 && ((hs4) this.t.a.get(0)).a.size() <= 1) {
                this.v = 5;
                j93 j93Var3 = this.t;
                oyb.g(j93Var3);
                gs4 gs4Var = (gs4) ((hs4) j93Var3.a.get(0)).a.get(0);
                l68 l68Var = gs4Var.a;
                v58 v58Var = l68Var.e;
                long j = v58Var.b;
                a68 a68Var = l68Var.b;
                oyb.g(a68Var);
                a4d a4dVarA = udd.A(this.a, j, a68Var.a.toString());
                tx txVar = new tx(this, v58Var.d, j, gs4Var);
                h8e h8eVar = this.o;
                Objects.requireNonNull(h8eVar);
                swb.a(a4dVarA, txVar, new c93(h8eVar, 1));
                return;
            }
        }
        f(j93Var, new ad9(str, this.k, this.p, 0, this.d, null, this.e), this.p, 0L);
    }

    public final void f(j93 j93Var, ad9 ad9Var, k2e k2eVar, long j) {
        BitmapFactory.Options options;
        rh7 j69Var;
        oyb.j("There is already an export in progress.", this.r == null);
        iqe iqeVarA = this.b;
        if (j93Var.g != 0) {
            wx wxVarA = iqeVarA.a();
            wxVarA.b = j93Var.g;
            iqeVarA = wxVarA.a();
        }
        iqe iqeVar = iqeVarA;
        s39 s39Var = new s39(j93Var, this.f, this.o, iqeVar);
        ys ysVar = this.g;
        ys ysVar2 = ysVar;
        if (ysVar == null) {
            Context context = this.a;
            Context applicationContext = context.getApplicationContext();
            hs1 hs1Var = new hs1();
            pv0 pv0Var = pv0.Z;
            i6g i6gVar = new i6g();
            i6gVar.a = applicationContext;
            i6gVar.c = hs1Var;
            i6gVar.b = -2000;
            i6gVar.o = pv0Var;
            z7e z7eVar = this.n;
            pb5 pb5Var = new pb5();
            pb5Var.a = context.getApplicationContext();
            pb5Var.b = i6gVar;
            pb5Var.c = z7eVar;
            if (oze.a >= 26) {
                options = new BitmapFactory.Options();
                options.inPreferredColorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            } else {
                options = null;
            }
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            if (executorServiceNewSingleThreadExecutor instanceof rh7) {
                j69Var = (rh7) executorServiceNewSingleThreadExecutor;
            } else {
                j69Var = executorServiceNewSingleThreadExecutor instanceof ScheduledExecutorService ? new j69((ScheduledExecutorService) executorServiceNewSingleThreadExecutor) : new g69(executorServiceNewSingleThreadExecutor);
            }
            pb5Var.o = new sz3(j69Var, new f64(context), options);
            ysVar2 = pb5Var;
        }
        ys ysVar3 = ysVar2;
        LinkedHashMap linkedHashMap = b24.a;
        synchronized (b24.class) {
            b24.a.clear();
            SystemClock.elapsedRealtime();
        }
        oqe oqeVar = new oqe(this.a, j93Var, iqeVar, ysVar3, this.h, this.i, this.j, ad9Var, k2eVar, s39Var, this.o, this.m, this.n, j);
        this.r = oqeVar;
        oqeVar.g();
        oqeVar.j.f(1);
        synchronized (oqeVar.r) {
            oqeVar.x = 1;
            oqeVar.y = 0;
        }
    }

    public final void g() {
        if (Looper.myLooper() != this.l) {
            throw new IllegalStateException("Transformer is accessed on the wrong thread.");
        }
    }
}
