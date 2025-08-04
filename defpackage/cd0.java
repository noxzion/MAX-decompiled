package defpackage;

/* loaded from: classes.dex */
public final class cd0 implements pv1 {
    public final bd0[] a;

    public cd0(bd0[] bd0VarArr) {
        this.a = bd0VarArr;
    }

    public final void a() {
        for (bd0 bd0Var : this.a) {
            aj4 aj4Var = bd0Var.c;
            if (aj4Var == null) {
                aj4Var = null;
            }
            aj4Var.dispose();
        }
    }

    @Override // defpackage.pv1
    public final void b(Throwable th) {
        a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
