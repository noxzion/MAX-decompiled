package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.View;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import ru.ok.messages.media.trim.FrgTrimVideo;

/* loaded from: classes2.dex */
public final class de9 extends u2 implements p98, o98, a9f {
    public c97 A0;
    public c97 B0;
    public boolean C0;
    public final String X;
    public final q98 Y;
    public final long Z;
    public final FrgTrimVideo c;
    public final bd o;
    public long w0;
    public long x0;
    public long y0;
    public final ajb z0;

    public de9(jf9 jf9Var, FrgTrimVideo frgTrimVideo, bd bdVar, String str, q98 q98Var, long j, long j2, boolean z) {
        super(0, jf9Var);
        this.z0 = new ajb();
        this.C0 = true;
        this.c = frgTrimVideo;
        this.o = bdVar;
        this.X = str;
        this.Y = q98Var;
        this.w0 = j;
        this.x0 = j2;
        jf9Var.t(this);
        al7 al7Var = (al7) q98Var;
        al7Var.e = this;
        long jU = x87.U(frgTrimVideo.e0(), Uri.parse(str));
        this.Z = jU;
        al7Var.r(new y79(j, jU, Collections.singletonList(new w79(0, str, 0, 0)), z), this);
        jf9Var.A(j, j, j2, jU);
        c2();
    }

    @Override // defpackage.p98
    public final void D1(Throwable th) {
        int i = cic.f3;
        FrgTrimVideo frgTrimVideo = this.c;
        Context contextE0 = frgTrimVideo.e0();
        if (contextE0 != null) {
            a06.H(0, contextE0, frgTrimVideo.i0(i));
        }
    }

    @Override // defpackage.a9f
    public final void G(Surface surface) {
        ((al7) this.Y).q(surface);
    }

    @Override // defpackage.a9f
    public final int M0() {
        return ((al7) this.Y).g();
    }

    @Override // defpackage.p98
    public final void P(int i, int i2, int i3) {
        ((jf9) ((ge9) this.b)).x0.d();
    }

    @Override // defpackage.a9f
    public final int R() {
        return ((al7) this.Y).i();
    }

    @Override // defpackage.p98
    public final void W0() {
        udd.n("de9", "onMediaPlayerControllerDetach");
    }

    public final void Z1() {
        if (this.A0 == null) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            qmc qmcVarA = de.a();
            ajb ajbVar = this.z0;
            ajbVar.getClass();
            Objects.requireNonNull(timeUnit, "unit is null");
            nu9 nu9VarN = new kv9(ajbVar, 300L, timeUnit, qmcVarA, false).n(de.a());
            q98 q98Var = this.Y;
            Objects.requireNonNull(q98Var);
            ss8 ss8Var = new ss8(7, q98Var);
            gf6 gf6Var = z3d.j;
            z26 z26Var = z3d.i;
            c97 c97Var = new c97(gf6Var, z3d.k, z26Var);
            Objects.requireNonNull(c97Var, "observer is null");
            try {
                nu9VarN.a(new jt9(c97Var, ss8Var, gf6Var, z26Var));
                this.A0 = c97Var;
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                ek8.a0(th);
                xs7.F(th);
                NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                nullPointerException.initCause(th);
                throw nullPointerException;
            }
        }
    }

    public final void a2() {
        pause();
        ((al7) this.Y).p(this.w0);
        jf9 jf9Var = (jf9) ((ge9) this.b);
        jf9Var.C0.setPointerPosition(this.w0);
    }

    public final void b2() {
        tic.b(this.A0);
        this.A0 = null;
    }

    @Override // defpackage.o98
    public final void c1() {
    }

    public final void c2() {
        long j = this.w0;
        ge9 ge9Var = (ge9) this.b;
        if (j == 0 && this.x0 == this.Z) {
            ((jf9) ge9Var).B(false);
        } else {
            ((jf9) ge9Var).B(true);
        }
    }

    @Override // defpackage.a9f
    public final void f1() {
    }

    @Override // defpackage.p98
    public final void h() {
        jf9 jf9Var = (jf9) ((ge9) this.b);
        ((View) jf9Var.c).setKeepScreenOn(false);
        tic.b(this.B0);
        this.B0 = null;
        jf9Var.y0.setVisibility(0);
        jf9Var.z0.setVisibility(4);
        jf9Var.C(true, ((al7) this.Y).j());
    }

    @Override // defpackage.p98
    public final void i() {
        jf9 jf9Var = (jf9) ((ge9) this.b);
        ((View) jf9Var.c).setKeepScreenOn(true);
        jf9Var.z0.setVisibility(0);
        jf9Var.y0.setVisibility(4);
    }

    @Override // defpackage.a9f
    public final int i1() {
        return ((al7) this.Y).h();
    }

    @Override // defpackage.a9f
    public final int j() {
        u2f u2fVar = ((al7) this.Y).f;
        if (u2fVar == null) {
            return 0;
        }
        return u2fVar.j();
    }

    @Override // defpackage.p98
    public final void o() {
        a2();
    }

    @Override // defpackage.u2, defpackage.kya
    public final void pause() {
        tic.b(this.B0);
        this.B0 = null;
        ((al7) this.Y).m();
    }
}
