package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.View;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import ru.ok.messages.video.fetcher.FetcherException;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class fd9 extends u2 implements kf9, fe9, a9f, p98, o98 {
    public final tf4 A0;
    public vo8 B0;
    public o10 C0;
    public p7f D0;
    public n10 E0;
    public d1c F0;
    public pn1 G0;
    public c97 H0;
    public c97 I0;
    public c97 J0;
    public long K0;
    public long L0;
    public boolean M0;
    public final mbe X;
    public final oa7 Y;
    public final r10 Z;
    public final q98 c;
    public final l8f o;
    public final to8 w0;
    public final g2b x0;
    public final ed9 y0;
    public final g15 z0;

    /* JADX WARN: Multi-variable type inference failed */
    public fd9(lf9 lf9Var, q98 q98Var, l8f l8fVar, mbe mbeVar, oa7 oa7Var, r10 r10Var, to8 to8Var, g2b g2bVar, ed9 ed9Var, g15 g15Var, tf4 tf4Var, boolean z, boolean z2) {
        super(0, lf9Var);
        this.c = q98Var;
        this.o = l8fVar;
        this.X = mbeVar;
        this.Y = oa7Var;
        this.Z = r10Var;
        this.w0 = to8Var;
        this.x0 = g2bVar;
        this.y0 = ed9Var;
        this.z0 = g15Var;
        this.A0 = tf4Var;
        o7f o7fVar = new o7f();
        al7 al7Var = (al7) q98Var;
        o7fVar.e = al7Var.k();
        o7fVar.a = z;
        o7fVar.d = z2;
        this.D0 = new p7f(o7fVar);
        ((v2) lf9Var).t(this);
        al7Var.e = this;
    }

    @Override // defpackage.fe9
    public final boolean B0(int i, KeyEvent keyEvent) {
        fd9 fd9Var;
        boolean zC2 = c2();
        q98 q98Var = this.c;
        if (zC2 || !((al7) q98Var).k()) {
            al7 al7Var = (al7) q98Var;
            if (al7Var.f != null) {
                s98 s98Var = al7Var.c;
                s98Var.getClass();
                t98 t98Var = t98.c;
                t98 t98Var2 = al7Var.a;
                if (((t98Var2 == t98Var && s98Var.p()) || t98Var2 == t98.b) && (((fd9Var = s98Var.y0.F0) == null || !fd9Var.a()) && !s98Var.Z.c.x)) {
                    if (i != 24 && i != 25) {
                        return false;
                    }
                    oa7 oa7Var = this.Y;
                    if (oa7Var.get() != null) {
                        ((bd) oa7Var.get()).f("ENABLE_VIDEO_AUTO_PLAY_SOUND_BY_VOLUME_BUTTON");
                    }
                    al7Var.s(1.0f);
                    o7f o7fVarA = this.D0.a();
                    o7fVarA.e = true;
                    p7f p7fVar = new p7f(o7fVarA);
                    this.D0 = p7fVar;
                    ((lf9) ((ge9) this.b)).d(p7fVar);
                    d1c d1cVar = this.F0;
                    if (d1cVar != null) {
                        oa7 oa7Var2 = (oa7) d1cVar.e;
                        if (oa7Var2.get() != null) {
                            ((bd) oa7Var2.get()).d(1, "SWITCH_AUDIO_MODE");
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.p98
    public final void D1(Throwable th) {
        udd.n("fd9", "onPlaybackError");
        d1c d1cVar = this.F0;
        if (d1cVar != null) {
            d1cVar.d(th);
        }
        o7f o7fVarA = this.D0.a();
        o7fVarA.b = false;
        o7fVarA.c = false;
        p7f p7fVar = new p7f(o7fVarA);
        this.D0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        ed9 ed9Var = this.y0;
        if (ed9Var == null) {
            return;
        }
        n10 n10Var = this.E0;
        if (n10Var != null) {
            String str = n10Var.h;
            if (!r1g.p(str)) {
                ed9Var.g(str);
                return;
            }
        }
        ed9Var.Y(th);
    }

    @Override // defpackage.fe9
    public final void F1() {
        d1c d1cVar = this.F0;
        if (d1cVar == null) {
            return;
        }
        String str = d1cVar.b == 2 ? "message" : "viewer";
        oa7 oa7Var = (oa7) d1cVar.e;
        if (oa7Var.get() != null) {
            ((bd) oa7Var.get()).g("ACTION_PIP_OPEN", str);
        }
        e2();
    }

    @Override // defpackage.a9f
    public final void G(Surface surface) {
        ((al7) this.c).q(surface);
    }

    @Override // defpackage.kf9
    public final void H1() {
        udd.q("fd9", "onPauseClick");
        pause();
        ed9 ed9Var = this.y0;
        if (ed9Var != null) {
            ed9Var.q(true);
        }
        f2(true);
    }

    @Override // defpackage.kf9
    public final void I1() {
        udd.q("fd9", "onPipClick");
        ed9 ed9Var = this.y0;
        if (ed9Var != null) {
            ed9Var.m();
        }
        f2(true);
    }

    @Override // defpackage.kf9
    public final void J1() {
        udd.q("fd9", "onFullScreenClick");
        ed9 ed9Var = this.y0;
        if (ed9Var != null) {
            ed9Var.r();
        }
        f2(false);
    }

    @Override // defpackage.p98
    public final void K() {
        udd.q("fd9", "onTrackChanged");
        n2();
        o7f o7fVarA = this.D0.a();
        o7fVarA.r = c2();
        o7fVarA.j = ((al7) this.c).f();
        p7f p7fVar = new p7f(o7fVarA);
        this.D0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        ed9 ed9Var = this.y0;
        if (ed9Var != null) {
            ed9Var.K();
        }
    }

    @Override // defpackage.a9f
    public final int M0() {
        if (b2()) {
            return ((al7) this.c).g();
        }
        return 0;
    }

    @Override // defpackage.p98
    public final void P(int i, int i2, int i3) {
        ((lf9) ((ge9) this.b)).a(i, i2);
        ed9 ed9Var = this.y0;
        if (ed9Var != null) {
            ed9Var.P(i, i2, i3);
        }
    }

    @Override // defpackage.a9f
    public final int R() {
        if (b2()) {
            return ((al7) this.c).i();
        }
        return 0;
    }

    @Override // defpackage.kf9
    public final void S0() {
        udd.q("fd9", "onPlayClick");
        d1c d1cVar = this.F0;
        if (d1cVar != null) {
            udd.q("d1c", "sendVideoPlayToggleStat");
            d1cVar.e(null, "play_toggle");
        }
        q98 q98Var = this.c;
        ((al7) q98Var).n();
        q98Var.getClass();
        ed9 ed9Var = this.y0;
        if (ed9Var != null) {
            ed9Var.q(true);
        }
        f2(false);
    }

    @Override // defpackage.kf9
    public final void T() {
        udd.n("fd9", "onVideoViewClick");
        ed9 ed9Var = this.y0;
        if (ed9Var == null) {
            return;
        }
        ed9Var.T();
    }

    @Override // defpackage.kf9
    public final void V0() {
        udd.q("fd9", "onCloseClick");
        ed9 ed9Var = this.y0;
        if (ed9Var == null) {
            return;
        }
        ed9Var.H();
    }

    @Override // defpackage.kf9
    public final void W() {
        udd.n("fd9", "onVideoViewLongClick");
        ed9 ed9Var = this.y0;
        if (ed9Var == null) {
            return;
        }
        ed9Var.W();
    }

    @Override // defpackage.p98
    public final void W0() {
        udd.q("fd9", "onMediaPlayerControllerDetach");
        e2();
    }

    @Override // defpackage.fe9
    public final void X0() {
        if (this.F0 == null) {
            return;
        }
        al7 al7Var = (al7) this.c;
        al7Var.m();
        d1c d1cVar = this.F0;
        String str = d1cVar.b == 2 ? "message" : "pip";
        oa7 oa7Var = (oa7) d1cVar.e;
        if (oa7Var.get() != null) {
            ((bd) oa7Var.get()).g("ACTION_FULLSCREEN_OPEN", str);
        }
        e2();
        if (b2()) {
            al7Var.q(null);
        }
    }

    @Override // defpackage.kf9
    public final void Y0(long j) {
        q98 q98Var = this.c;
        ((al7) q98Var).p(j);
        o7f o7fVarA = this.D0.a();
        al7 al7Var = (al7) q98Var;
        o7fVarA.k = al7Var.e();
        o7fVarA.l = al7Var.c();
        o7fVarA.q = null;
        o7fVarA.p = null;
        p7f p7fVar = new p7f(o7fVarA);
        this.D0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
    }

    @Override // defpackage.kf9
    public final void Z0() {
        this.M0 = true;
        m2();
        l2();
    }

    public final void Z1(o10 o10Var, long j, vo8 vo8Var, int i, boolean z) {
        int i2 = 0;
        q98 q98Var = this.c;
        ((al7) q98Var).j = z;
        udd.p("fd9", "Bind attach %s", o10Var.q);
        this.M0 = false;
        this.L0 = System.currentTimeMillis();
        tic.b(this.G0);
        m2();
        l2();
        tic.b(this.J0);
        this.C0 = o10Var;
        this.K0 = j;
        n10 n10Var = ete.L(o10Var) ? o10Var.j.d.d : o10Var.d;
        this.E0 = n10Var;
        this.B0 = vo8Var;
        ge9 ge9Var = (ge9) this.b;
        if (n10Var == null) {
            d2(new FetcherException(11, "Video is null"));
            o7f o7fVarA = this.D0.a();
            o7fVarA.b = false;
            o7fVarA.c = false;
            o7fVarA.h = false;
            p7f p7fVar = new p7f(o7fVarA);
            this.D0 = p7fVar;
            ((lf9) ge9Var).d(p7fVar);
            return;
        }
        final boolean zO = ete.O(this.x0, n10Var);
        if (zO) {
            tic.b(this.J0);
            nu9 nu9VarN = ms9.l(1L, TimeUnit.SECONDS).n(de.a());
            c97 c97Var = new c97(new bd9(this, 3), new dd9(i2), z3d.i);
            nu9VarN.a(c97Var);
            this.J0 = c97Var;
        }
        final Uri uriA = this.Z.a(o10Var);
        o2(new rf3() { // from class: cd9
            @Override // defpackage.rf3
            public final void accept(Object obj) {
                o7f o7fVar = (o7f) obj;
                fd9 fd9Var = this.a;
                o7fVar.e = ((al7) fd9Var.c).k();
                o7fVar.f = false;
                n10 n10Var2 = fd9Var.E0;
                o7fVar.g = n10Var2.g;
                o7fVar.h = ete.Z(fd9Var.x0, n10Var2);
                o7fVar.i = zO;
                n10 n10Var3 = fd9Var.E0;
                o7fVar.j = n10Var3.c;
                o7fVar.k = n10Var3.k;
                o7fVar.n = null;
                o7fVar.o = n10Var3;
                o7fVar.p = null;
                o7fVar.q = uriA;
                fd9Var.c2();
                o7fVar.s = true;
                o7fVar.t = false;
                o7fVar.r = true;
            }
        });
        o7f o7fVarA2 = this.D0.a();
        o7fVarA2.p = null;
        o7fVarA2.q = null;
        p7f p7fVar2 = new p7f(o7fVarA2);
        this.D0 = p7fVar2;
        ((lf9) ge9Var).d(p7fVar2);
        q98Var.getClass();
        n10 n10Var2 = this.E0;
        this.F0 = new d1c(n10Var2.a, i, n10Var2.i, this.Y);
        if (zO) {
            return;
        }
        i2();
    }

    @Override // defpackage.u2, defpackage.kya, defpackage.fe9
    public final boolean a() {
        if (b2()) {
            return ((al7) this.c).j();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List a2() {
        /*
            r8 = this;
            q98 r8 = r8.c
            al7 r8 = (defpackage.al7) r8
            u2f r0 = r8.f
            if (r0 != 0) goto Le
            java.util.List r8 = java.util.Collections.emptyList()
            goto L78
        Le:
            n35 r8 = r8.b
            kv2 r8 = r8.b
            java.lang.Object r0 = r8.b
            tgd r0 = (defpackage.tgd) r0
            r0.Z1()
            m45 r0 = r0.c
            r0.s2()
            txa r0 = r0.o1
            ope r0 = r0.i
            java.lang.Object r0 = r0.X
            f55[] r0 = (defpackage.f55[]) r0
            int r1 = r0.length
            r2 = 0
            r3 = 0
            r4 = r2
        L2a:
            if (r3 >= r1) goto L4b
            if (r3 < r1) goto L30
        L2e:
            r5 = r2
            goto L3b
        L30:
            r5 = r0[r3]
            boolean r6 = r5 instanceof defpackage.f55
            if (r6 != 0) goto L37
            goto L2e
        L37:
            vu5 r5 = r5.j()
        L3b:
            if (r5 != 0) goto L3e
            goto L48
        L3e:
            java.lang.String r6 = r5.A0
            int r6 = defpackage.b49.g(r6)
            r7 = 2
            if (r6 != r7) goto L48
            r4 = r5
        L48:
            int r3 = r3 + 1
            goto L2a
        L4b:
            if (r4 != 0) goto L52
            java.util.List r8 = java.util.Collections.emptyList()
            goto L78
        L52:
            java.lang.Object r8 = r8.o
            java.util.List r8 = (java.util.List) r8
            java.util.Iterator r8 = r8.iterator()
        L5a:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r8.next()
            poe r0 = (defpackage.poe) r0
            ooe r1 = r0.a
            boolean r1 = defpackage.kv2.e(r1, r4)
            if (r1 == 0) goto L5a
            r2 = r0
        L6f:
            if (r2 != 0) goto L76
            java.util.List r8 = java.util.Collections.emptyList()
            goto L78
        L76:
            java.util.List r8 = r2.b
        L78:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd9.a2():java.util.List");
    }

    public final boolean b2() {
        return ((al7) this.c).g == this;
    }

    @Override // defpackage.kya, defpackage.fe9
    public final long c() {
        if (b2()) {
            return ((al7) this.c).f();
        }
        return 0L;
    }

    @Override // defpackage.fe9
    public final boolean c0() {
        if (!b2()) {
            return false;
        }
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
        udd.q("fd9", "onMediaPlayerControllerOwnerChanged");
        if (this.C0 == null) {
            return;
        }
        g2();
        this.c.getClass();
        h2();
        o();
    }

    public final boolean c2() {
        m10 m10Var;
        n10 n10Var = this.E0;
        return !(n10Var == null || (m10Var = n10Var.l) == null || !m10Var.d) || ((al7) this.c).d() == ooe.y0;
    }

    @Override // defpackage.p98
    public final void d1() {
        udd.n("fd9", "onVolumeChange");
        o7f o7fVarA = this.D0.a();
        o7fVarA.e = ((al7) this.c).k();
        p7f p7fVar = new p7f(o7fVarA);
        this.D0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
    }

    public final void d2(Throwable th) {
        n10 n10Var;
        d1c d1cVar = this.F0;
        if (d1cVar != null) {
            d1cVar.d(th);
        }
        o7f o7fVarA = this.D0.a();
        o7fVarA.b = false;
        o7fVarA.c = false;
        p7f p7fVar = new p7f(o7fVarA);
        this.D0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        ed9 ed9Var = this.y0;
        if (ed9Var == null || (n10Var = this.E0) == null) {
            return;
        }
        String str = n10Var.h;
        if (this.o.a(th) || this.E0 == null || r1g.p(str)) {
            ed9Var.Y(th);
        } else {
            ed9Var.g(str);
        }
    }

    @Override // defpackage.kf9
    public final void e1() {
        udd.n("fd9", "onSettingsClick");
        ed9 ed9Var = this.y0;
        if (ed9Var == null) {
            return;
        }
        ed9Var.M();
    }

    public final void e2() {
        if (b2()) {
            this.c.getClass();
            h2();
            g2();
        }
    }

    @Override // defpackage.a9f
    public final void f1() {
        if (b2()) {
            q98 q98Var = this.c;
            if (((al7) q98Var).j()) {
                q98Var.getClass();
                h2();
            }
        }
    }

    public final void f2(boolean z) {
        vo8 vo8Var;
        o10 o10Var;
        if (!((al7) this.c).c.p() || (vo8Var = this.B0) == null || (o10Var = this.C0) == null) {
            return;
        }
        to8 to8Var = this.w0;
        to8Var.getClass();
        to8Var.t(vo8Var, o10Var.q, new cz0(z, 11));
    }

    @Override // defpackage.kf9
    public final void g1() {
        udd.q("fd9", "onSoundClick");
        if (c2()) {
            ((r4a) this.z0).c(new HandledException(new IllegalStateException("Receive onSoundClick but video is muted")), true);
            return;
        }
        al7 al7Var = (al7) this.c;
        if (al7Var.k()) {
            al7Var.s(0.0f);
        } else {
            al7Var.s(1.0f);
        }
        boolean zK = al7Var.k();
        oa7 oa7Var = this.Y;
        if (oa7Var.get() != null) {
            ((bd) oa7Var.get()).d(zK ? 1 : 0, "VIDEO_AUTO_PLAY_SOUND_CLICK");
        }
    }

    public final void g2() {
        o10 o10Var;
        vo8 vo8Var;
        udd.q("fd9", "saveVideoPosition");
        if (c0()) {
            return;
        }
        long jK = k();
        long jC = c();
        if ((jK <= 0 && jC <= 0) || (o10Var = this.C0) == null || (vo8Var = this.B0) == null) {
            return;
        }
        boolean zC0 = c0();
        to8 to8Var = this.w0;
        to8Var.getClass();
        to8Var.t(vo8Var, o10Var.q, new so8(jK, jC, zC0));
    }

    @Override // defpackage.p98
    public final void h() {
        udd.q("fd9", "onVideoPaused");
        m2();
        l2();
        tic.b(this.J0);
        o7f o7fVarA = this.D0.a();
        o7fVarA.b = false;
        o7fVarA.c = false;
        o7fVarA.a = true;
        p7f p7fVar = new p7f(o7fVarA);
        this.D0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        ed9 ed9Var = this.y0;
        if (ed9Var != null) {
            ed9Var.h();
            ed9Var.q(true);
        }
    }

    public final void h2() {
        lf9 lf9Var;
        BitmapDrawable bitmapDrawableE;
        int i = 2;
        int i2 = 1;
        int i3 = 0;
        udd.q("fd9", "saveVideoScreenShot");
        if (this.C0 == null || c0()) {
            return;
        }
        long jK = k();
        long jC = c();
        if (jK > 0 || jC > 0) {
            o10 o10Var = this.C0;
            r10 r10Var = this.Z;
            HashMap map = r10Var.d;
            String str = o10Var.q;
            if (map.containsKey(str) && Math.abs(((Number) map.get(str)).longValue() - jK) <= 50) {
                return;
            }
            vf4 vf4VarB = this.A0.b();
            vf4VarB.getClass();
            if (vf4VarB == vf4.c || (bitmapDrawableE = (lf9Var = (lf9) ((ge9) this.b)).e()) == null) {
                return;
            }
            o10 o10Var2 = this.C0;
            Bitmap bitmap = bitmapDrawableE.getBitmap();
            r10Var.d.put(o10Var2.q, Long.valueOf(jK));
            b00 b00Var = r10Var.b;
            b00Var.getClass();
            mhd mhdVar = new mhd(new mhd(new mv9(1, new xz(b00Var, o10Var2, bitmap, i3)).h(new pv0(24)).m(b00Var.e).i(((nbe) b00Var.a).b()), new zz(b00Var, o10Var2, i3), i), new a00(b00Var), i2);
            n83 n83Var = b00Var.f;
            Objects.requireNonNull(n83Var);
            rgc rgcVar = new rgc(5, n83Var);
            pn1 pn1Var = new pn1(new afc(r10Var, o10Var2), 2, z3d.k);
            Objects.requireNonNull(pn1Var, "observer is null");
            try {
                mhdVar.k(new ud(pn1Var, 15, rgcVar));
                r10Var.h.a(pn1Var);
                o7f o7fVarA = this.D0.a();
                o7fVarA.p = bitmapDrawableE;
                p7f p7fVar = new p7f(o7fVarA);
                this.D0 = p7fVar;
                lf9Var.d(p7fVar);
            } catch (NullPointerException e) {
                throw e;
            } catch (Throwable th) {
                ek8.a0(th);
                NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
                nullPointerException.initCause(th);
                throw nullPointerException;
            }
        }
    }

    @Override // defpackage.p98
    public final void i() {
        udd.q("fd9", "onVideoPlay");
        q98 q98Var = this.c;
        boolean zJ = ((al7) q98Var).j();
        o7f o7fVarA = this.D0.a();
        o7fVarA.b = zJ;
        p7f p7fVar = new p7f(o7fVarA);
        this.D0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        if (zJ) {
            k2();
            q98Var.getClass();
            j2();
        }
        ed9 ed9Var = this.y0;
        if (ed9Var == null) {
            return;
        }
        ed9Var.i();
    }

    @Override // defpackage.p98
    public final void i0() {
        udd.n("fd9", "onRenderedFirstFrame");
        d1c d1cVar = this.F0;
        if (d1cVar != null) {
            long j = this.L0;
            d1cVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            d1cVar.e(Long.valueOf(jCurrentTimeMillis), "first_frame");
            udd.p("d1c", "sendVideoFirstFrameStat: %d", Long.valueOf(jCurrentTimeMillis));
            d1cVar.e(null, "play");
        }
        j1();
    }

    @Override // defpackage.a9f
    public final int i1() {
        if (b2()) {
            return ((al7) this.c).h();
        }
        return 0;
    }

    public final void i2() {
        tic.b(this.G0);
        if (this.C0 == null || this.B0 == null) {
            return;
        }
        o7f o7fVarA = this.D0.a();
        o7fVarA.c = true;
        o7fVarA.b = ((al7) this.c).j;
        p7f p7fVar = new p7f(o7fVarA);
        this.D0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        phd phdVarC = this.o.c(this.C0, this.K0, this.B0.c);
        nbe nbeVar = (nbe) this.X;
        yhd yhdVarI = phdVarC.m(nbeVar.a()).i(nbeVar.b());
        pn1 pn1Var = new pn1(new bd9(this, 1), 2, new bd9(this, 2));
        yhdVarI.k(pn1Var);
        this.G0 = pn1Var;
    }

    @Override // defpackage.a9f
    public final int j() {
        u2f u2fVar;
        if (b2() && (u2fVar = ((al7) this.c).f) != null) {
            return u2fVar.j();
        }
        return 0;
    }

    @Override // defpackage.p98
    public final void j1() {
        udd.n("fd9", "onPlaybackPrepared");
        q98 q98Var = this.c;
        boolean zJ = ((al7) q98Var).j();
        o7f o7fVarA = this.D0.a();
        o7fVarA.b = zJ;
        o7fVarA.t = true;
        o7fVarA.c = false;
        p7f p7fVar = new p7f(o7fVarA);
        this.D0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        if (zJ) {
            k2();
            q98Var.getClass();
            j2();
        }
    }

    public final void j2() {
        l2();
        if (this.D0.a) {
            nu9 nu9VarN = ms9.l(2L, TimeUnit.SECONDS).n(de.a());
            c97 c97Var = new c97(new bd9(this, 0), new be8(29), z3d.i);
            nu9VarN.a(c97Var);
            this.I0 = c97Var;
        }
    }

    @Override // defpackage.u2, defpackage.kya, defpackage.fe9
    public final long k() {
        if (b2()) {
            return ((al7) this.c).e();
        }
        return 0L;
    }

    @Override // defpackage.fe9
    public final void k1(boolean z) {
        if (z != this.D0.a) {
            o7f o7fVarA = this.D0.a();
            o7fVarA.a = z;
            p7f p7fVar = new p7f(o7fVarA);
            this.D0 = p7fVar;
            ((lf9) ((ge9) this.b)).d(p7fVar);
            ed9 ed9Var = this.y0;
            if (ed9Var != null) {
                ed9Var.q(z);
            }
        }
        if (!z) {
            l2();
        } else if (this.D0.b) {
            this.c.getClass();
            j2();
        }
    }

    public final void k2() {
        m2();
        if (this.M0) {
            return;
        }
        nu9 nu9VarN = ms9.l(100L, TimeUnit.MILLISECONDS).n(de.a());
        c97 c97Var = new c97(new bd9(this, 4), new dd9(1), z3d.i);
        nu9VarN.a(c97Var);
        this.H0 = c97Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fe9
    public final void l1(boolean z) {
        udd.q("fd9", "Release");
        d1c d1cVar = this.F0;
        if (d1cVar != null) {
            udd.p("d1c", "sendVideoStopStat userAction: %s", Boolean.valueOf(z));
            d1cVar.e(z ? "user" : "scroll", "stop");
        }
        tic.b(this.G0);
        m2();
        l2();
        tic.b(this.J0);
        e2();
        this.C0 = null;
        this.B0 = null;
        this.F0 = null;
        this.K0 = 0L;
        this.M0 = false;
        if (b2()) {
            q98 q98Var = this.c;
            q98Var.getClass();
            al7 al7Var = (al7) q98Var;
            al7Var.t();
            al7Var.e = null;
            al7Var.q(null);
            al7Var.g = null;
        }
        lf9 lf9Var = (lf9) ((ge9) this.b);
        ((Set) ((v2) lf9Var).a).remove(this);
        lf9Var.release();
    }

    public final void l2() {
        tic.b(this.I0);
    }

    @Override // defpackage.kf9
    public final void m1(int i) {
        this.M0 = false;
        long j = i;
        q98 q98Var = this.c;
        al7 al7Var = (al7) q98Var;
        al7Var.p(j);
        o7f o7fVarA = this.D0.a();
        al7 al7Var2 = (al7) q98Var;
        o7fVarA.k = al7Var2.e();
        o7fVarA.l = al7Var2.c();
        o7fVarA.q = null;
        o7fVarA.p = null;
        p7f p7fVar = new p7f(o7fVarA);
        this.D0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        if (al7Var.j()) {
            k2();
            q98Var.getClass();
            j2();
        }
    }

    public final void m2() {
        tic.b(this.H0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n2() {
        /*
            r3 = this;
            q98 r0 = r3.c
            r1 = r0
            al7 r1 = (defpackage.al7) r1
            u2f r2 = r1.f
            if (r2 != 0) goto Le
            java.util.List r1 = java.util.Collections.emptyList()
            goto L16
        Le:
            n35 r1 = r1.b
            kv2 r1 = r1.b
            java.lang.Object r1 = r1.o
            java.util.List r1 = (java.util.List) r1
        L16:
            int r1 = r1.size()
            r2 = 1
            if (r1 <= r2) goto L40
            r0.getClass()
            al7 r0 = (defpackage.al7) r0
            u2f r1 = r0.f
            if (r1 != 0) goto L29
            poe r0 = defpackage.poe.c
            goto L31
        L29:
            n35 r0 = r0.b
            kv2 r0 = r0.b
            poe r0 = r0.j()
        L31:
            poe r1 = defpackage.poe.c
            if (r0 == r1) goto L40
            ooe r0 = r0.a
            int r1 = r0.o
            int r0 = r0.X
            qjb r0 = defpackage.ete.W(r1, r0)
            goto L41
        L40:
            r0 = 0
        L41:
            p7f r1 = r3.D0
            o7f r1 = r1.a()
            r2 = 0
            r1.f = r2
            r1.m = r0
            p7f r0 = new p7f
            r0.<init>(r1)
            r3.D0 = r0
            java.lang.Object r3 = r3.b
            ge9 r3 = (defpackage.ge9) r3
            lf9 r3 = (defpackage.lf9) r3
            r3.d(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd9.n2():void");
    }

    @Override // defpackage.p98
    public final void o() {
        udd.n("fd9", "onPlaybackEnded");
        m2();
        l2();
        o7f o7fVarA = this.D0.a();
        o7fVarA.b = false;
        o7fVarA.c = false;
        o7fVarA.a = true;
        p7f p7fVar = new p7f(o7fVarA);
        this.D0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
        ed9 ed9Var = this.y0;
        if (ed9Var == null) {
            return;
        }
        ed9Var.X();
    }

    public final void o2(rf3 rf3Var) {
        o7f o7fVarA = this.D0.a();
        rf3Var.accept(o7fVarA);
        p7f p7fVar = new p7f(o7fVarA);
        this.D0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
    }

    @Override // defpackage.u2, defpackage.kya
    public final void pause() {
        udd.n("fd9", "Pause");
        if (b2()) {
            d1c d1cVar = this.F0;
            q98 q98Var = this.c;
            if (d1cVar != null) {
                long jE = ((al7) q98Var).e();
                d1cVar.getClass();
                long j = jE > 0 ? jE / 1000 : 0L;
                udd.p("d1c", "sendVideoPauseStat: %d", Long.valueOf(j));
                d1cVar.e(Long.valueOf(j), "pause");
            }
            ((al7) q98Var).m();
            q98Var.getClass();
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

    @Override // defpackage.p98
    public final void y0() {
        udd.n("fd9", "onPlaybackBuffering");
        o7f o7fVarA = this.D0.a();
        o7fVarA.c = true;
        p7f p7fVar = new p7f(o7fVarA);
        this.D0 = p7fVar;
        ((lf9) ((ge9) this.b)).d(p7fVar);
    }
}
