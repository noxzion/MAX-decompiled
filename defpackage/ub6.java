package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final class ub6 extends yb6 {
    public int d;

    @Override // defpackage.yb6
    public final int a(dc6 dc6Var, View view, n1g n1gVar, int i, boolean z) {
        return Math.max(0, super.a(dc6Var, view, n1gVar, i, z));
    }

    @Override // defpackage.yb6
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override // defpackage.yb6
    public final void c() {
        super.c();
        this.d = Integer.MIN_VALUE;
    }

    @Override // defpackage.yb6
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
