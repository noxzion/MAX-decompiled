package defpackage;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import ru.ok.messages.media.mediabar.FrgLocalVideo;

/* loaded from: classes2.dex */
public final class xd9 extends u2 implements kf9, fe9, a9f, p98, o98 {
    public c97 A0;
    public final ty7 B0;
    public final pwc X;
    public final mbe Y;
    public final FrgLocalVideo Z;
    public final q98 c;
    public final Context o;
    public final l8f w0;
    public p7f x0;
    public pn1 y0;
    public c97 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public xd9(lf9 lf9Var, q98 q98Var, Context context, pwc pwcVar, mbe mbeVar, FrgLocalVideo frgLocalVideo, l8f l8fVar, ty7 ty7Var) {
        super(0, lf9Var);
        this.c = q98Var;
        this.o = context;
        this.X = pwcVar;
        this.Y = mbeVar;
        this.Z = frgLocalVideo;
        this.w0 = l8fVar;
        this.B0 = ty7Var;
        o7f o7fVar = new o7f();
        o7fVar.a = true;
        this.x0 = new p7f(o7fVar);
        ((v2) lf9Var).t(this);
        ((al7) q98Var).e = this;
    }

    @Override // defpackage.p98
    public final void D1(Throwable th) {
        udd.n("xd9", "onPlaybackError");
        o7f o7fVarA = this.x0.a();
        o7fVarA.b = false;
        o7fVarA.c = false;
        p7f p7fVar = new p7f(o7fVarA);
        this.x0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        FrgLocalVideo frgLocalVideo = this.Z;
        if (frgLocalVideo == null) {
            return;
        }
        frgLocalVideo.Y(th);
    }

    @Override // defpackage.a9f
    public final void G(Surface surface) {
        ((al7) this.c).q(surface);
    }

    @Override // defpackage.kf9
    public final void H1() {
        i16 i16VarS1;
        ((al7) this.c).m();
        FrgLocalVideo frgLocalVideo = this.Z;
        if (frgLocalVideo == null || (i16VarS1 = frgLocalVideo.s1()) == null) {
            return;
        }
        i16VarS1.c(true, true, false);
    }

