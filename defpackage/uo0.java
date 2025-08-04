package defpackage;

/* loaded from: classes2.dex */
public final class uo0 extends dl {
    public final boolean b;

    public uo0(String str, boolean z) {
        super(str);
        this.b = z;
    }

    @Override // defpackage.dl
    public final void d(t67 t67Var) {
        t67Var.g0(this.a);
        ((t1) t67Var).a(String.valueOf(this.b));
    }

    public final String toString() {
        return this.a + " = " + this.b;
    }
}
