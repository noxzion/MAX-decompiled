package defpackage;

import android.os.Handler;

/* loaded from: classes.dex */
public final /* synthetic */ class jd4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ kd4 b;

    public /* synthetic */ jd4(kd4 kd4Var, int i) {
        this.a = i;
        this.b = kd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        kd4 kd4Var = this.b;
        switch (i) {
            case 0:
                kd4.b(kd4Var);
                return;
            default:
                if (kd4Var.Z != 0) {
                    a24.B().t(kd4.B0, "Already started work for " + kd4Var.c);
                    return;
                }
                kd4Var.Z = 1;
                a24.B().t(kd4.B0, "onAllConstraintsMet for " + kd4Var.c);
                if (!kd4Var.o.o.h(kd4Var.A0, null)) {
                    kd4Var.c();
                    return;
                }
                guf gufVar = kd4Var.o.c;
                btf btfVar = kd4Var.c;
                synchronized (gufVar.d) {
                    a24.B().t(guf.e, "Starting timer for " + btfVar);
                    gufVar.a(btfVar);
                    fuf fufVar = new fuf(gufVar, btfVar);
                    gufVar.b.put(btfVar, fufVar);
                    gufVar.c.put(btfVar, kd4Var);
                    ((Handler) gufVar.a.b).postDelayed(fufVar, 600000L);
                }
                return;
        }
    }
}
