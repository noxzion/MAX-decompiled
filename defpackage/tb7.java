package defpackage;

/* loaded from: classes.dex */
public final class tb7 {
    public final pc7 a;
    public final ob7 b;
    public final hi4 c;
    public final y73 d;

    public tb7(pc7 pc7Var, ob7 ob7Var, hi4 hi4Var, g37 g37Var) {
        this.a = pc7Var;
        this.b = ob7Var;
        this.c = hi4Var;
        y73 y73Var = new y73(this, 1, g37Var);
        this.d = y73Var;
        if (pc7Var.d != ob7.a) {
            pc7Var.a(y73Var);
        } else {
            g37Var.cancel(null);
            a();
        }
    }

    public final void a() {
        this.a.f(this.d);
        hi4 hi4Var = this.c;
        hi4Var.b = true;
        hi4Var.a();
    }
}
