package defpackage;

import android.net.Uri;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class ef7 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final t97 h;
    public final t97 i;
    public final t97 j;
    public final t97 k;
    public final t97 l;
    public final t97 m;
    public final t97 n;
    public final t97 o;
    public final t97 p;
    public final t97 q;
    public final String r = ef7.class.getName();

    public ef7(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8, t97 t97Var9, t97 t97Var10, t97 t97Var11, t97 t97Var12, t97 t97Var13, t97 t97Var14, t97 t97Var15, t97 t97Var16, t97 t97Var17) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var6;
        this.d = t97Var4;
        this.e = t97Var7;
        this.f = t97Var3;
        this.g = t97Var8;
        this.h = t97Var9;
        this.i = t97Var10;
        this.j = t97Var5;
        this.k = t97Var11;
        this.l = t97Var12;
        this.m = t97Var13;
        this.n = t97Var14;
        this.o = t97Var15;
        this.p = t97Var16;
        this.q = t97Var17;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type update terminated with stack overflow, arg: (r20v2 java.lang.Object), method size: 1986
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final java.lang.Object a(defpackage.ef7 r44, defpackage.rj5 r45, android.net.Uri r46, kotlin.coroutines.Continuation r47) {
        /*
            Method dump skipped, instructions count: 1986
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef7.a(ef7, rj5, android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x018b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.rj5 r21, android.net.Uri r22, long r23, long r25, long r27, kotlin.coroutines.Continuation r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef7.b(rj5, android.net.Uri, long, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final bv2 c() {
        return (bv2) this.f.getValue();
    }

    public final String d(Uri uri) {
        kb5 kb5Var = (kb5) ((jb5) this.l.getValue());
        kb5Var.getClass();
        if (!kb5Var.m(PmsKey.f33esiaenabled, false) || uri == null) {
            return null;
        }
        ((gg7) this.d.getValue()).getClass();
        String queryParameter = uri.getQueryParameter("externalCallback");
        if (queryParameter != null && queryParameter.equals("1")) {
            return uri.toString();
        }
        return null;
    }

    public final bc e(Uri uri) {
        return new bc(new djc(new qe7(this, uri, null)), 17, new zl5(this, (Continuation) null, 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(defpackage.rj5 r21, android.net.Uri r22, defpackage.i22 r23, long r24, defpackage.md4 r26, kotlin.coroutines.Continuation r27) {
        /*
            r20 = this;
            r0 = r20
            r1 = r23
            r2 = r27
            boolean r3 = r2 instanceof defpackage.se7
            if (r3 == 0) goto L19
            r3 = r2
            se7 r3 = (defpackage.se7) r3
            int r4 = r3.z0
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.z0 = r4
            goto L1e
        L19:
            se7 r3 = new se7
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.x0
            pu3 r4 = defpackage.pu3.a
            int r5 = r3.z0
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L49
            if (r5 == r7) goto L39
            if (r5 != r6) goto L31
            defpackage.wx3.H(r2)
            goto Lb6
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            long r0 = r3.w0
            i22 r5 = r3.Z
            android.net.Uri r7 = r3.Y
            rj5 r8 = r3.X
            ef7 r9 = r3.o
            defpackage.wx3.H(r2)
            r10 = r0
            r1 = r5
            goto L96
        L49:
            defpackage.wx3.H(r2)
            t97 r2 = r0.g
            java.lang.Object r2 = r2.getValue()
            r8 = r2
            j92 r8 = (defpackage.j92) r8
            long r9 = r1.a
            o62 r2 = r1.b
            long r11 = r2.a
            long r15 = r23.h(r24, r26)
            r17 = 0
            r13 = r24
            r19 = r26
            long r8 = defpackage.j92.b(r8, r9, r11, r13, r15, r17, r19)
            t97 r2 = r0.h
            java.lang.Object r2 = r2.getValue()
            i92 r2 = (defpackage.i92) r2
            hcd r2 = r2.a
            jz r5 = new jz
            r10 = 2
            r5.<init>(r2, r8, r10)
            r3.o = r0
            r2 = r21
            r3.X = r2
            r8 = r22
            r3.Y = r8
            r3.Z = r1
            r9 = r24
            r3.w0 = r9
            r3.z0 = r7
            java.lang.Object r5 = defpackage.ez3.D(r5, r3)
            if (r5 != r4) goto L92
            return r4
        L92:
            r7 = r8
            r10 = r9
            r9 = r0
            r8 = r2
        L96:
            long r0 = r1.a
            r2 = 0
            r3.o = r2
            r3.X = r2
            r3.Y = r2
            r3.Z = r2
            r3.z0 = r6
            r20 = r9
            r21 = r8
            r22 = r7
            r23 = r0
            r25 = r10
            r27 = r3
            java.lang.Object r0 = r20.k(r21, r22, r23, r25, r27)
            if (r0 != r4) goto Lb6
            return r4
        Lb6:
            jue r0 = defpackage.jue.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef7.f(rj5, android.net.Uri, i22, long, md4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(defpackage.rj5 r11, defpackage.dg7 r12, kotlin.coroutines.Continuation r13) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r13 instanceof defpackage.te7
            if (r0 == 0) goto L13
            r0 = r13
            te7 r0 = (defpackage.te7) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            te7 r0 = new te7
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            jue r3 = defpackage.jue.a
            r4 = 2
            r5 = 1
            r6 = 0
            r7 = 3
            if (r2 == 0) goto L42
            if (r2 == r5) goto L3c
            if (r2 == r4) goto L38
            if (r2 != r7) goto L30
            defpackage.wx3.H(r13)
            goto L87
        L30:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L38:
            defpackage.wx3.H(r13)
            goto L79
        L3c:
            rj5 r11 = r0.o
            defpackage.wx3.H(r13)
            goto L63
        L42:
            defpackage.wx3.H(r13)
            java.lang.String r12 = r12.X
            int r13 = defpackage.zp4.o
            eq4 r13 = defpackage.eq4.SECONDS
            long r8 = defpackage.mt0.P(r7, r13)
            xe7 r13 = new xe7
            r13.<init>(r10, r12, r6)
            r0.o = r11
            r0.Z = r5
            long r8 = defpackage.ek8.b0(r8)
            java.lang.Object r13 = defpackage.ez3.m0(r8, r13, r0)
            if (r13 != r1) goto L63
            return r1
        L63:
            ep5 r13 = (defpackage.ep5) r13
            if (r13 == 0) goto L7a
            ce7 r10 = new ce7
            java.lang.String r12 = r13.a
            r10.<init>(r12)
            r0.o = r6
            r0.Z = r4
            java.lang.Object r10 = r11.a(r10, r0)
            if (r10 != r1) goto L79
            return r1
        L79:
            return r3
        L7a:
            me7 r10 = defpackage.me7.a
            r0.o = r6
            r0.Z = r7
            java.lang.Object r10 = r11.a(r10, r0)
            if (r10 != r1) goto L87
            return r1
        L87:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef7.g(rj5, dg7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Uri h(Uri uri) {
        String scheme = uri.getScheme();
        t97 t97Var = this.d;
        return p0e.M(scheme, ((gg7) t97Var.getValue()).b, false) ? uri.buildUpon().scheme(((gg7) t97Var.getValue()).a).build() : uri;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(defpackage.rj5 r21, defpackage.eg7 r22, android.net.Uri r23, kotlin.coroutines.Continuation r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 788
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef7.i(rj5, eg7, android.net.Uri, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(defpackage.rj5 r17, android.net.Uri r18, long r19, java.lang.String r21, kotlin.coroutines.Continuation r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef7.j(rj5, android.net.Uri, long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(defpackage.rj5 r21, android.net.Uri r22, long r23, long r25, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef7.k(rj5, android.net.Uri, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
