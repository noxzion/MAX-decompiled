package defpackage;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public final class y3c extends taf implements q4c {
    public static final /* synthetic */ k77[] N0 = {new hc9(y3c.class, "longClickJob", "getLongClickJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, y3c.class, "startRecordJob", "getStartRecordJob()Lkotlinx/coroutines/Job;")};
    public final grd A0;
    public final t0c B0;
    public final grd C0;
    public final t0c D0;
    public final t0c E0;
    public final pj5 F0;
    public final l05 G0;
    public final l05 H0;
    public final r7e I0;
    public volatile AudioFocusRequest J0;
    public volatile qod K0;
    public final e3 L0;
    public final e3 M0;
    public long X;
    public long Y;
    public final t97 Z;
    public final z2c b;
    public final h3c c;
    public final qz0 o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    public y3c(z2c z2cVar, h3c h3cVar, t97 t97Var, r7e r7eVar, r7e r7eVar2) {
        xuf xufVar = xuf.a;
        qz0 qz0Var = (qz0) xufVar.getAccessor().c(qz0.class);
        r7e r7eVarD = xufVar.getAccessor().d(pae.class);
        r7e r7eVarD2 = xufVar.getAccessor().d(Context.class);
        this.b = z2cVar;
        this.c = h3cVar;
        this.o = qz0Var;
        this.Z = r7eVarD;
        this.w0 = r7eVarD2;
        this.x0 = t97Var;
        this.y0 = r7eVar;
        this.z0 = r7eVar2;
        grd grdVarA = hrd.a(null);
        this.A0 = grdVarA;
        t0c t0cVar = new t0c(grdVarA);
        this.B0 = t0cVar;
        grd grdVarA2 = hrd.a(null);
        this.C0 = grdVarA2;
        this.D0 = new t0c(grdVarA2);
        o60 o60Var = (o60) r7eVar2.getValue();
        this.E0 = o60Var != null ? o60Var.c : null;
        this.F0 = ((e40) ((bh7) r7eVar.getValue())).g;
        this.G0 = new l05(0);
        this.H0 = new l05(0);
        this.I0 = new r7e(new u5b(7, this));
        this.L0 = hwf.t();
        this.M0 = hwf.t();
        ez3.N(ez3.J(new ck5(new ik5(t0cVar, 2), new i3c(this, null), 5), ((n3a) ((pae) r7eVarD.getValue())).a()), this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object q(defpackage.y3c r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof defpackage.q3c
            if (r0 == 0) goto L13
            r0 = r6
            q3c r0 = (defpackage.q3c) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            q3c r0 = new q3c
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            y3c r5 = r0.o
            defpackage.wx3.H(r6)
            goto L53
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            defpackage.wx3.H(r6)
            t97 r6 = r5.Z
            java.lang.Object r6 = r6.getValue()
            pae r6 = (defpackage.pae) r6
            n3a r6 = (defpackage.n3a) r6
            zr7 r6 = r6.c()
            r3c r2 = new r3c
            r2.<init>(r5, r4)
            r0.o = r5
            r0.Z = r3
            java.lang.Object r6 = defpackage.xs7.U(r6, r2, r0)
            if (r6 != r1) goto L53
            goto L64
        L53:
            r5.B()
            o3c r6 = new o3c
            r0 = 3
            r1 = 0
            r6.<init>(r0, r1, r1)
            grd r5 = r5.A0
            r5.m(r4, r6)
            jue r1 = defpackage.jue.a
        L64:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y3c.q(y3c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object r(defpackage.y3c r6, defpackage.z2c r7, long r8, byte[] r10, kotlin.coroutines.Continuation r11) {
        /*
            r6.getClass()
            java.lang.String r0 = "Media for "
            boolean r1 = r11 instanceof defpackage.t3c
            if (r1 == 0) goto L18
            r1 = r11
            t3c r1 = (defpackage.t3c) r1
            int r2 = r1.w0
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r1.w0 = r2
            goto L1d
        L18:
            t3c r1 = new t3c
            r1.<init>(r6, r11)
        L1d:
            java.lang.Object r11 = r1.Y
            pu3 r2 = defpackage.pu3.a
            int r3 = r1.w0
            jue r4 = defpackage.jue.a
            r5 = 1
            if (r3 == 0) goto L3d
            if (r3 != r5) goto L35
            z2c r7 = r1.X
            y3c r6 = r1.o
            defpackage.wx3.H(r11)     // Catch: java.lang.Throwable -> L32
            goto L67
        L32:
            r7 = move-exception
            goto Lab
        L35:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3d:
            defpackage.wx3.H(r11)
            int r11 = r7.ordinal()     // Catch: java.lang.Throwable -> L32
            if (r11 == 0) goto L54
            if (r11 != r5) goto L4e
            r4c r11 = new r4c     // Catch: java.lang.Throwable -> L32
            r11.<init>(r8, r10)     // Catch: java.lang.Throwable -> L32
            goto L56
        L4e:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L32
            r7.<init>()     // Catch: java.lang.Throwable -> L32
            throw r7     // Catch: java.lang.Throwable -> L32
        L54:
            s4c r11 = defpackage.s4c.a     // Catch: java.lang.Throwable -> L32
        L56:
            u4c r8 = r6.v()     // Catch: java.lang.Throwable -> L32
            r1.o = r6     // Catch: java.lang.Throwable -> L32
            r1.X = r7     // Catch: java.lang.Throwable -> L32
            r1.w0 = r5     // Catch: java.lang.Throwable -> L32
            java.lang.Object r11 = r8.g(r11, r1)     // Catch: java.lang.Throwable -> L32
            if (r11 != r2) goto L67
            goto Lc9
        L67:
            o2 r11 = (defpackage.o2) r11     // Catch: java.lang.Throwable -> L32
            if (r11 != 0) goto L9b
            java.lang.Class r8 = r6.getClass()     // Catch: java.lang.Throwable -> L32
            java.lang.String r8 = r8.getName()     // Catch: java.lang.Throwable -> L32
            fn6 r9 = defpackage.udd.e     // Catch: java.lang.Throwable -> L32
            if (r9 != 0) goto L78
            goto L99
        L78:
            boolean r10 = r9.c()     // Catch: java.lang.Throwable -> L32
            if (r10 == 0) goto L99
            tn7 r10 = defpackage.tn7.w0     // Catch: java.lang.Throwable -> L32
            java.lang.String r7 = r7.name()     // Catch: java.lang.Throwable -> L32
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L32
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L32
            r11.append(r7)     // Catch: java.lang.Throwable -> L32
            java.lang.String r7 = " wasn't prepared, we cannot send message"
            r11.append(r7)     // Catch: java.lang.Throwable -> L32
            java.lang.String r7 = r11.toString()     // Catch: java.lang.Throwable -> L32
            r11 = 0
            r9.d(r10, r8, r7, r11)     // Catch: java.lang.Throwable -> L32
        L99:
            r2 = r4
            goto Lc9
        L9b:
            h3c r7 = r6.c     // Catch: java.lang.Throwable -> L32
            r7.getClass()     // Catch: java.lang.Throwable -> L32
            b3c r8 = new b3c     // Catch: java.lang.Throwable -> L32
            r8.<init>(r11)     // Catch: java.lang.Throwable -> L32
            l05 r7 = r7.b     // Catch: java.lang.Throwable -> L32
            defpackage.taf.o(r7, r8)     // Catch: java.lang.Throwable -> L32
            goto L99
        Lab:
            java.lang.Class r6 = r6.getClass()
            java.lang.String r6 = r6.getName()
            java.lang.String r8 = r7.getLocalizedMessage()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "We couldn't send record due to "
            r9.<init>(r10)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            defpackage.udd.s(r6, r8, r7)
            goto L99
        Lc9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y3c.r(y3c, z2c, long, byte[], kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object s(defpackage.y3c r12, long r13, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y3c.s(y3c, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void A(boolean z) {
        byte[] bArr;
        if ((this.B0.a.getValue() instanceof n3c) || (this.B0.a.getValue() instanceof m3c)) {
            Long l = (Long) this.C0.getValue();
            long jLongValue = l != null ? l.longValue() : 0L;
            AudioFocusRequest audioFocusRequest = this.J0;
            if (audioFocusRequest != null) {
                ((AudioManager) this.I0.getValue()).abandonAudioFocusRequest(audioFocusRequest);
            }
            if (!z) {
                this.A0.m(null, new o3c(false, false));
                B();
                return;
            }
            if (jLongValue < 1000) {
                h3c h3cVar = this.c;
                z2c z2cVar = this.b;
                hge hgeVar = new hge(z9a.g);
                h3cVar.getClass();
                taf.o(h3cVar.b, new f3c(z2cVar, hgeVar));
                this.A0.m(null, new o3c(w(), false));
                B();
                return;
            }
            t0c t0cVar = this.E0;
            if (t0cVar == null || (bArr = (byte[]) t0cVar.a.getValue()) == null) {
                bArr = new byte[0];
            }
            byte[] bArr2 = bArr;
            B();
            xs7.E(this.a, sk9.a, null, new x3c(this, jLongValue, bArr2, null), 2);
            this.A0.m(null, new o3c(2, w(), false));
        }
    }

    public final void B() {
        qod qodVar = this.K0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        this.K0 = null;
        this.X = 0L;
        h3c h3cVar = this.c;
        z2c z2cVar = this.b;
        h3cVar.getClass();
        taf.o(h3cVar.b, new c3c(z2cVar, false));
        v().d();
        v().j(null);
        o60 o60Var = (o60) this.z0.getValue();
        if (o60Var != null) {
            o60Var.a.clear();
            o60Var.b.setValue(null);
        }
        ((e40) u()).e = null;
        this.C0.setValue(null);
    }

    @Override // defpackage.taf
    public final void p() {
        e40 e40Var = (e40) u();
        n1g.c(e40Var.b, null);
        ((nb9) e40Var.b()).s(e40Var.d);
        B();
    }

    public final void t() {
        grd grdVar = this.A0;
        p3c p3cVar = (p3c) grdVar.getValue();
        if (p3cVar instanceof n3c) {
            try {
                v().h();
                z();
                grdVar.m(null, new m3c(true));
            } catch (RuntimeException unused) {
                B();
                grdVar.m(null, new o3c(3, false, false));
                return;
            }
        }
        if (p3cVar instanceof m3c) {
            grdVar.m(null, new m3c(true));
        }
    }

    public final bh7 u() {
        return (bh7) this.y0.getValue();
    }

    public final u4c v() {
        return (u4c) this.x0.getValue();
    }

    public final boolean w() {
        p3c p3cVar = (p3c) this.A0.getValue();
        return p3cVar instanceof n3c ? ((n3c) p3cVar).b : p3cVar instanceof m3c;
    }

    public final void x() {
        grd grdVar = this.A0;
        if (((p3c) grdVar.getValue()) instanceof n3c) {
            try {
                v().h();
                z();
                grdVar.m(null, new m3c(false));
            } catch (RuntimeException unused) {
                B();
                grdVar.m(null, new o3c(3, false, false));
            }
        }
    }

    public final void y() {
        grd grdVar = this.A0;
        if (((p3c) grdVar.getValue()) instanceof m3c) {
            try {
                v().e();
                if (this.K0 == null) {
                    this.Y = System.currentTimeMillis();
                    this.K0 = xs7.E(this.a, null, null, new w3c(this, null), 3);
                }
                e40 e40Var = (e40) u();
                if (((nb9) e40Var.b()).x) {
                    ((nb9) e40Var.b()).t();
                }
                grdVar.m(null, new n3c(true, true));
                grd grdVar2 = ((e40) u()).f;
                ((ah7) grdVar2.getValue()).getClass();
                grdVar2.m(null, new ah7(null, false));
            } catch (RuntimeException unused) {
                B();
                grdVar.m(null, new o3c(3, false, false));
            }
        }
    }

    public final void z() {
        qod qodVar = this.K0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        this.K0 = null;
        Long l = (Long) this.C0.getValue();
        this.X = l != null ? l.longValue() : 0L;
    }
}
