package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class r48 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ u48 b;

    public /* synthetic */ r48(u48 u48Var, int i) {
        this.a = i;
        this.b = u48Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                u48 u48Var = this.b;
                if (((v38) u48Var.g.b).e.a() == null) {
                    u48Var.R();
                    break;
                }
                break;
            default:
                u48 u48Var2 = this.b;
                u48Var2.getClass();
                j18 j18Var = new j18(u48Var2.a, u48Var2.c.a.b(), new jj7(u48Var2));
                u48Var2.h = j18Var;
                j18Var.a.b.connect();
                break;
        }
    }
}
