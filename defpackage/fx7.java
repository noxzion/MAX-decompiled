package defpackage;

/* loaded from: classes.dex */
public final class fx7 extends ax7 {
    public final yx7 a;

    public fx7(yx7 yx7Var) {
        this.a = yx7Var;
    }

    @Override // defpackage.ax7
    public final void g(wx7 wx7Var) {
        ex7 ex7Var = new ex7(0, wx7Var);
        wx7Var.d(ex7Var);
        try {
            this.a.c(ex7Var);
        } catch (Throwable th) {
            ek8.a0(th);
            ex7Var.onError(th);
        }
    }
}
