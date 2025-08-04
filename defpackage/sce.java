package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sce {
    public final qbe a;

    public sce(qbe qbeVar) {
        this.a = qbeVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long a(qbe qbeVar, rce rceVar) {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "sce", "execute " + rceVar, null);
        }
        if (!rceVar.b) {
            ol olVar = rceVar.a;
            return ((ybe) qbeVar).b(olVar, (qce) olVar, rceVar.c);
        }
        final ol olVar2 = rceVar.a;
        final long j = rceVar.d;
        final int i = rceVar.e;
        final ybe ybeVar = (ybe) qbeVar;
        ybeVar.getClass();
        if (!(olVar2 instanceof tna)) {
            throw new IllegalArgumentException("task must be instance of PersistableTask");
        }
        ((x4a) ybeVar.y0.getValue()).b().execute(new Runnable() { // from class: sbe
            @Override // java.lang.Runnable
            public final void run() {
                ybe ybeVar2 = ybeVar;
                ybeVar2.getClass();
                udd.n(ybe.F0, "persistable task execution started, force connection");
                ((j2b) ((g2b) ybeVar2.Y.getValue())).a.w(true);
                ((jee) ybeVar2.X.getValue()).g((tna) olVar2, j, i);
                o1d.y((luf) ybeVar2.z0.getValue());
                ((gee) ybeVar2.A0.getValue()).a();
            }
        });
        return olVar2.a;
    }

    public static long b(sce sceVar, ol olVar) {
        sceVar.getClass();
        return a(sceVar.a, new rce(olVar, false, false, 0L, 0));
    }

    public static /* synthetic */ long d(sce sceVar, ol olVar, boolean z, int i, int i2) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return sceVar.c(olVar, z, 0L, i);
    }

    public final long c(ol olVar, boolean z, long j, int i) {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "sce", "executeAndSave " + olVar + ", " + z + ", " + j + ", " + i, null);
        }
        rce rceVar = new rce(olVar, true, z, j, i);
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.X, "sce", "tamService != null, execute task " + rceVar + " ", null);
        }
        return a(this.a, rceVar);
    }

    public final Object e(ibe ibeVar, Continuation continuation) {
        zv1 zv1Var = new zv1(1, urd.y(continuation));
        zv1Var.n();
        wbe wbeVar = new wbe(1, zv1Var);
        ybe ybeVar = (ybe) this.a;
        t97 t97Var = ybeVar.B0;
        ((dce) t97Var.getValue()).f(false);
        vbe vbeVar = new vbe(wbeVar);
        dce dceVar = (dce) t97Var.getValue();
        long jD = ybeVar.d(ibeVar);
        u1d u1dVar = (u1d) dceVar.Z.get();
        if (u1dVar != null && !dceVar.e(ibeVar, vbeVar)) {
            u1dVar.g(ibeVar, false, jD, vbeVar);
        }
        return zv1Var.m();
    }
}
