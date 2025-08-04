package defpackage;

import android.animation.ValueAnimator;
import android.util.Rational;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class r6f implements u4c, j5f, j6f {
    public static final wu1 L0 = wu1.b;
    public qb7 A0;
    public final grd B0;
    public final t0c C0;
    public volatile a6c D0;
    public volatile a73 E0;
    public final grd F0;
    public final t0c G0;
    public float H0;
    public ValueAnimator I0;
    public iu1 J0;
    public final AtomicBoolean K0;
    public final t97 X;
    public e4b Y;
    public final r7e Z;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public b3b w0;
    public k5f x0;
    public y5c y0;
    public h2f z0;

    public r6f(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        yh7 yh7VarR;
        yvf yvfVar;
        xuf xufVar = xuf.a;
        x4a x4aVar = (x4a) xufVar.getAccessor().c(x4a.class);
        r7e r7eVarD = xufVar.getAccessor().d(pae.class);
        this.a = t97Var;
        this.b = t97Var3;
        this.c = t97Var4;
        this.o = t97Var2;
        this.X = r7eVarD;
        this.Z = new r7e(new v4a(x4aVar, 2));
        grd grdVarA = hrd.a(new i5f(false, false));
        this.B0 = grdVarA;
        this.C0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(Boolean.FALSE);
        this.F0 = grdVarA2;
        this.G0 = new t0c(grdVarA2);
        fu1 fu1VarM = m();
        this.H0 = (fu1VarM == null || (yh7VarR = ((fcc) fu1VarM).b.r()) == null || (yvfVar = (yvf) yh7VarR.d()) == null) ? 1.0f : yvfVar.c();
        this.K0 = new AtomicBoolean(false);
    }

    @Override // defpackage.u4c
    public final int a() {
        return 0;
    }

    @Override // defpackage.u4c
    public final boolean b() {
        return this.D0 != null;
    }

    @Override // defpackage.j6f
    public final void c() {
        String name = r6f.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "onFirstVideoFrameRendered", null);
        }
    }

    @Override // defpackage.u4c
    public final void d() {
        String name = r6f.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "stopRecording videoMessage", null);
        }
        iu1 iu1Var = this.J0;
        if (iu1Var != null) {
            iu1Var.b.d(nb7.ON_STOP);
        }
        a6c a6cVar = this.D0;
        if (a6cVar != null) {
            a6cVar.close();
        }
        this.D0 = null;
    }

    @Override // defpackage.u4c
    public final void e() {
        String name = r6f.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "resumeRecording videoMessage", null);
        }
        iu1 iu1Var = this.J0;
        if (iu1Var != null) {
            iu1Var.b.d(nb7.ON_RESUME);
        }
        a6c a6cVar = this.D0;
        if (a6cVar != null) {
            a6cVar.n();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.u4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(long r5, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r7 instanceof defpackage.l6f
            if (r0 == 0) goto L13
            r0 = r7
            l6f r0 = (defpackage.l6f) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            l6f r0 = new l6f
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.wx3.H(r7)
            goto L55
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            defpackage.wx3.H(r7)
            t97 r7 = r4.b
            java.lang.Object r7 = r7.getValue()
            bf5 r7 = (defpackage.bf5) r7
            java.lang.String r5 = java.lang.String.valueOf(r5)
            mg5 r7 = (defpackage.mg5) r7
            java.io.File r5 = r7.n(r5)
            n6f r6 = new n6f
            r7 = 0
            r6.<init>(r4, r5, r7)
            r0.Y = r3
            r4 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r7 = defpackage.ez3.m0(r4, r6, r0)
            if (r7 != r1) goto L55
            return r1
        L55:
            jue r7 = (defpackage.jue) r7
            if (r7 == 0) goto L5c
            jue r4 = defpackage.jue.a
            return r4
        L5c:
            one.me.sdk.messagewrite.recordcontrols.delegates.VideoMessageRecordDelegate$PreviewRenderException r4 = new one.me.sdk.messagewrite.recordcontrols.delegates.VideoMessageRecordDelegate$PreviewRenderException
            r5 = 0
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r6f.f(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.u4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(defpackage.t4c r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            boolean r14 = r15 instanceof defpackage.q6f
            if (r14 == 0) goto L13
            r14 = r15
            q6f r14 = (defpackage.q6f) r14
            int r0 = r14.Z
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r14.Z = r0
            goto L18
        L13:
            q6f r14 = new q6f
            r14.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r14.X
            pu3 r0 = defpackage.pu3.a
            int r1 = r14.Z
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            r6f r13 = r14.o
            defpackage.wx3.H(r15)     // Catch: java.lang.Throwable -> L2a
            goto L47
        L2a:
            r14 = move-exception
            goto L98
        L2d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L35:
            defpackage.wx3.H(r15)
            a73 r15 = r13.E0     // Catch: java.lang.Throwable -> L2a
            if (r15 == 0) goto L97
            r14.o = r13     // Catch: java.lang.Throwable -> L2a
            r14.Z = r2     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r15 = r15.awaitInternal(r14)     // Catch: java.lang.Throwable -> L2a
            if (r15 != r0) goto L47
            return r0
        L47:
            android.net.Uri r15 = (android.net.Uri) r15     // Catch: java.lang.Throwable -> L2a
            if (r15 != 0) goto L4c
            goto L97
        L4c:
            t97 r13 = r13.c     // Catch: java.lang.Throwable -> L5f
            java.lang.Object r13 = r13.getValue()     // Catch: java.lang.Throwable -> L5f
            u98 r13 = (defpackage.u98) r13     // Catch: java.lang.Throwable -> L5f
            java.lang.String r14 = r15.toString()     // Catch: java.lang.Throwable -> L5f
            xh0 r13 = (defpackage.xh0) r13     // Catch: java.lang.Throwable -> L5f
            e7f r13 = r13.d(r14)     // Catch: java.lang.Throwable -> L5f
            goto L66
        L5f:
            r13 = move-exception
            kcc r14 = new kcc
            r14.<init>(r13)
            r13 = r14
        L66:
            boolean r14 = r13 instanceof defpackage.kcc
            if (r14 == 0) goto L6b
            goto L6c
        L6b:
            r3 = r13
        L6c:
            e7f r3 = (defpackage.e7f) r3
            if (r3 == 0) goto L74
            java.lang.String r13 = r3.a
        L72:
            r5 = r13
            goto L79
        L74:
            java.lang.String r13 = r15.toString()
            goto L72
        L79:
            java.lang.String r4 = r15.toString()
            java.lang.String r13 = r15.toString()
            int r13 = r13.hashCode()
            long r2 = (long) r13
            tk7 r13 = new tk7
            r10 = 0
            r12 = 0
            r1 = 11
            r6 = 0
            r7 = 0
            java.lang.String r9 = "video/mp4"
            r0 = r13
            r0.<init>(r1, r2, r4, r5, r6, r7, r9, r10, r12)
            return r13
        L97:
            return r3
        L98:
            java.lang.Class r13 = r13.getClass()
            java.lang.String r13 = r13.getName()
            java.lang.String r15 = "We couldn't get a video file after recording"
            defpackage.udd.s(r13, r15, r14)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r6f.g(t4c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.u4c
    public final void h() {
        String name = r6f.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "pauseRecording videoMessage", null);
        }
        iu1 iu1Var = this.J0;
        if (iu1Var != null) {
            iu1Var.b.d(nb7.ON_PAUSE);
        }
        a6c a6cVar = this.D0;
        if (a6cVar != null) {
            a6cVar.m();
        }
    }

    @Override // defpackage.u4c
    public final boolean i() {
        return ((qna) this.o.getValue()).b(qna.p);
    }

    @Override // defpackage.u4c
    public final void j(y3c y3cVar) {
    }

    public final void k(nc7 nc7Var, wu1 wu1Var) {
        b3b b3bVar;
        e4b e4bVar = this.Y;
        if (e4bVar != null) {
            e4bVar.f();
        }
        qb7 qb7VarC = null;
        try {
            b3bVar = this.w0;
        } catch (Throwable th) {
            udd.s(r6f.class.getName(), "fail to bindCameraToLifecycle", th);
        }
        if (b3bVar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        h2f h2fVar = this.z0;
        if (h2fVar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        k5f k5fVar = this.x0;
        if (k5fVar == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        Rational rational = new Rational(1, 1);
        int iK = b3bVar.k();
        ybf ybfVar = new ybf();
        ybfVar.a = 1;
        ybfVar.b = rational;
        ybfVar.c = iK;
        ybfVar.d = 0;
        e4b e4bVar2 = this.Y;
        if (e4bVar2 != null) {
            tye tyeVar = new tye();
            tyeVar.a(b3bVar);
            tyeVar.a(h2fVar);
            tyeVar.a = ybfVar;
            tyeVar.c.add(k5fVar);
            qb7VarC = e4bVar2.c(nc7Var, wu1Var, tyeVar.b());
        }
        this.A0 = qb7VarC;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(defpackage.k3b r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r6f.l(k3b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final fu1 m() {
        qb7 qb7Var = this.A0;
        if (qb7Var != null) {
            return qb7Var.c.G0;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n(android.util.Size r7, kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.o6f
            if (r0 == 0) goto L13
            r0 = r8
            o6f r0 = (defpackage.o6f) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            o6f r0 = new o6f
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            h6f r6 = r0.Y
            h6f r7 = r0.X
            r6f r0 = r0.o
            defpackage.wx3.H(r8)
            goto L64
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            defpackage.wx3.H(r8)
            h6f r8 = new h6f
            r8.<init>(r7)
            t97 r2 = r6.X
            java.lang.Object r2 = r2.getValue()
            pae r2 = (defpackage.pae) r2
            n3a r2 = (defpackage.n3a) r2
            ju3 r2 = r2.b()
            p6f r4 = new p6f
            r5 = 0
            r4.<init>(r7, r5)
            r0.o = r6
            r0.X = r8
            r0.Y = r8
            r0.x0 = r3
            java.lang.Object r7 = defpackage.xs7.U(r2, r4, r0)
            if (r7 != r1) goto L60
            return r1
        L60:
            r0 = r6
            r6 = r8
            r8 = r7
            r7 = r6
        L64:
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            if (r8 == 0) goto L88
            r6.g(r8, r3)
            java.util.concurrent.CopyOnWriteArraySet r6 = r7.Y
            i6f r8 = new i6f
            r8.<init>(r0)
            r6.add(r8)
            k5f r6 = new k5f
            xe9 r8 = new xe9
            r1 = 22
            r8.<init>(r1)
            vd6 r1 = r7.X
            r6.<init>(r1, r7, r8)
            r0.x0 = r6
            jue r6 = defpackage.jue.a
            return r6
        L88:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Required value was null."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r6f.n(android.util.Size, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
