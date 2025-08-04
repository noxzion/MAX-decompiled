package defpackage;

/* loaded from: classes.dex */
public final class gv0 implements nz3 {
    public av0 a;
    public final kd5 b = new kd5();
    public boolean c;
    public nz3 d;
    public int e;

    @Override // defpackage.nz3
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final iv0 a() {
        nz3 nz3Var = this.d;
        return d(nz3Var != null ? nz3Var.a() : null, this.e, 0);
    }

    public final iv0 c() {
        nz3 nz3Var = this.d;
        return d(nz3Var != null ? nz3Var.a() : null, this.e | 1, -4000);
    }

    public final iv0 d(qz3 qz3Var, int i, int i2) {
        av0 av0Var = this.a;
        av0Var.getClass();
        return new iv0(av0Var, qz3Var, this.b.a(), (this.c || qz3Var == null) ? null : new ev0(av0Var), i);
    }
}
