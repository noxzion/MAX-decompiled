package defpackage;

/* loaded from: classes.dex */
public final class f0 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ zz3 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ g0 o;

    public f0(g0 g0Var, boolean z, zz3 zz3Var, boolean z2) {
        this.o = g0Var;
        this.a = z;
        this.b = zz3Var;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.a;
        g0 g0Var = this.o;
        zz3 zz3Var = this.b;
        if (z) {
            zz3Var.c(g0Var);
        } else if (this.c) {
            zz3Var.d();
        } else {
            zz3Var.a(g0Var);
        }
    }
}
