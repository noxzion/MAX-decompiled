package defpackage;

import android.util.Size;

/* loaded from: classes.dex */
public final class n4e extends xc4 {
    public final vn1 n;
    public sn1 o;
    public xc4 p;
    public q4e q;

    public n4e(Size size, int i) {
        super(size, i);
        this.n = hwf.f(new sic(22, this));
    }

    @Override // defpackage.xc4
    public final void a() {
        super.a();
        gt0.I(new l4e(this, 2));
    }

    @Override // defpackage.xc4
    public final ch7 e() {
        return this.n;
    }

    public final boolean f(xc4 xc4Var, Runnable runnable) {
        boolean z;
        gt0.i();
        xc4Var.getClass();
        xc4 xc4Var2 = this.p;
        if (xc4Var2 == xc4Var) {
            return false;
        }
        e07.p("A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider", xc4Var2 == null);
        Size size = this.h;
        Size size2 = xc4Var.h;
        e07.j("The provider's size(" + size + ") must match the parent(" + size2 + ")", size.equals(size2));
        int i = xc4Var.i;
        int i2 = this.i;
        e07.j(rf0.g("The provider's format(", i2, ") must match the parent(", i, ")"), i2 == i);
        synchronized (this.a) {
            z = this.c;
        }
        e07.p("The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.", !z);
        this.p = xc4Var;
        ct0.C(xc4Var.c(), this.o);
        xc4Var.d();
        ct0.A(this.e).c(new wc4(xc4Var, 2), pa2.j());
        ct0.A(xc4Var.g).c(runnable, pa2.A());
        return true;
    }
}
