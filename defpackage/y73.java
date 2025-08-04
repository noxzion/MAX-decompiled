package defpackage;

import android.window.OnBackInvokedDispatcher;

/* loaded from: classes.dex */
public final /* synthetic */ class y73 implements dc7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ y73(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.dc7
    public final void m(nc7 nc7Var, nb7 nb7Var) {
        switch (this.a) {
            case 0:
                if (nb7Var == nb7.ON_CREATE) {
                    OnBackInvokedDispatcher onBackInvokedDispatcherA = z73.a.a((e83) this.c);
                    ex9 ex9Var = (ex9) this.b;
                    ex9Var.e = onBackInvokedDispatcherA;
                    ex9Var.e(ex9Var.g);
                    return;
                }
                return;
            default:
                ob7 ob7Var = nc7Var.R().d;
                ob7 ob7Var2 = ob7.a;
                tb7 tb7Var = (tb7) this.b;
                if (ob7Var == ob7Var2) {
                    ((g37) this.c).cancel(null);
                    tb7Var.a();
                    return;
                }
                int iCompareTo = nc7Var.R().d.compareTo(tb7Var.b);
                hi4 hi4Var = tb7Var.c;
                if (iCompareTo < 0) {
                    hi4Var.a = true;
                    return;
                } else {
                    if (hi4Var.a) {
                        if (!(!hi4Var.b)) {
                            throw new IllegalStateException("Cannot resume a finished dispatcher".toString());
                        }
                        hi4Var.a = false;
                        hi4Var.a();
                        return;
                    }
                    return;
                }
        }
    }
}
