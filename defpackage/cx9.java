package defpackage;

/* loaded from: classes.dex */
public final class cx9 implements dc7, xv1 {
    public final pc7 a;
    public final ww9 b;
    public dx9 c;
    public final /* synthetic */ ex9 o;

    public cx9(ex9 ex9Var, pc7 pc7Var, ww9 ww9Var) {
        this.o = ex9Var;
        this.a = pc7Var;
        this.b = ww9Var;
        pc7Var.a(this);
    }

    @Override // defpackage.xv1
    public final void cancel() {
        this.a.f(this);
        this.b.b.remove(this);
        dx9 dx9Var = this.c;
        if (dx9Var != null) {
            dx9Var.cancel();
        }
        this.c = null;
    }

    @Override // defpackage.dc7
    public final void m(nc7 nc7Var, nb7 nb7Var) {
        if (nb7Var == nb7.ON_START) {
            this.c = this.o.b(this.b);
            return;
        }
        if (nb7Var != nb7.ON_STOP) {
            if (nb7Var == nb7.ON_DESTROY) {
                cancel();
            }
        } else {
            dx9 dx9Var = this.c;
            if (dx9Var != null) {
                dx9Var.cancel();
            }
        }
    }
}
