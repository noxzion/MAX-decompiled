package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class lx4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ xx4 b;

    public /* synthetic */ lx4(xx4 xx4Var, int i) {
        this.a = i;
        this.b = xx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                xx4 xx4Var = this.b;
                ct0.a(xx4Var.a(), new ea6(13, xx4Var), xx4Var.h);
                return;
            case 1:
                xx4 xx4Var2 = this.b;
                xx4Var2.h.execute(new lx4(xx4Var2, 2));
                return;
            case 2:
                xx4 xx4Var3 = this.b;
                if (xx4Var3.v) {
                    xx4Var3.w = null;
                    xx4Var3.j();
                    xx4Var3.v = false;
                    return;
                }
                return;
            case 3:
                xx4 xx4Var4 = this.b;
                int iT = hr1.t(xx4Var4.D);
                if (iT == 1) {
                    xx4Var4.g();
                    return;
                } else {
                    if (iT == 6 || iT == 8) {
                        throw new IllegalStateException("Encoder is released");
                    }
                    return;
                }
            case 4:
                xx4 xx4Var5 = this.b;
                switch (hr1.t(xx4Var5.D)) {
                    case 0:
                    case 1:
                    case 2:
                    case 7:
                        xx4Var5.f();
                        return;
                    case 3:
                    case 4:
                    case 5:
                        xx4Var5.i(7);
                        return;
                    case 6:
                    case 8:
                        return;
                    default:
                        throw new IllegalStateException("Unknown state: ".concat(me4.r(xx4Var5.D)));
                }
            default:
                xx4 xx4Var6 = this.b;
                xx4Var6.A = true;
                if (xx4Var6.z) {
                    xx4Var6.e.stop();
                    xx4Var6.h();
                    return;
                }
                return;
        }
    }
}