    @Override // defpackage.p98
    public final void K() {
        udd.n("xd9", "onTrackChanged");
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
    public final void S0() {
        i16 i16VarS1;
        udd.q("xd9", "onPlayClick");
        ((al7) this.c).n();
        FrgLocalVideo frgLocalVideo = this.Z;
        if (frgLocalVideo != null && (i16VarS1 = frgLocalVideo.s1()) != null) {
            i16VarS1.c(true, true, false);
        }
        if (a()) {
            a2();
            Z1();
        }
    }

    @Override // defpackage.kf9
    public final void T() {
        FrgLocalVideo frgLocalVideo = this.Z;
        if (frgLocalVideo == null) {
            return;
        }
        frgLocalVideo.T();
    }

    @Override // defpackage.kf9
    public final void W() {
        FrgLocalVideo frgLocalVideo = this.Z;
        if (frgLocalVideo == null) {
            return;
        }
        frgLocalVideo.getClass();
    }

    @Override // defpackage.p98
    public final void W0() {
        udd.n("xd9", "onMediaPlayerControllerDetach");
    }

    @Override // defpackage.kf9
    public final void Y0(long j) {
        ((al7) this.c).p(j);
    }

    @Override // defpackage.kf9
    public final void Z0() {
        c2();
        b2();
    }

    public final void Z1() {
        b2();
        if (this.x0.a) {
            nu9 nu9VarN = ms9.l(2L, TimeUnit.SECONDS).n(de.a());
            c97 c97Var = new c97(new wd9(this, 2), new dd9(6), z3d.i);
            nu9VarN.a(c97Var);
            this.A0 = c97Var;
        }
    }

    @Override // defpackage.u2, defpackage.kya, defpackage.fe9
    public final boolean a() {
        return ((al7) this.c).j();
    }

    public final void a2() {
        c2();
        nu9 nu9VarN = ms9.l(100L, TimeUnit.MILLISECONDS).n(de.a());
        c97 c97Var = new c97(new wd9(this, 3), new dd9(7), z3d.i);
        nu9VarN.a(c97Var);
        this.z0 = c97Var;
    }

    public final void b2() {
        tic.b(this.A0);
    }

    @Override // defpackage.kya, defpackage.fe9
    public final long c() {
        return ((al7) this.c).f();
    }

    @Override // defpackage.fe9
    public final boolean c0() {
        al7 al7Var = (al7) this.c;
        if (al7Var.f == null) {
            return false;
        }
        n35 n35Var = al7Var.b;
        tgd tgdVar = n35Var.a;
        uje ujeVarO1 = tgdVar.O1();
        return (!ujeVarO1.q() && ujeVarO1.n(tgdVar.p0(), (sje) tgdVar.b, 0L).x0) || n35Var.v() == -9223372036854775807L;
    }

    @Override // defpackage.o98
    public final void c1() {
    }

    public final void c2() {
        tic.b(this.z0);
    }

    @Override // defpackage.a9f
    public final void f1() {
    }

    @Override // defpackage.p98
    public final void h() {
        i16 i16VarS1;
        c2();
        b2();
        o7f o7fVarA = this.x0.a();
        o7fVarA.b = false;
        o7fVarA.c = false;
        o7fVarA.a = true;
        p7f p7fVar = new p7f(o7fVarA);
        this.x0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        FrgLocalVideo frgLocalVideo = this.Z;
        if (frgLocalVideo == null || (i16VarS1 = frgLocalVideo.s1()) == null) {
            return;
        }
        i16VarS1.c(true, true, false);
    }

    @Override // defpackage.p98
    public final void i() {
        o7f o7fVarA = this.x0.a();
        o7fVarA.b = ((al7) this.c).j();
        p7f p7fVar = new p7f(o7fVarA);
        this.x0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
    }

    @Override // defpackage.p98
    public final void i0() {
        udd.n("xd9", "onRenderedFirstFrame");
        j1();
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

    @Override // defpackage.p98
    public final void j1() {
        udd.n("xd9", "onPlaybackPrepared");
        boolean zJ = ((al7) this.c).j();
        o7f o7fVarA = this.x0.a();
        o7fVarA.b = zJ;
        o7fVarA.c = false;
        p7f p7fVar = new p7f(o7fVarA);
        this.x0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        if (zJ) {
            a2();
            Z1();
        }
    }

    @Override // defpackage.u2, defpackage.kya, defpackage.fe9
    public final long k() {
        return ((al7) this.c).e();
    }

    @Override // defpackage.fe9
    public final void k1(boolean z) {
        o7f o7fVarA = this.x0.a();
        o7fVarA.a = z;
        p7f p7fVar = new p7f(o7fVarA);
        this.x0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        if (!z) {
            b2();
        } else if (this.x0.b) {
            Z1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fe9
    public final void l1(boolean z) {
        udd.q("xd9", "Release");
        tic.b(this.y0);
        c2();
        b2();
        al7 al7Var = (al7) this.c;
        if (al7Var.g == this) {
            al7Var.t();
            al7Var.e = null;
            al7Var.q(null);
            al7Var.g = null;
        }
        lf9 lf9Var = (lf9) ((ge9) this.b);
        ((Set) ((v2) lf9Var).a).remove(this);
        lf9Var.release();
    }

    @Override // defpackage.kf9
    public final void m1(int i) {
        long j = i;
        q98 q98Var = this.c;
        al7 al7Var = (al7) q98Var;
        al7Var.p(j);
        o7f o7fVarA = this.x0.a();
        al7 al7Var2 = (al7) q98Var;
        o7fVarA.k = al7Var2.e();
        o7fVarA.l = al7Var2.c();
        p7f p7fVar = new p7f(o7fVarA);
        this.x0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        if (al7Var.j()) {
            a2();
            Z1();
        }
    }

    @Override // defpackage.p98
    public final void o() {
        udd.n("xd9", "onPlaybackEnded");
        c2();
        b2();
        o7f o7fVarA = this.x0.a();
        o7fVarA.b = false;
        o7fVarA.c = false;
        o7fVarA.a = true;
        p7f p7fVar = new p7f(o7fVarA);
        this.x0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        FrgLocalVideo frgLocalVideo = this.Z;
        if (frgLocalVideo == null) {
            return;
        }
        frgLocalVideo.X();
    }

    @Override // defpackage.fe9
    public final View u1() {
        View view = (View) ((v2) ((lf9) ((ge9) this.b))).c;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Mvc view root is null");
    }

    @Override // defpackage.p98
    public final void y0() {
        udd.n("xd9", "onPlaybackBuffering");
        o7f o7fVarA = this.x0.a();
        o7fVarA.c = true;
        p7f p7fVar = new p7f(o7fVarA);
        this.x0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
    }
}
