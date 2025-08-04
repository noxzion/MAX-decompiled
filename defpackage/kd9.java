package defpackage;

import android.view.Surface;
import android.view.View;
import java.util.Set;

/* loaded from: classes2.dex */
public final class kd9 extends u2 implements kf9, fe9, a9f, p98, o98 {
    public final ee9 X;
    public d96 Y;
    public final q98 c;
    public final bf5 o;

    public kd9(bf9 bf9Var, q98 q98Var, bf5 bf5Var, ee9 ee9Var) {
        super(0, bf9Var);
        this.c = q98Var;
        this.o = bf5Var;
        this.X = ee9Var;
        bf9Var.t(this);
        ((al7) q98Var).e = this;
    }

    @Override // defpackage.p98
    public final void D1(Throwable th) {
        ee9 ee9Var = this.X;
        if (ee9Var == null) {
            return;
        }
        ee9Var.Y(th);
    }

    @Override // defpackage.a9f
    public final void G(Surface surface) {
        ((al7) this.c).q(surface);
    }

    @Override // defpackage.a9f
    public final int M0() {
        return ((al7) this.c).g();
    }

    @Override // defpackage.p98
    public final void P(int i, int i2, int i3) {
        ((lf9) ((ge9) this.b)).a(i, i2);
    }

    @Override // defpackage.a9f
    public final int R() {
        return ((al7) this.c).i();
    }

    @Override // defpackage.kf9
    public final void T() {
        ee9 ee9Var = this.X;
        if (ee9Var == null) {
            return;
        }
        ee9Var.T();
    }

    @Override // defpackage.kf9
    public final void W() {
        ee9 ee9Var = this.X;
        if (ee9Var == null) {
            return;
        }
        ee9Var.W();
    }

    @Override // defpackage.p98
    public final void W0() {
        udd.n("kd9", "onMediaPlayerControllerDetach");
    }

    @Override // defpackage.u2, defpackage.kya, defpackage.fe9
    public final boolean a() {
        return ((al7) this.c).j();
    }

    @Override // defpackage.kya, defpackage.fe9
    public final long c() {
        return ((al7) this.c).f();
    }

    @Override // defpackage.fe9
    public final boolean c0() {
        return false;
    }

    @Override // defpackage.o98
    public final void c1() {
        ee9 ee9Var;
        if (this.Y == null || (ee9Var = this.X) == null) {
            return;
        }
        ee9Var.X();
    }

    @Override // defpackage.a9f
    public final void f1() {
    }

    @Override // defpackage.a9f
    public final int i1() {
        return ((al7) this.c).h();
    }

    @Override // defpackage.a9f
    public final int j() {
        u2f u2fVar = ((al7) this.c).f;
        if (u2fVar == null) {
            return 0;
        }
        return u2fVar.j();
    }

    @Override // defpackage.u2, defpackage.kya, defpackage.fe9
    public final long k() {
        return ((al7) this.c).e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fe9
    public final void l1(boolean z) {
        al7 al7Var = (al7) this.c;
        if (al7Var.g == this) {
            al7Var.t();
            al7Var.e = null;
            al7Var.q(null);
            al7Var.g = null;
            this.Y = null;
            lf9 lf9Var = (lf9) ((ge9) this.b);
            ((Set) ((v2) lf9Var).a).remove(this);
            lf9Var.release();
        }
    }

    @Override // defpackage.fe9
    public final View u1() {
        View view = (View) ((v2) ((lf9) ((ge9) this.b))).c;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Mvc view root is null");
    }
}
