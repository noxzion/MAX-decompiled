package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class uc3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ cd8 b;
    public final /* synthetic */ ic8 c;

    public /* synthetic */ uc3(cd8 cd8Var, ic8 ic8Var, int i) {
        this.a = i;
        this.b = cd8Var;
        this.c = ic8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cd8 cd8Var = this.b;
                if (!cd8Var.i()) {
                    if (cd8Var.z) {
                        ic8 ic8Var = this.c;
                        if (!cd8.j(ic8Var)) {
                            if (cd8Var.h(ic8Var)) {
                                cd8Var.z = false;
                            }
                        }
                    }
                    cd8Var.e.getClass();
                    break;
                }
                break;
            case 1:
                this.b.g.L0(this.c, Integer.MIN_VALUE, 12, me8.N0(new x48(21)));
                break;
            case 2:
                this.b.g.L0(this.c, Integer.MIN_VALUE, 11, me8.N0(new x48(16)));
                break;
            case 3:
                this.b.g.L0(this.c, Integer.MIN_VALUE, 3, me8.N0(new x48(28)));
                break;
            case 4:
                this.b.g.L0(this.c, Integer.MIN_VALUE, 1, me8.N0(new x48(13)));
                break;
            case 5:
                me8 me8Var = this.b.g;
                me8Var.getClass();
                ic8 ic8Var2 = this.c;
                me8Var.L0(ic8Var2, Integer.MIN_VALUE, 1, me8.N0(new w48(me8Var, 4, ic8Var2)));
                break;
            case 6:
                me8 me8Var2 = this.b.g;
                me8Var2.getClass();
                ic8 ic8Var3 = this.c;
                me8Var2.L0(ic8Var3, Integer.MIN_VALUE, 1, me8.N0(new w48(me8Var2, 4, ic8Var3)));
                break;
            case 7:
                this.b.g.L0(this.c, Integer.MIN_VALUE, 1, me8.N0(new x48(13)));
                break;
            case 8:
                this.b.g.L0(this.c, Integer.MIN_VALUE, 9, me8.N0(new x48(22)));
                break;
            default:
                this.b.g.L0(this.c, Integer.MIN_VALUE, 7, me8.N0(new x48(18)));
                break;
        }
    }
}
