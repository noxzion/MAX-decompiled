package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class b60 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ d60 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ b60(d60 d60Var, boolean z, int i) {
        this.a = i;
        this.b = d60Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                d60 d60Var = this.b;
                int iT = hr1.t(d60Var.g);
                if (iT != 0) {
                    if (iT == 2) {
                        throw new AssertionError("AudioSource is released");
                    }
                    return;
                }
                d60Var.b.set(null);
                d60Var.c.set(false);
                d60Var.g = 2;
                d60Var.a.execute(new b60(d60Var, this.c, 1));
                d60Var.d();
                return;
            default:
                d60 d60Var2 = this.b;
                int iT2 = hr1.t(d60Var2.g);
                if (iT2 != 0 && iT2 != 1) {
                    if (iT2 == 2) {
                        throw new AssertionError("AudioSource is released");
                    }
                    return;
                }
                boolean z = d60Var2.r;
                boolean z2 = this.c;
                if (z == z2) {
                    return;
                }
                d60Var2.r = z2;
                if (d60Var2.g == 2) {
                    d60Var2.a();
                    return;
                }
                return;
        }
    }
}
