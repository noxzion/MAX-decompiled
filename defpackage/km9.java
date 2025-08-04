package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class km9 {
    public static final /* synthetic */ int h = 0;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;
    public final ContextScope g;

    public km9(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, pae paeVar, ku3 ku3Var) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var5;
        this.f = t97Var6;
        this.g = n1g.a(((n3a) paeVar).b().limitedParallelism(1, "notif-msg-delayed-logic").plus(ku3Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.km9 r30, long r31, defpackage.ym8 r33, kotlin.coroutines.Continuation r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km9.a(km9, long, ym8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final cm9 b(km9 km9Var, fm9 fm9Var) {
        long j = fm9Var.c;
        ym8 ym8Var = fm9Var.Y;
        if (ym8Var != null) {
            return new cm9(j, null, ym8Var, false, 0L, false);
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(long r6, kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof defpackage.gm9
            if (r0 == 0) goto L13
            r0 = r8
            gm9 r0 = (defpackage.gm9) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            gm9 r0 = new gm9
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.wx3.H(r8)
            goto L6b
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            long r6 = r0.X
            km9 r5 = r0.o
            defpackage.wx3.H(r8)
            goto L54
        L3a:
            defpackage.wx3.H(r8)
            t97 r8 = r5.a
            java.lang.Object r8 = r8.getValue()
            bv2 r8 = (defpackage.bv2) r8
            r0.o = r5
            r0.X = r6
            r0.w0 = r4
            aw2 r8 = (defpackage.aw2) r8
            java.lang.Object r8 = r8.k(r6, r0)
            if (r8 != r1) goto L54
            return r1
        L54:
            i22 r8 = (defpackage.i22) r8
            if (r8 != 0) goto L6b
            hm9 r8 = new hm9
            r2 = 0
            r8.<init>(r5, r6, r2)
            r0.o = r2
            r0.w0 = r3
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = defpackage.ez3.m0(r5, r8, r0)
            if (r8 != r1) goto L6b
            return r1
        L6b:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.km9.c(long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
