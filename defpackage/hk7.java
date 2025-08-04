package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class hk7 implements pf4 {
    public final mge a;
    public final s16 b;
    public final u16 c;
    public final int d;
    public final u16 e;
    public final long f;
    public final grd g;
    public final t0c h;

    public hk7(mge mgeVar, s16 s16Var, u16 u16Var, int i, int i2) {
        i = (i2 & 8) != 0 ? 0 : i;
        this.a = mgeVar;
        this.b = s16Var;
        this.c = u16Var;
        this.d = i;
        this.e = null;
        this.f = du0.a.incrementAndGet();
        grd grdVarA = hrd.a(e());
        this.g = grdVarA;
        this.h = new t0c(grdVarA);
    }

    @Override // defpackage.pf4
    public final zqd c() {
        return this.h;
    }

    @Override // defpackage.pf4
    public final void d(z14 z14Var) {
        if (z14Var.a == this.f) {
            s16 s16Var = this.b;
            this.c.invoke(Boolean.valueOf(!((Boolean) s16Var.invoke()).booleanValue()));
            this.g.m(null, e());
            u16 u16Var = this.e;
            if (u16Var != null) {
                u16Var.invoke(s16Var.invoke());
            }
        }
    }

    public final List e() {
        y14 y14Var = new y14(((Boolean) this.b.invoke()).booleanValue());
        return Collections.singletonList(new z14(this.f, this.a, this.d, null, y14Var, 8));
    }
}
