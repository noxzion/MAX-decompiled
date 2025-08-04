package defpackage;

import android.os.Build;

/* loaded from: classes.dex */
public final class kt4 extends a06 {
    public final /* synthetic */ lt4 i;

    public kt4(lt4 lt4Var) {
        this.i = lt4Var;
    }

    @Override // defpackage.a06
    public final void A(Throwable th) {
        ((pt4) this.i.a).e(th);
    }

    @Override // defpackage.a06
    public final void B(o39 o39Var) {
        lt4 lt4Var = this.i;
        if (o39Var == null) {
            ((pt4) lt4Var.a).e(new IllegalArgumentException("metadataRepo cannot be null"));
            return;
        }
        lt4Var.c = o39Var;
        o39 o39Var2 = (o39) lt4Var.c;
        pt4 pt4Var = (pt4) lt4Var.a;
        lt4Var.b = new te(o39Var2, pt4Var.g, pt4Var.n, pt4Var.i, pt4Var.j, Build.VERSION.SDK_INT >= 34 ? xt4.a() : n06.p());
        ((pt4) lt4Var.a).f();
    }
}
