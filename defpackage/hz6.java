package defpackage;

/* loaded from: classes2.dex */
public final class hz6 extends dl {
    public final long b;

    public hz6(String str, long j) {
        super(str);
        this.b = j;
    }

    @Override // defpackage.dl
    public final void d(t67 t67Var) {
        t67Var.g0(this.a);
        ((t1) t67Var).a(Long.toString(this.b));
    }

    public final String toString() {
        return this.a + " = " + this.b;
    }
}
