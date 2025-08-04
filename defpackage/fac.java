package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class fac extends jac implements vy3 {
    public final luc Y;

    public fac(long j, vu5 vu5Var, List list, luc lucVar, ArrayList arrayList) {
        super(vu5Var, list, lucVar, arrayList);
        this.Y = lucVar;
    }

    @Override // defpackage.vy3
    public final boolean A() {
        return this.Y.j();
    }

    @Override // defpackage.vy3
    public final long C() {
        return this.Y.d;
    }

    @Override // defpackage.vy3
    public final long D(long j) {
        return this.Y.e(j);
    }

    @Override // defpackage.vy3
    public final long E(long j, long j2) {
        return this.Y.c(j, j2);
    }

    @Override // defpackage.jac
    public final String a() {
        return null;
    }

    @Override // defpackage.vy3
    public final long b(long j) {
        return this.Y.h(j);
    }

    @Override // defpackage.jac
    public final vy3 c() {
        return this;
    }

    @Override // defpackage.jac
    public final mxb d() {
        return null;
    }

    @Override // defpackage.vy3
    public final long j(long j, long j2) {
        return this.Y.f(j, j2);
    }

    @Override // defpackage.vy3
    public final long l(long j, long j2) {
        return this.Y.d(j, j2);
    }

    @Override // defpackage.vy3
    public final long n(long j, long j2) {
        luc lucVar = this.Y;
        if (lucVar.f != null) {
            return -9223372036854775807L;
        }
        long jC = lucVar.c(j, j2) + lucVar.d(j, j2);
        return (lucVar.f(jC, j) + lucVar.h(jC)) - lucVar.i;
    }

    @Override // defpackage.vy3
    public final mxb p(long j) {
        return this.Y.i(j, this);
    }

    @Override // defpackage.vy3
    public final long v(long j, long j2) {
        return this.Y.g(j, j2);
    }
}
