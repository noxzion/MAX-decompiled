package defpackage;

import java.util.Collections;

/* loaded from: classes.dex */
public final class ehd implements pf4 {
    public final s16 a;
    public final long b;
    public final t0c c;

    public ehd(lge lgeVar, int i, jqc jqcVar) {
        this.a = jqcVar;
        long jIncrementAndGet = du0.a.incrementAndGet();
        this.b = jIncrementAndGet;
        this.c = new t0c(hrd.a(Collections.singletonList(new z14(jIncrementAndGet, lgeVar, i, null, w14.f, 8))));
    }

    @Override // defpackage.pf4
    public final zqd c() {
        return this.c;
    }

    @Override // defpackage.pf4
    public final void d(z14 z14Var) {
        if (z14Var.a == this.b) {
            this.a.invoke();
        }
    }
}
