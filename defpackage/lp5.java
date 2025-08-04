package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class lp5 {
    public final String a;
    public final tr2 b;
    public final v72 c;
    public final grd d;
    public final ik5 e;
    public final AtomicInteger f;
    public final grd g;
    public final String h;

    public lp5(String str, tr2 tr2Var, v72 v72Var, tt0 tt0Var, ju3 ju3Var) {
        this.a = str;
        this.b = tr2Var;
        this.c = v72Var;
        grd grdVarA = hrd.a(null);
        this.d = grdVarA;
        this.e = new ik5(new t0c(grdVarA), 2);
        ContextScope contextScopeA = n1g.a(ju3Var);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.f = atomicInteger;
        grd grdVarA2 = hrd.a(Integer.valueOf(atomicInteger.get()));
        this.g = grdVarA2;
        this.h = rf0.h("FolderCountersDataSource-", str);
        tt0Var.d(this);
        kf4 kf4Var = new kf4(new pj5[]{((b92) v72Var).g(), grdVarA2}, 1);
        int i = zp4.o;
        ez3.N(new ck5(vx3.M(kf4Var, mt0.P(1000, eq4.MILLISECONDS)), new jp5(this, null), 5), contextScopeA);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.lp5 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp5.a(lp5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b() {
        this.g.m(null, Integer.valueOf(this.f.incrementAndGet()));
    }

    @a1e
    public final void onEvent(mw2 mw2Var) {
        b();
    }

    @a1e
    public final void onEvent(gv6 gv6Var) {
        b();
    }

    @a1e
    public final void onEvent(to7 to7Var) {
        b();
    }
}
