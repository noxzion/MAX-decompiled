package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class pm8 implements g55 {
    public final g55 a;
    public final uoe b;

    public pm8(g55 g55Var, uoe uoeVar) {
        this.a = g55Var;
        this.b = uoeVar;
    }

    @Override // defpackage.g55
    public final uoe a() {
        return this.b;
    }

    @Override // defpackage.g55
    public final int b() {
        return this.a.b();
    }

    @Override // defpackage.g55
    public final void c(boolean z) {
        this.a.c(z);
    }

    @Override // defpackage.g55
    public final xu5 d(int i) {
        return this.b.d[this.a.f(i)];
    }

    @Override // defpackage.g55
    public final void e() {
        this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pm8)) {
            return false;
        }
        pm8 pm8Var = (pm8) obj;
        return this.a.equals(pm8Var.a) && this.b.equals(pm8Var.b);
    }

    @Override // defpackage.g55
    public final int f(int i) {
        return this.a.f(i);
    }

    @Override // defpackage.g55
    public final int g(long j, List list) {
        return this.a.g(j, list);
    }

    @Override // defpackage.g55
    public final void h() {
        this.a.h();
    }

    public final int hashCode() {
        return this.a.hashCode() + ((this.b.hashCode() + 527) * 31);
    }

    @Override // defpackage.g55
    public final int i() {
        return this.a.i();
    }

    @Override // defpackage.g55
    public final xu5 j() {
        return this.b.d[this.a.i()];
    }

    @Override // defpackage.g55
    public final int k() {
        return this.a.k();
    }

    @Override // defpackage.g55
    public final void l(float f) {
        this.a.l(f);
    }

    @Override // defpackage.g55
    public final int length() {
        return this.a.length();
    }

    @Override // defpackage.g55
    public final Object m() {
        return this.a.m();
    }

    @Override // defpackage.g55
    public final void n() {
        this.a.n();
    }

    @Override // defpackage.g55
    public final void o() {
        this.a.o();
    }

    @Override // defpackage.g55
    public final int p(int i) {
        return this.a.p(i);
    }

    @Override // defpackage.g55
    public final boolean q(int i, long j) {
        return this.a.q(i, j);
    }

    @Override // defpackage.g55
    public final void r(long j, long j2, long j3, List list, a28[] a28VarArr) {
        this.a.r(j, j2, j3, list, a28VarArr);
    }

    @Override // defpackage.g55
    public final int s(xu5 xu5Var) {
        return this.a.p(this.b.d(xu5Var));
    }

    @Override // defpackage.g55
    public final boolean t(long j, zx2 zx2Var, List list) {
        return this.a.t(j, zx2Var, list);
    }

    @Override // defpackage.g55
    public final boolean u(int i, long j) {
        return this.a.u(i, j);
    }
}
