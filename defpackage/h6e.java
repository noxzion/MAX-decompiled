package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h6e {
    public final zpe a;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final jc9 i;
    public final String b = h6e.class.getName();
    public final tc9 h = uc9.a();

    public h6e(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, zpe zpeVar) {
        this.a = zpeVar;
        this.c = t97Var;
        this.d = t97Var2;
        this.e = t97Var3;
        this.f = t97Var4;
        this.g = t97Var5;
        long[] jArr = llc.a;
        this.i = new jc9();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.h6e r4, defpackage.fwe r5, kotlin.coroutines.Continuation r6) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6e.a(h6e, fwe, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(defpackage.h6e r8, defpackage.wve r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6e.b(h6e, wve, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.h6e r5, java.lang.Throwable r6, kotlin.coroutines.Continuation r7) {
        /*
            r0 = 1
            r5.getClass()
            boolean r1 = r7 instanceof defpackage.s5e
            if (r1 == 0) goto L17
            r1 = r7
            s5e r1 = (defpackage.s5e) r1
            int r2 = r1.Y
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.Y = r2
            goto L1c
        L17:
            s5e r1 = new s5e
            r1.<init>(r5, r7)
        L1c:
            java.lang.Object r7 = r1.o
            pu3 r2 = defpackage.pu3.a
            int r3 = r1.Y
            r4 = 2
            if (r3 == 0) goto L3a
            if (r3 == r0) goto L36
            if (r3 != r4) goto L2e
            defpackage.wx3.H(r7)
            goto Ld1
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            defpackage.wx3.H(r7)
            goto L85
        L3a:
            defpackage.wx3.H(r7)
            t97 r7 = r5.e
            java.lang.Object r7 = r7.getValue()
            f3d r7 = (defpackage.f3d) r7
            h3d r7 = (defpackage.h3d) r7
            int r7 = r7.h
            boolean r7 = defpackage.lce.a(r7)
            if (r7 != 0) goto L88
            java.lang.String r6 = r5.b
            java.lang.String r7 = "shouldRetryOnException: no connection, await for connection available"
            defpackage.udd.q(r6, r7)
            t97 r6 = r5.e
            java.lang.Object r6 = r6.getValue()
            f3d r6 = (defpackage.f3d) r6
            h3d r6 = (defpackage.h3d) r6
            jk0 r6 = r6.e
            zl3 r7 = defpackage.zl3.X
            r6.getClass()
            ps9 r3 = new ps9
            r3.<init>(r6, r7, r0)
            c9 r6 = new c9
            r7 = 23
            r6.<init>(r7, r5)
            gf6 r5 = defpackage.z3d.j
            z26 r7 = defpackage.z3d.i
            kt9 r4 = new kt9
            r4.<init>(r3, r6, r5, r7)
            r1.Y = r0
            java.lang.Object r5 = defpackage.e07.e(r4, r1)
            if (r5 != r2) goto L85
            goto Ld5
        L85:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            goto Ld5
        L88:
            boolean r7 = r6 instanceof one.me.sdk.transfer.exceptions.HttpUrlExpiredException
            r3 = 0
            if (r7 == 0) goto L96
            java.lang.String r5 = r5.b
            java.lang.String r6 = "shouldRetryOnException: skipped retry on TamHttpUrlExpiredException"
            defpackage.udd.U(r5, r6)
        L94:
            r0 = r3
            goto Ld1
        L96:
            boolean r7 = r6 instanceof one.me.sdk.transfer.exceptions.HttpErrorException
            if (r7 == 0) goto Lb9
            r7 = r6
            one.me.sdk.transfer.exceptions.HttpErrorException r7 = (one.me.sdk.transfer.exceptions.HttpErrorException) r7
            am6 r7 = r7.a
            boolean r7 = defpackage.pa2.v(r7)
            java.lang.String r5 = r5.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "shouldRetryOnException: error isCritical="
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            defpackage.udd.s(r5, r1, r6)
            if (r7 != 0) goto L94
            goto Ld1
        Lb9:
            java.lang.String r5 = r5.b
            java.lang.String r7 = "shouldRetryOnException: can retry error"
            defpackage.udd.S(r5, r7, r6)
            int r5 = defpackage.zp4.o
            eq4 r5 = defpackage.eq4.SECONDS
            long r5 = defpackage.mt0.P(r0, r5)
            r1.Y = r4
            java.lang.Object r5 = defpackage.ek8.r(r5, r1)
            if (r5 != r2) goto Ld1
            goto Ld5
        Ld1:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        Ld5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6e.c(h6e, java.lang.Throwable, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(defpackage.fwe r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.m5e
            if (r0 == 0) goto L13
            r0 = r11
            m5e r0 = (defpackage.m5e) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            m5e r0 = new m5e
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2b
            defpackage.wx3.H(r11)
            goto L78
        L2b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L33:
            fwe r10 = r0.X
            h6e r9 = r0.o
            defpackage.wx3.H(r11)
            goto L6b
        L3b:
            defpackage.wx3.H(r11)
            java.lang.String r11 = r9.b
            fn6 r2 = defpackage.udd.e
            if (r2 != 0) goto L45
            goto L5e
        L45:
            boolean r6 = r2.c()
            if (r6 == 0) goto L5e
            tn7 r6 = defpackage.tn7.X
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Cancelling upload="
            r7.<init>(r8)
            r7.append(r10)
            java.lang.String r7 = r7.toString()
            r2.d(r6, r11, r7, r3)
        L5e:
            r0.o = r9
            r0.X = r10
            r0.w0 = r5
            java.lang.Object r11 = r9.h(r10, r0)
            if (r11 != r1) goto L6b
            return r1
        L6b:
            r0.o = r3
            r0.X = r3
            r0.w0 = r4
            java.lang.Object r9 = r9.g(r10, r0)
            if (r9 != r1) goto L78
            return r1
        L78:
            jue r9 = defpackage.jue.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6e.d(fwe, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(defpackage.wve r9, defpackage.eq3 r10, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.n5e
            if (r0 == 0) goto L13
            r0 = r11
            n5e r0 = (defpackage.n5e) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            n5e r0 = new n5e
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            eq3 r10 = r0.Y
            wve r9 = r0.X
            h6e r8 = r0.o
            defpackage.wx3.H(r11)
            goto L6b
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            defpackage.wx3.H(r11)
            java.lang.String r11 = r8.b
            fn6 r2 = defpackage.udd.e
            if (r2 != 0) goto L40
            goto L55
        L40:
            boolean r5 = r2.c()
            if (r5 == 0) goto L55
            tn7 r5 = defpackage.tn7.X
            fwe r6 = r9.a
            java.lang.String r6 = r6.a
            java.lang.String r7 = "copyFromUri: started for uri="
            java.lang.String r6 = defpackage.rf0.h(r7, r6)
            r2.d(r5, r11, r6, r3)
        L55:
            k61 r11 = new k61
            r2 = 12
            r11.<init>(r8, r9, r10, r2)
            r0.o = r8
            r0.X = r9
            r0.Y = r10
            r0.x0 = r4
            java.lang.Object r11 = defpackage.udd.M(r11, r0)
            if (r11 != r1) goto L6b
            return r1
        L6b:
            java.lang.String r11 = (java.lang.String) r11
            boolean r0 = defpackage.zl3.f(r11)
            if (r0 == 0) goto La3
            java.lang.String r8 = r8.b
            fn6 r0 = defpackage.udd.e
            if (r0 != 0) goto L7a
            goto L8f
        L7a:
            boolean r1 = r0.c()
            if (r1 == 0) goto L8f
            tn7 r1 = defpackage.tn7.X
            fwe r2 = r9.a
            java.lang.String r2 = r2.a
            java.lang.String r4 = "copyFromUri: finished for uri="
            java.lang.String r2 = defpackage.rf0.h(r4, r2)
            r0.d(r1, r8, r2, r3)
        L8f:
            vve r8 = r9.b()
            r8.b = r11
            java.lang.String r9 = r10.c
            r8.c = r9
            long r9 = r10.b
            r8.f = r9
            wve r9 = new wve
            r9.<init>(r8)
            return r9
        La3:
            one.me.sdk.transfer.domain.UploadException r8 = new one.me.sdk.transfer.domain.UploadException
            java.lang.String r9 = "failed to copy file"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6e.e(wve, eq3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object f(wve wveVar, Continuation continuation) {
        String str = this.b;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "putInRepository: started for=" + wveVar, null);
        }
        Object objC = e07.c(((zxe) this.f.getValue()).a(wveVar), continuation);
        return objC == pu3.a ? objC : jue.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(defpackage.fwe r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.p5e
            if (r0 == 0) goto L13
            r0 = r6
            p5e r0 = (defpackage.p5e) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            p5e r0 = new p5e
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            tc9 r4 = r0.Y
            fwe r5 = r0.X
            h6e r0 = r0.o
            defpackage.wx3.H(r6)
            r6 = r4
            r4 = r0
            goto L4b
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            defpackage.wx3.H(r6)
            r0.o = r4
            r0.X = r5
            tc9 r6 = r4.h
            r0.Y = r6
            r0.x0 = r3
            java.lang.Object r0 = r6.d(r0)
            if (r0 != r1) goto L4b
            return r1
        L4b:
            r0 = 0
            jc9 r4 = r4.i     // Catch: java.lang.Throwable -> L58
            java.lang.Object r4 = r4.i(r5)     // Catch: java.lang.Throwable -> L58
            pj5 r4 = (defpackage.pj5) r4     // Catch: java.lang.Throwable -> L58
            r6.e(r0)
            return r4
        L58:
            r4 = move-exception
            r6.e(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6e.g(fwe, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object h(fwe fweVar, Continuation continuation) {
        String str = this.b;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "removeFromRepository: started for=" + fweVar, null);
        }
        Object objC = e07.c(((zxe) this.f.getValue()).c(fweVar), continuation);
        return objC == pu3.a ? objC : jue.a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:16|44|45|(1:(1:49)(2:50|51))|55|23|(1:25)(6:26|27|28|45|(0)|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        r15 = r4;
        r4 = r1;
        r1 = r15;
        r16 = r10;
        r10 = r2;
        r2 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0092, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Path cross not found for [B:34:0x009a, B:39:0x00eb], limit reached: 53 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0116 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0082 -> B:45:0x010a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00e8 -> B:44:0x0102). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00ff -> B:44:0x0102). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(defpackage.ibe r18, long r19, kotlin.coroutines.Continuation r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h6e.i(ibe, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
