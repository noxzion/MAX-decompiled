package defpackage;

/* loaded from: classes2.dex */
public final class s76 {
    public static final /* synthetic */ int f = 0;
    public final pk a;
    public final tt0 b;
    public final t52 c;
    public final a73 d = z3d.a();
    public final r76 e = new r76(this);

    public s76(pk pkVar, tt0 tt0Var, t52 t52Var) {
        this.a = pkVar;
        this.b = tt0Var;
        this.c = t52Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Comparable a(long r9, boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof defpackage.q76
            if (r0 == 0) goto L13
            r0 = r12
            q76 r0 = (defpackage.q76) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            q76 r0 = new q76
            r0.<init>(r8, r12)
        L18:
            java.lang.Object r12 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            r4 = 0
            java.lang.String r5 = "s76"
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            long r9 = r0.X
            s76 r8 = r0.o
            defpackage.wx3.H(r12)     // Catch: java.lang.Throwable -> L2f
            goto Lab
        L2f:
            r9 = move-exception
            goto Lce
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            defpackage.wx3.H(r12)
            r6 = 0
            int r12 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r12 != 0) goto L5c
            java.lang.Class<s76> r8 = defpackage.s76.class
            java.lang.String r8 = r8.getName()
            fn6 r9 = defpackage.udd.e
            if (r9 != 0) goto L4e
            goto L5b
        L4e:
            boolean r10 = r9.c()
            if (r10 == 0) goto L5b
            tn7 r10 = defpackage.tn7.Z
            java.lang.String r11 = "invalid server chat id #0!"
            r9.d(r10, r8, r11, r4)
        L5b:
            return r4
        L5c:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r2 = "execute: "
            r12.<init>(r2)
            r12.append(r9)
            java.lang.String r2 = ", force: "
            r12.append(r2)
            r12.append(r11)
            java.lang.String r12 = r12.toString()
            defpackage.udd.q(r5, r12)
            t52 r12 = r8.c
            i22 r12 = r12.y(r9)
            if (r12 == 0) goto L85
            if (r11 != 0) goto L85
            java.lang.String r8 = "execute: chat contains!"
            defpackage.udd.q(r5, r8)
            return r12
        L85:
            r76 r11 = r8.e
            r11.a = r9
            tt0 r11 = r8.b
            r76 r12 = r8.e
            r11.d(r12)
            r76 r11 = r8.e
            pk r12 = r8.a
            gy9 r12 = (defpackage.gy9) r12
            long r6 = r12.j(r9)
            r11.b = r6
            a73 r11 = r8.d     // Catch: java.lang.Throwable -> L2f
            r0.o = r8     // Catch: java.lang.Throwable -> L2f
            r0.X = r9     // Catch: java.lang.Throwable -> L2f
            r0.w0 = r3     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r12 = r11.awaitInternal(r0)     // Catch: java.lang.Throwable -> L2f
            if (r12 != r1) goto Lab
            return r1
        Lab:
            i22 r12 = (defpackage.i22) r12     // Catch: java.lang.Throwable -> L2f
            tt0 r11 = r8.b
            r76 r8 = r8.e
            r11.f(r8)
            java.lang.String r8 = "get chat info"
            defpackage.udd.q(r5, r8)
            if (r12 != 0) goto Lcd
            java.lang.Long r8 = new java.lang.Long
            r8.<init>(r9)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r3)
            java.lang.String r9 = "chat info is null %d"
            defpackage.udd.R(r5, r4, r9, r8)
        Lcd:
            return r12
        Lce:
            tt0 r10 = r8.b
            r76 r8 = r8.e
            r10.f(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s76.a(long, boolean, kotlin.coroutines.Continuation):java.lang.Comparable");
    }
}
