package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public final class q0b {
    public final t0b a;
    public int b;

    public q0b(t0b t0bVar) {
        this.a = t0bVar;
    }

    public final void a(int i) {
        View viewD;
        t0b t0bVar = this.a;
        if (t0bVar == null || (viewD = t0bVar.d()) == null) {
            return;
        }
        int iJ = gwf.j(i - t0bVar.c(), 0, Integer.MAX_VALUE);
        int i2 = iJ - this.b;
        this.b = iJ;
        viewD.offsetTopAndBottom(i2);
    }
}
