package defpackage;

/* loaded from: classes.dex */
public final class rm8 implements xjc {
    public final xjc a;
    public final long b;

    public rm8(xjc xjcVar, long j) {
        this.a = xjcVar;
        this.b = j;
    }

    @Override // defpackage.xjc
    public final void c() {
        this.a.c();
    }

    @Override // defpackage.xjc
    public final boolean d() {
        return this.a.d();
    }

    @Override // defpackage.xjc
    public final int e(long j) {
        return this.a.e(j - this.b);
    }

    @Override // defpackage.xjc
    public final int h(otf otfVar, m24 m24Var, int i) {
        int iH = this.a.h(otfVar, m24Var, i);
        if (iH == -4) {
            m24Var.Y = Math.max(0L, m24Var.Y + this.b);
        }
        return iH;
    }
}
