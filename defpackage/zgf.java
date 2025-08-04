package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final class zgf {
    public final long a;
    public final long b;
    public final ou3 c;
    public final Context d;
    public final zqd e;
    public final wjf f;
    public final String g;
    public final t97 h;
    public final t97 i;
    public final hcd j;
    public final s0c k;
    public volatile e57 l;

    public zgf(long j, long j2, ou3 ou3Var, Context context, t0c t0cVar, t97 t97Var, t97 t97Var2) {
        StringBuilder sbK = hr1.k(j, "webapp_biom_s_key_", "_");
        sbK.append(j2);
        wjf wjfVar = new wjf(sbK.toString(), true);
        this.a = j;
        this.b = j2;
        this.c = ou3Var;
        this.d = context;
        this.e = t0cVar;
        this.f = wjfVar;
        this.g = zgf.class.getName();
        this.h = t97Var;
        this.i = t97Var2;
        hcd hcdVarB = icd.b(0, Integer.MAX_VALUE, 0, 4);
        this.j = hcdVarB;
        this.k = new s0c(hcdVarB);
    }

    public static final xff a(zgf zgfVar) {
        return (xff) zgfVar.h.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(defpackage.zgf r6, defpackage.dm0 r7, kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof defpackage.igf
            if (r0 == 0) goto L13
            r0 = r8
            igf r0 = (defpackage.igf) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            igf r0 = new igf
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            dm0 r7 = r0.X
            zgf r6 = r0.o
            defpackage.wx3.H(r8)
            goto L53
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            defpackage.wx3.H(r8)
            pae r8 = r6.e()
            n3a r8 = (defpackage.n3a) r8
            ju3 r8 = r8.b()
            jgf r2 = new jgf
            r2.<init>(r6, r3)
            r0.o = r6
            r0.X = r7
            r0.w0 = r4
            java.lang.Object r8 = defpackage.xs7.U(r8, r2, r0)
            if (r8 != r1) goto L53
            goto L78
        L53:
            ahf r8 = (defpackage.ahf) r8
            jm0 r0 = new jm0
            boolean r1 = r6.f()
            boolean r2 = r8.e
            boolean r5 = r8.f
            java.lang.String r8 = r8.d
            if (r8 == 0) goto L6c
            int r8 = r8.length()
            if (r8 != 0) goto L6a
            goto L6c
        L6a:
            r8 = 0
            goto L6d
        L6c:
            r8 = r4
        L6d:
            r8 = r8 ^ r4
            r0.<init>(r1, r2, r5, r8)
            r7.a(r0)
            r6.l = r3
            jue r1 = defpackage.jue.a
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgf.b(zgf, dm0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.zgf r5, defpackage.em0 r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof defpackage.lgf
            if (r0 == 0) goto L13
            r0 = r7
            lgf r0 = (defpackage.lgf) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            lgf r0 = new lgf
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            em0 r6 = r0.X
            zgf r5 = r0.o
            defpackage.wx3.H(r7)
            goto L53
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            defpackage.wx3.H(r7)
            pae r7 = r5.e()
            n3a r7 = (defpackage.n3a) r7
            ju3 r7 = r7.b()
            mgf r2 = new mgf
            r2.<init>(r5, r4)
            r0.o = r5
            r0.X = r6
            r0.w0 = r3
            java.lang.Object r7 = defpackage.xs7.U(r7, r2, r0)
            if (r7 != r1) goto L53
            goto L78
        L53:
            ahf r7 = (defpackage.ahf) r7
            if (r7 == 0) goto L59
            java.lang.String r4 = r7.d
        L59:
            jue r1 = defpackage.jue.a
            if (r7 == 0) goto L70
            if (r4 == 0) goto L70
            int r7 = r4.length()
            if (r7 != 0) goto L66
            goto L70
        L66:
            wjf r5 = r5.f
            java.lang.String r5 = defpackage.wjf.a(r5, r4)
            r6.a(r5)
            goto L78
        L70:
            ghf r5 = new ghf
            r5.<init>()
            r6.b(r5)
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgf.c(zgf, em0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(defpackage.zgf r7, defpackage.hm0 r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof defpackage.xgf
            if (r0 == 0) goto L13
            r0 = r9
            xgf r0 = (defpackage.xgf) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            xgf r0 = new xgf
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            jue r3 = defpackage.jue.a
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            hm0 r8 = r0.o
            defpackage.wx3.H(r9)
            goto L5d
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            defpackage.wx3.H(r9)
            java.lang.String r9 = r8.d
            if (r9 != 0) goto L3c
        L3a:
            r1 = r3
            goto L61
        L3c:
            wjf r2 = r7.f
            java.lang.String r9 = r2.b(r9)
            pae r2 = r7.e()
            n3a r2 = (defpackage.n3a) r2
            ju3 r2 = r2.b()
            ygf r5 = new ygf
            r6 = 0
            r5.<init>(r7, r9, r6)
            r0.o = r8
            r0.Z = r4
            java.lang.Object r7 = defpackage.xs7.U(r2, r5, r0)
            if (r7 != r1) goto L5d
            goto L61
        L5d:
            r8.a(r3)
            goto L3a
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgf.d(zgf, hm0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static String g(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return str.length() > 128 ? h0e.y0(128, str) : str;
    }

    public final pae e() {
        return (pae) this.i.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b7 A[Catch: all -> 0x00f2, TryCatch #1 {all -> 0x00f2, blocks: (B:3:0x0002, B:59:0x00d2, B:69:0x00f7, B:62:0x00d9, B:64:0x00df, B:7:0x0021, B:8:0x0027, B:10:0x0031, B:12:0x003b, B:15:0x0043, B:21:0x0054, B:23:0x005a, B:25:0x0064, B:27:0x0070, B:32:0x0080, B:47:0x00ab, B:52:0x00bd, B:53:0x00c2, B:50:0x00b7, B:35:0x0088, B:38:0x008d, B:40:0x0099, B:43:0x00a3, B:31:0x007c, B:57:0x00cb), top: B:80:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bd A[Catch: all -> 0x00f2, TryCatch #1 {all -> 0x00f2, blocks: (B:3:0x0002, B:59:0x00d2, B:69:0x00f7, B:62:0x00d9, B:64:0x00df, B:7:0x0021, B:8:0x0027, B:10:0x0031, B:12:0x003b, B:15:0x0043, B:21:0x0054, B:23:0x005a, B:25:0x0064, B:27:0x0070, B:32:0x0080, B:47:0x00ab, B:52:0x00bd, B:53:0x00c2, B:50:0x00b7, B:35:0x0088, B:38:0x008d, B:40:0x0099, B:43:0x00a3, B:31:0x007c, B:57:0x00cb), top: B:80:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c2 A[Catch: all -> 0x00f2, TryCatch #1 {all -> 0x00f2, blocks: (B:3:0x0002, B:59:0x00d2, B:69:0x00f7, B:62:0x00d9, B:64:0x00df, B:7:0x0021, B:8:0x0027, B:10:0x0031, B:12:0x003b, B:15:0x0043, B:21:0x0054, B:23:0x005a, B:25:0x0064, B:27:0x0070, B:32:0x0080, B:47:0x00ab, B:52:0x00bd, B:53:0x00c2, B:50:0x00b7, B:35:0x0088, B:38:0x008d, B:40:0x0099, B:43:0x00a3, B:31:0x007c, B:57:0x00cb), top: B:80:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f() {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgf.f():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(defpackage.im0 r10, java.lang.String r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgf.h(im0, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(defpackage.gm0 r10, kotlin.coroutines.Continuation r11) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.ogf
            if (r0 == 0) goto L13
            r0 = r11
            ogf r0 = (defpackage.ogf) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            ogf r0 = new ogf
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            jue r3 = defpackage.jue.a
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L3e
            if (r2 == r6) goto L36
            if (r2 != r4) goto L2e
            defpackage.wx3.H(r11)
            goto Ld6
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            gm0 r10 = r0.X
            zgf r9 = r0.o
            defpackage.wx3.H(r11)
            goto L6c
        L3e:
            defpackage.wx3.H(r11)
            boolean r11 = r9.f()
            if (r11 != 0) goto L50
            dhf r9 = new dhf
            r9.<init>(r6)
            r10.b(r9)
            return r3
        L50:
            pae r11 = r9.e()
            n3a r11 = (defpackage.n3a) r11
            ju3 r11 = r11.b()
            pgf r2 = new pgf
            r2.<init>(r9, r5)
            r0.o = r9
            r0.X = r10
            r0.w0 = r6
            java.lang.Object r11 = defpackage.xs7.U(r11, r2, r0)
            if (r11 != r1) goto L6c
            return r1
        L6c:
            ahf r11 = (defpackage.ahf) r11
            if (r11 != 0) goto L79
            dhf r9 = new dhf
            r9.<init>(r6)
            r10.b(r9)
            return r3
        L79:
            boolean r2 = r11.e
            if (r2 == 0) goto L8c
            boolean r11 = r11.f
            if (r11 == 0) goto L8c
            ehf r9 = new ehf
            phf r11 = defpackage.phf.w0
            r9.<init>(r11)
            r10.b(r9)
            return r3
        L8c:
            e57 r11 = r9.l
            if (r11 == 0) goto L98
            s0 r2 = new s0
            r2.<init>()
            r11.b(r2)
        L98:
            r9.l = r10
            int r10 = defpackage.xea.b
            hge r11 = new hge
            r11.<init>(r10)
            kc3 r10 = new kc3
            int r2 = defpackage.xea.a
            hge r7 = new hge
            r7.<init>(r2)
            r2 = 3
            r10.<init>(r6, r7, r2, r6)
            kc3 r2 = new kc3
            int r7 = defpackage.rhc.h
            hge r8 = new hge
            r8.<init>(r7)
            r2.<init>(r4, r8, r4, r6)
            kc3[] r10 = new defpackage.kc3[]{r10, r2}
            java.util.List r10 = defpackage.p23.B(r10)
            hcd r9 = r9.j
            bgf r2 = new bgf
            r2.<init>(r11, r10)
            r0.o = r5
            r0.X = r5
            r0.w0 = r4
            java.lang.Object r9 = r9.a(r2, r0)
            if (r9 != r1) goto Ld6
            return r1
        Ld6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgf.i(gm0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(defpackage.dm0 r11, kotlin.coroutines.Continuation r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgf.j(dm0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0109 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0130 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(defpackage.em0 r11, kotlin.coroutines.Continuation r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgf.k(em0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(defpackage.hm0 r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.ugf
            if (r0 == 0) goto L13
            r0 = r10
            ugf r0 = (defpackage.ugf) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            ugf r0 = new ugf
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            jue r3 = defpackage.jue.a
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L4d
            if (r2 == r6) goto L43
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            defpackage.wx3.H(r10)
            goto Ld7
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            hm0 r9 = r0.X
            java.lang.Object r8 = r0.o
            zgf r8 = (defpackage.zgf) r8
            defpackage.wx3.H(r10)     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            goto L7f
        L43:
            java.lang.Object r8 = r0.o
            r9 = r8
            hm0 r9 = (defpackage.hm0) r9
            defpackage.wx3.H(r10)
            goto Ld4
        L4d:
            defpackage.wx3.H(r10)
            java.lang.String r10 = r9.d
            if (r10 == 0) goto Lba
            int r10 = r10.length()
            if (r10 != 0) goto L5b
            goto Lba
        L5b:
            wjf r10 = r8.f     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            java.lang.String r2 = r9.d     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            java.lang.String r10 = r10.b(r2)     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            pae r2 = r8.e()     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            n3a r2 = (defpackage.n3a) r2     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            ju3 r2 = r2.b()     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            wgf r6 = new wgf     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            r6.<init>(r8, r10, r7)     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            r0.o = r8     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            r0.X = r9     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            r0.w0 = r5     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            java.lang.Object r10 = defpackage.xs7.U(r2, r6, r0)     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            if (r10 != r1) goto L7f
            return r1
        L7f:
            r9.a(r3)     // Catch: android.security.keystore.UserNotAuthenticatedException -> L83
            goto Ld7
        L83:
            java.lang.String r10 = r8.g
            java.lang.String r2 = "Can't update token because need auth by biometry"
            defpackage.udd.U(r10, r2)
            e57 r10 = r8.l
            if (r10 == 0) goto L96
            s0 r2 = new s0
            r2.<init>()
            r10.b(r2)
        L96:
            r8.l = r9
            java.lang.String r9 = r9.e
            java.lang.String r9 = g(r9)
            hcd r10 = r8.j
            yff r2 = new yff
            zqd r8 = r8.e
            java.lang.Object r8 = r8.getValue()
            java.lang.String r8 = (java.lang.String) r8
            r2.<init>(r7, r8, r9)
            r0.o = r7
            r0.X = r7
            r0.w0 = r4
            java.lang.Object r8 = r10.a(r2, r0)
            if (r8 != r1) goto Ld7
            return r1
        Lba:
            pae r10 = r8.e()
            n3a r10 = (defpackage.n3a) r10
            ju3 r10 = r10.b()
            vgf r2 = new vgf
            r2.<init>(r8, r9, r7)
            r0.o = r9
            r0.w0 = r6
            java.lang.Object r8 = defpackage.xs7.U(r10, r2, r0)
            if (r8 != r1) goto Ld4
            return r1
        Ld4:
            r9.a(r3)
        Ld7:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zgf.l(hm0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
