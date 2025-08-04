package defpackage;

import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.Surface;
import androidx.media3.common.PlaybackException;
import java.util.List;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class qza implements kya {
    public eya X;
    public final kya a;
    public final Bundle b;
    public ws6 c;
    public w1d o;

    public qza(n45 n45Var, e8c e8cVar, w1d w1dVar, eya eyaVar, Bundle bundle) {
        this.a = n45Var;
        this.c = e8cVar;
        this.o = w1dVar;
        this.X = eyaVar;
        this.b = bundle;
    }

    @Override // defpackage.kya
    public final long A() {
        A1();
        return this.a.A();
    }

    @Override // defpackage.kya
    public final void A0(int i, l68 l68Var) {
        A1();
        a1(i, l68Var);
    }

    public final void A1() {
        oyb.k(Looper.myLooper() == this.a.z1());
    }

    @Override // defpackage.kya
    public final int B() {
        A1();
        return this.a.B();
    }

    public final r8f B0() {
        return this.a.C();
    }

    @Override // defpackage.kya
    public final r8f C() {
        A1();
        return B0();
    }

    @Override // defpackage.kya
    public final void C0(l68 l68Var) {
        A1();
        p1(l68Var);
    }

    @Override // defpackage.kya
    public final void D() {
        A1();
        j1();
    }

    @Override // defpackage.kya
    public final void D0() {
        A1();
        M0();
    }

    @Override // defpackage.kya
    public final void E() {
        A1();
        e1();
    }

    @Override // defpackage.kya
    public final boolean E0() {
        A1();
        return this.a.E0();
    }

    @Override // defpackage.kya
    public final k20 F() {
        A1();
        return this.a.F();
    }

    @Override // defpackage.kya
    public final mpe F0() {
        A1();
        return y0();
    }

    public final jya G() {
        boolean zT1 = t1(16);
        boolean zT12 = t1(17);
        return new jya(null, zT12 ? p0() : 0, zT1 ? R0() : null, null, zT12 ? B() : 0, zT1 ? k() : 0L, zT1 ? b0() : 0L, zT1 ? o0() : -1, zT1 ? O() : -1);
    }

    @Override // defpackage.kya
    public final long G0() {
        A1();
        return this.a.G0();
    }

    @Override // defpackage.kya
    public final void H(int i, boolean z) {
        A1();
        k1(i, z);
    }

    @Override // defpackage.kya
    public final void H0(int i, long j, List list) {
        A1();
        this.a.H0(i, j, list);
    }

    @Override // defpackage.kya
    public final uf4 I() {
        A1();
        return this.a.I();
    }

    @Override // defpackage.kya
    public final void I0(int i) {
        A1();
        m1(i);
    }

    @Override // defpackage.kya
    public final void J() {
        A1();
        P();
    }

    @Override // defpackage.kya
    public final void J0() {
        A1();
        g1();
    }

    public final n2d K() {
        boolean zT1 = t1(16);
        return new n2d(G(), zT1 && n(), SystemClock.elapsedRealtime(), zT1 ? c() : -9223372036854775807L, zT1 ? e0() : 0L, zT1 ? x() : 0, zT1 ? q() : 0L, zT1 ? p() : -9223372036854775807L, zT1 ? A() : -9223372036854775807L, zT1 ? G0() : 0L);
    }

    @Override // defpackage.kya
    public final void K0() {
        A1();
        c1();
    }

    @Override // defpackage.kya
    public final boolean K1() {
        A1();
        return this.a.K1();
    }

    @Override // defpackage.kya
    public final void L(int i, int i2) {
        A1();
        o1(i, i2);
    }

    @Override // defpackage.kya
    public final void L0() {
        A1();
        b1();
    }

    @Override // defpackage.kya
    public final boolean M() {
        A1();
        return this.a.M();
    }

    public final void M0() {
        this.a.D0();
    }

    @Override // defpackage.kya
    public final void N(int i) {
        A1();
        Q0(i);
    }

    @Override // defpackage.kya
    public final z78 N0() {
        A1();
        return this.a.N0();
    }

    @Override // defpackage.kya
    public final int O() {
        A1();
        return this.a.O();
    }

    @Override // defpackage.kya
    public final void O0(List list) {
        A1();
        this.a.O0(list);
    }

    public final void P() {
        this.a.J();
    }

    @Override // defpackage.kya
    public final long P0() {
        A1();
        return this.a.P0();
    }

    @Override // defpackage.kya
    public final void Q(mpe mpeVar) {
        A1();
        w1(mpeVar);
    }

    public final void Q0(int i) {
        this.a.N(i);
    }

    public final void R(int i) {
        this.a.g0(i);
    }

    @Override // defpackage.kya
    public final l68 R0() {
        A1();
        return this.a.R0();
    }

    @Override // defpackage.kya
    public final void S(int i) {
        A1();
        Z0(i);
    }

    public final boolean S0() {
        return this.a.z0();
    }

    public final vw3 T() {
        return this.a.l0();
    }

    public final boolean T0() {
        return t1(23) && z0();
    }

    @Override // defpackage.kya
    public final void U(int i, int i2) {
        A1();
        this.a.U(i, i2);
    }

    public final void U0(int i, int i2) {
        this.a.t0(i, i2);
    }

    @Override // defpackage.kya
    public final void V() {
        A1();
        i1();
    }

    public final void V0() {
        this.a.pause();
    }

    public final l68 W() {
        if (t1(16)) {
            return R0();
        }
        return null;
    }

    public final void W0() {
        this.a.prepare();
    }

    @Override // defpackage.kya
    public final PlaybackException X() {
        A1();
        return this.a.X();
    }

    public final void X0() {
        this.a.release();
    }

    @Override // defpackage.kya
    public final void Y(boolean z) {
        A1();
        this.a.Y(z);
    }

    public final void Y0(hya hyaVar) {
        this.a.r0(new vw5(this, hyaVar));
    }

    @Override // defpackage.kya
    public final void Z(int i) {
        A1();
        f1(i);
    }

    public final void Z0(int i) {
        this.a.S(i);
    }

    @Override // defpackage.kya, defpackage.fe9
    public final boolean a() {
        A1();
        return this.a.a();
    }

    @Override // defpackage.kya
    public final long a0() {
        A1();
        return this.a.a0();
    }

    public final void a1(int i, l68 l68Var) {
        this.a.A0(i, l68Var);
    }

    @Override // defpackage.kya
    public final boolean b() {
        A1();
        return this.a.b();
    }

    @Override // defpackage.kya
    public final long b0() {
        A1();
        return this.a.b0();
    }

    public final void b1() {
        this.a.L0();
    }

    @Override // defpackage.kya, defpackage.fe9
    public final long c() {
        A1();
        return this.a.c();
    }

    public final vje c0() {
        return t1(17) ? x0() : t1(16) ? new pza(this) : vje.a;
    }

    public final void c1() {
        this.a.K0();
    }

    @Override // defpackage.kya
    public final wxa d() {
        A1();
        return this.a.d();
    }

    @Override // defpackage.kya
    public final void d0(int i, List list) {
        A1();
        this.a.d0(i, list);
    }

    public final void d1(int i, long j) {
        this.a.r(i, j);
    }

    @Override // defpackage.kya
    public final float e() {
        A1();
        return this.a.e();
    }

    @Override // defpackage.kya
    public final long e0() {
        A1();
        return this.a.e0();
    }

    public final void e1() {
        this.a.E();
    }

    @Override // defpackage.kya
    public final void f(wxa wxaVar) {
        A1();
        this.a.f(wxaVar);
    }

    @Override // defpackage.kya
    public final void f0() {
        A1();
        h1();
    }

    public final void f1(int i) {
        this.a.Z(i);
    }

    @Override // defpackage.kya
    public final void g(float f) {
        A1();
        this.a.g(f);
    }

    @Override // defpackage.kya
    public final void g0(int i) {
        A1();
        R(i);
    }

    public final void g1() {
        this.a.J0();
    }

    @Override // defpackage.kya
    public final int getPlaybackState() {
        A1();
        return this.a.getPlaybackState();
    }

    @Override // defpackage.kya
    public final int getRepeatMode() {
        A1();
        return this.a.getRepeatMode();
    }

    public final void h(List list) {
        this.a.w0(list);
    }

    @Override // defpackage.kya
    public final spe h0() {
        A1();
        return this.a.h0();
    }

    public final void h1() {
        this.a.f0();
    }

    public final void i() {
        this.a.v();
    }

    public final z78 i0() {
        return t1(18) ? N0() : z78.J;
    }

    public final void i1() {
        this.a.V();
    }

    public final cya j() {
        int i;
        PlaybackException playbackExceptionX = X();
        int iO = qa7.o(this);
        eya eyaVarS = am7.s(this.X, s());
        long j = 128;
        int i2 = 0;
        while (true) {
            if (i2 >= eyaVarS.e()) {
                long jP = t1(17) ? qa7.p(p0()) : -1L;
                float f = d().a;
                float f2 = a() ? f : 0.0f;
                Bundle bundle = new Bundle();
                Bundle bundle2 = this.b;
                if (bundle2 != null && !bundle2.isEmpty()) {
                    bundle.putAll(bundle2);
                }
                bundle.putFloat("EXO_SPEED", f);
                l68 l68VarW = W();
                if (l68VarW != null) {
                    String str = l68VarW.a;
                    if (!"".equals(str)) {
                        bundle.putString("androidx.media.PlaybackStateCompat.Extras.KEY_MEDIA_ID", str);
                    }
                }
                boolean zT1 = t1(16);
                long jK = zT1 ? k() : -1L;
                jE0 = zT1 ? e0() : 0L;
                aya ayaVar = new aya();
                ayaVar.h(iO, jK, f2, SystemClock.elapsedRealtime());
                ayaVar.c(j);
                ayaVar.d(jP);
                ayaVar.e(jE0);
                ayaVar.g(bundle);
                for (int i3 = 0; i3 < this.c.size(); i3++) {
                    t33 t33Var = (t33) this.c.get(i3);
                    v1d v1dVar = t33Var.a;
                    if (v1dVar != null && t33Var.h && v1dVar.a == 0 && t33.c(t33Var, this.o, this.X)) {
                        int i4 = t33Var.c;
                        Bundle bundle3 = v1dVar.c;
                        if (i4 != 0) {
                            Bundle bundle4 = new Bundle(bundle3);
                            bundle4.putInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", i4);
                            bundle3 = bundle4;
                        }
                        ci9 ci9Var = new ci9(v1dVar.b, t33Var.f, t33Var.d);
                        ci9Var.i(bundle3);
                        ayaVar.a(ci9Var.c());
                    }
                }
                if (playbackExceptionX != null) {
                    int i5 = playbackExceptionX.a;
                    if (i5 == -110) {
                        i = 8;
                    } else if (i5 == -109) {
                        i = 11;
                    } else if (i5 != -6) {
                        i = 1;
                        if (i5 != -2) {
                            if (i5 != 1) {
                                switch (i5) {
                                    case -107:
                                        i = 9;
                                        break;
                                    case -106:
                                        i = 7;
                                        break;
                                    case -105:
                                        i = 6;
                                        break;
                                    case -104:
                                        i = 5;
                                        break;
                                    case -103:
                                        i = 4;
                                        break;
                                    case -102:
                                        i = 3;
                                        break;
                                    default:
                                        i = 0;
                                        break;
                                }
                            } else {
                                i = 10;
                            }
                        }
                    } else {
                        i = 2;
                    }
                    ayaVar.f(i, playbackExceptionX.getMessage());
                }
                return ayaVar.b();
            }
            int iD = eyaVarS.d(i2);
            if (iD == 1) {
                jE0 = 518;
            } else if (iD == 2) {
                jE0 = PlaybackStateCompat.ACTION_PREPARE;
            } else if (iD == 3) {
                jE0 = 1;
            } else if (iD != 31) {
                switch (iD) {
                    case 5:
                        jE0 = 256;
                        break;
                    case 6:
                    case 7:
                        jE0 = 16;
                        break;
                    case 8:
                    case 9:
                        jE0 = 32;
                        break;
                    case 10:
                        jE0 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
                        break;
                    case 11:
                        jE0 = 8;
                        break;
                    case Protos.Attaches.Attach.PRESENT /* 12 */:
                        jE0 = 64;
                        break;
                    case 13:
                        jE0 = PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
                        break;
                    case Protos.Attaches.Attach.LOCATION /* 14 */:
                        jE0 = 2621440;
                        break;
                    case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        jE0 = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                        break;
                }
            } else {
                jE0 = 240640;
            }
            j |= jE0;
            i2++;
        }
    }

    @Override // defpackage.kya
    public final boolean j0() {
        A1();
        return this.a.j0();
    }

    public final void j1() {
        this.a.D();
    }

    @Override // defpackage.kya, defpackage.fe9
    public final long k() {
        A1();
        return this.a.k();
    }

    @Override // defpackage.kya
    public final z78 k0() {
        A1();
        return this.a.k0();
    }

    public final void k1(int i, boolean z) {
        this.a.H(i, z);
    }

    @Override // defpackage.kya
    public final int l() {
        A1();
        return this.a.l();
    }

    @Override // defpackage.kya
    public final vw3 l0() {
        A1();
        return T();
    }

    public final void l1(boolean z) {
        this.a.q0(z);
    }

    @Override // defpackage.kya
    public final void m(Surface surface) {
        A1();
        this.a.m(surface);
    }

    @Override // defpackage.kya
    public final void m0(k20 k20Var, boolean z) {
        this.a.m0(k20Var, z);
    }

    public final void m1(int i) {
        this.a.I0(i);
    }

    @Override // defpackage.kya
    public final boolean n() {
        A1();
        return this.a.n();
    }

    @Override // defpackage.kya
    public final void n0(z78 z78Var) {
        A1();
        s1(z78Var);
    }

    @Override // defpackage.kya
    public final boolean n1() {
        A1();
        return this.a.n1();
    }

    public final fza o() {
        return new fza(X(), 0, K(), G(), G(), 0, d(), getRepeatMode(), E0(), C(), c0(), 0, t1(18) ? k0() : z78.J, t1(22) ? e() : 0.0f, t1(21) ? F() : k20.g, t1(28) ? l0() : vw3.c, I(), t1(23) ? l() : 0, T0(), u(), 1, v0(), getPlaybackState(), a(), b(), i0(), P0(), a0(), y(), t1(30) ? h0() : spe.b, F0());
    }

    @Override // defpackage.kya
    public final int o0() {
        A1();
        return this.a.o0();
    }

    public final void o1(int i, int i2) {
        this.a.L(i, i2);
    }

    @Override // defpackage.kya
    public final long p() {
        A1();
        return this.a.p();
    }

    @Override // defpackage.kya
    public final int p0() {
        A1();
        return this.a.p0();
    }

    public final void p1(l68 l68Var) {
        this.a.C0(l68Var);
    }

    @Override // defpackage.kya
    public final void pause() {
        A1();
        V0();
    }

    @Override // defpackage.kya
    public final void play() {
        A1();
        this.a.play();
    }

    @Override // defpackage.kya
    public final void prepare() {
        A1();
        W0();
    }

    @Override // defpackage.kya
    public final long q() {
        A1();
        return this.a.q();
    }

    @Override // defpackage.kya
    public final void q0(boolean z) {
        A1();
        l1(z);
    }

    public final void q1(l68 l68Var, long j) {
        this.a.t(l68Var, j);
    }

    @Override // defpackage.kya
    public final void r(int i, long j) {
        A1();
        d1(i, j);
    }

    @Override // defpackage.kya
    public final void r0(hya hyaVar) {
        A1();
        Y0(hyaVar);
    }

    public final void r1(float f) {
        this.a.setPlaybackSpeed(f);
    }

    @Override // defpackage.kya
    public final void release() {
        A1();
        X0();
    }

    @Override // defpackage.kya
    public final eya s() {
        A1();
        return this.a.s();
    }

    @Override // defpackage.kya
    public final void s0(List list, int i, int i2) {
        A1();
        this.a.s0(list, i, i2);
    }

    public final void s1(z78 z78Var) {
        this.a.n0(z78Var);
    }

    @Override // defpackage.kya
    public final void seekTo(long j) {
        A1();
        this.a.seekTo(j);
    }

    @Override // defpackage.kya
    public final void setPlaybackSpeed(float f) {
        A1();
        r1(f);
    }

    @Override // defpackage.kya
    public final void setRepeatMode(int i) {
        A1();
        u1(i);
    }

    @Override // defpackage.kya
    public final void stop() {
        A1();
        x1();
    }

    @Override // defpackage.kya
    public final void t(l68 l68Var, long j) {
        A1();
        q1(l68Var, j);
    }

    @Override // defpackage.kya
    public final void t0(int i, int i2) {
        A1();
        U0(i, i2);
    }

    @Override // defpackage.kya
    public final boolean t1(int i) {
        A1();
        return this.a.t1(i);
    }

    @Override // defpackage.kya
    public final boolean u() {
        A1();
        return this.a.u();
    }

    @Override // defpackage.kya
    public final void u0(int i, int i2, int i3) {
        A1();
        this.a.u0(i, i2, i3);
    }

    public final void u1(int i) {
        this.a.setRepeatMode(i);
    }

    @Override // defpackage.kya
    public final void v() {
        A1();
        i();
    }

    @Override // defpackage.kya
    public final int v0() {
        A1();
        return this.a.v0();
    }

    public final void v1(boolean z) {
        this.a.w(z);
    }

    @Override // defpackage.kya
    public final void w(boolean z) {
        A1();
        v1(z);
    }

    @Override // defpackage.kya
    public final void w0(List list) {
        A1();
        h(list);
    }

    public final void w1(mpe mpeVar) {
        this.a.Q(mpeVar);
    }

    @Override // defpackage.kya
    public final int x() {
        A1();
        return this.a.x();
    }

    @Override // defpackage.kya
    public final vje x0() {
        A1();
        return this.a.x0();
    }

    public final void x1() {
        this.a.stop();
    }

    @Override // defpackage.kya
    public final long y() {
        A1();
        return this.a.y();
    }

    public final mpe y0() {
        return this.a.F0();
    }

    @Override // defpackage.kya
    public final boolean y1() {
        A1();
        return this.a.y1();
    }

    @Override // defpackage.kya
    public final void z(hya hyaVar) {
        A1();
        this.a.z(new vw5(this, hyaVar));
    }

    @Override // defpackage.kya
    public final boolean z0() {
        A1();
        return S0();
    }

    @Override // defpackage.kya
    public final Looper z1() {
        return this.a.z1();
    }
}
