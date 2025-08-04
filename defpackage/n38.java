package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class n38 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ z38 b;
    public final /* synthetic */ r38 c;

    public /* synthetic */ n38(z38 z38Var, r38 r38Var, int i) {
        this.a = i;
        this.b = z38Var;
        this.c = r38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                z38 z38Var = this.b;
                r38 r38Var = this.c;
                z38Var.x0 = r38Var;
                if (r38Var != null && z38Var.y0) {
                    z38Var.l(r38Var);
                }
                z38Var.c(new n38(z38Var, r38Var, 1), new eo1(1, z38Var));
                break;
            default:
                z38 z38Var2 = this.b;
                r38 r38Var2 = this.c;
                if (z38Var2.a instanceof q0) {
                    r38Var2.release();
                    break;
                }
                break;
        }
    }
}
