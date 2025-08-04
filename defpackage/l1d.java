package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final class l1d extends c0d {
    public final long b;
    public final long c;

    public l1d(p7 p7Var) {
        this.b = p7Var.b;
        this.c = p7Var.c;
    }

    @Override // defpackage.c0d
    public final void x() {
        long jD;
        String name = l1d.class.getName();
        long j = this.b;
        Long lValueOf = Long.valueOf(j);
        long j2 = this.c;
        udd.p(name, "process, chatId = %d, botId = %d, suspend = %b", lValueOf, Long.valueOf(j2), Boolean.TRUE);
        if (d().B(j) == null) {
            return;
        }
        t52 t52VarD = d();
        t52VarD.getClass();
        t52VarD.h(j, false, new cz0(true, 1));
        d().p(j);
        gy9 gy9Var = (gy9) a();
        long j3 = this.b;
        if (gy9Var.o(j3)) {
            jD = sce.d(gy9Var.A(), new d5e(((j2b) gy9Var.z()).a.n(), j3, true, this.c), false, 0, 12);
        } else {
            jD = 0;
        }
        t().c(new mw2(Collections.singletonList(Long.valueOf(j)), true, false, null, null, 124));
        t().c(new lp3(jD, Collections.singletonList(Long.valueOf(j2))));
        t().c(new e5e(j));
    }
}
