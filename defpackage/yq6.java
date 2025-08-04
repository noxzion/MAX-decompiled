package defpackage;

import android.graphics.drawable.Animatable;

/* loaded from: classes.dex */
public final class yq6 extends dh0 {
    public final zq6 b;
    public long c = -1;

    public yq6(r14 r14Var) {
        this.b = r14Var;
    }

    @Override // defpackage.dh0, defpackage.bs3
    public final void a(String str, oq6 oq6Var, Animatable animatable) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        zq6 zq6Var = this.b;
        if (zq6Var != null) {
            r14 r14Var = (r14) zq6Var;
            r14Var.H0 = jCurrentTimeMillis - this.c;
            r14Var.invalidateSelf();
        }
    }

    @Override // defpackage.dh0, defpackage.bs3
    public final void e(Object obj, String str) {
        this.c = System.currentTimeMillis();
    }
}
