package defpackage;

/* loaded from: classes.dex */
public final class dx9 implements xv1 {
    public final ww9 a;
    public final /* synthetic */ ex9 b;

    public dx9(ex9 ex9Var, ww9 ww9Var) {
        this.b = ex9Var;
        this.a = ww9Var;
    }

    @Override // defpackage.xv1
    public final void cancel() {
        ex9 ex9Var = this.b;
        lr lrVar = ex9Var.b;
        ww9 ww9Var = this.a;
        lrVar.remove(ww9Var);
        if (hhd.f(ex9Var.c, ww9Var)) {
            ww9Var.a();
            ex9Var.c = null;
        }
        ww9Var.b.remove(this);
        s16 s16Var = ww9Var.c;
        if (s16Var != null) {
            s16Var.invoke();
        }
        ww9Var.c = null;
    }
}
