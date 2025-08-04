package defpackage;

/* loaded from: classes.dex */
public final class ys9 extends w2 {
    public final int X;
    public final /* synthetic */ int b = 0;
    public final j26 c;
    public final int o;

    public ys9(nv9 nv9Var, j26 j26Var, int i, int i2) {
        super(nv9Var);
        this.c = j26Var;
        this.o = i;
        this.X = i2;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        switch (this.b) {
            case 0:
                nv9 nv9Var = this.a;
                j26 j26Var = this.c;
                if (!ek8.c0(nv9Var, bw9Var, j26Var)) {
                    int i = this.o;
                    int i2 = this.X;
                    if (i2 != 1) {
                        nv9Var.a(new ws9(bw9Var, j26Var, i, i2 == 3));
                        break;
                    } else {
                        nv9Var.a(new xs9(new zyc(bw9Var), j26Var, i));
                        break;
                    }
                }
                break;
            default:
                nv9 nv9Var2 = this.a;
                j26 j26Var2 = this.c;
                if (!ek8.c0(nv9Var2, bw9Var, j26Var2)) {
                    nv9Var2.a(new ut9(bw9Var, j26Var2, this.o, this.X));
                    break;
                }
                break;
        }
    }

    public ys9(ms9 ms9Var, j26 j26Var, int i, int i2) {
        super(ms9Var);
        this.c = j26Var;
        this.X = i2;
        this.o = Math.max(8, i);
    }
}
