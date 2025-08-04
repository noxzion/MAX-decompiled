package defpackage;

import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class bn3 extends w9b {
    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        xj3 xj3Var = (xj3) pg7Var;
        kh3 kh3Var = (kh3) this.a;
        if (xj3Var.x0) {
            if (xj3Var.Z == b7b.o) {
                int iX = a24.X(64 * dh4.c().getDisplayMetrics().density);
                int iX2 = a24.X(80 * dh4.c().getDisplayMetrics().density);
                kh3Var.f1.b = smc.Y;
                ViewGroup.LayoutParams layoutParams = kh3Var.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
                layoutParams.height = iX2;
                kh3Var.setLayoutParams(layoutParams);
                kh3Var.k1 = iX;
                kh3Var.K();
            }
        }
        kh3Var.O(xj3Var.a, xj3Var.Y, xj3Var.o);
        kh3Var.setName(xj3Var.b);
        kh3Var.setMessage(xj3Var.c.a(kh3Var.getContext()));
    }
}
