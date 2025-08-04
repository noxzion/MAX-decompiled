package defpackage;

/* loaded from: classes2.dex */
public abstract class f0e extends dl {
    public final Object b;

    public f0e(String str, String str2) {
        super(str);
        this.b = str2;
    }

    @Override // defpackage.dl
    public final void d(t67 t67Var) {
        Object obj = this.b;
        if (obj == null || ((CharSequence) obj).length() == 0) {
            t67Var.getClass();
            return;
        }
        t67Var.g0(this.a);
        ((t1) t67Var).i((String) obj);
    }

    public final String toString() {
        return this.a + " = " + this.b;
    }
}
