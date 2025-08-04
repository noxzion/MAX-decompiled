package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class ng6 implements og6 {
    public final long b;
    public final long c;
    public final List d;
    public final boolean e;

    public ng6(og6 og6Var) {
        this.b = og6Var.g();
        this.c = og6Var.h();
        this.d = o23.s0(og6Var.i());
        og6Var.b();
        this.e = og6Var.a();
    }

    @Override // defpackage.og6
    public final boolean a() {
        return this.e;
    }

    @Override // defpackage.og6
    public final void b() {
    }

    @Override // defpackage.og6
    public final long g() {
        return this.b;
    }

    @Override // defpackage.og6
    public final long h() {
        return this.c;
    }

    @Override // defpackage.og6
    public final List i() {
        return this.d;
    }
}
