package defpackage;

import android.view.View;
import android.view.animation.Interpolator;

/* loaded from: classes2.dex */
public final class tg implements lg {
    public final lg a;
    public final r3e b;

    public tg(j54 j54Var, c9 c9Var) {
        this.a = j54Var;
        this.b = c9Var;
    }

    @Override // defpackage.lg
    public final qe4 a(View view) {
        if (h()) {
            return this.a.a(view);
        }
        view.setVisibility(0);
        return qe4.o;
    }

    @Override // defpackage.lg
    public final long b() {
        return this.a.b();
    }

    @Override // defpackage.lg
    public final qe4 c(View view) {
        if (h()) {
            return this.a.c(view);
        }
        view.setVisibility(8);
        return qe4.o;
    }

    @Override // defpackage.lg
    public final Interpolator d() {
        return this.a.d();
    }

    @Override // defpackage.lg
    public final qe4 e(View view) {
        if (h()) {
            return this.a.e(view);
        }
        view.setVisibility(0);
        return qe4.o;
    }

    @Override // defpackage.lg
    public final Interpolator f() {
        return this.a.f();
    }

    @Override // defpackage.lg
    public final qe4 g(View view) {
        if (h()) {
            return this.a.g(view);
        }
        view.setVisibility(8);
        return qe4.o;
    }

    public final boolean h() {
        return ((Boolean) this.b.get()).booleanValue();
    }

    @Override // defpackage.lg
    public final long i() {
        return this.a.i();
    }

    @Override // defpackage.lg
    public final qe4 j(View view) {
        if (h()) {
            return this.a.j(view);
        }
        view.setVisibility(0);
        return qe4.o;
    }

    @Override // defpackage.lg
    public final qe4 l(View view) {
        if (h()) {
            return this.a.l(view);
        }
        view.setVisibility(0);
        return qe4.o;
    }

    @Override // defpackage.lg
    public final Interpolator m() {
        return this.a.m();
    }

    @Override // defpackage.lg
    public final Interpolator n() {
        return this.a.n();
    }

    @Override // defpackage.lg
    public final qe4 o(View view) {
        if (h()) {
            return this.a.o(view);
        }
        view.setVisibility(8);
        return qe4.o;
    }

    @Override // defpackage.lg
    public final Interpolator p() {
        return this.a.p();
    }

    @Override // defpackage.lg
    public final qe4 r(View view) {
        if (h()) {
            return this.a.r(view);
        }
        view.setVisibility(8);
        return qe4.o;
    }
}
