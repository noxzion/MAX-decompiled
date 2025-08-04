package defpackage;

/* loaded from: classes.dex */
public final class cv5 {
    public final t97 a;

    public cv5(w4 w4Var) {
        this.a = w4Var.d(lw5.class);
    }

    public static tt8 c(iw5 iw5Var, boolean z, boolean z2) {
        Integer numValueOf;
        Integer num;
        mge mgeVar = iw5Var.a;
        if (z) {
            num = null;
        } else {
            if (z2) {
                numValueOf = Integer.valueOf(phc.L1);
            } else {
                if (!z2) {
                    numValueOf = Integer.valueOf(phc.K1);
                }
                num = null;
            }
            num = numValueOf;
        }
        return new tt8(3, mgeVar, iw5Var.b, iw5Var.c, iw5Var.d, iw5Var.f, iw5Var.e, z2, num);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(defpackage.vo8 r5, java.lang.Long r6, boolean r7, boolean r8, kotlin.coroutines.Continuation r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof defpackage.av5
            if (r0 == 0) goto L13
            r0 = r9
            av5 r0 = (defpackage.av5) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            av5 r0 = new av5
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r9 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            boolean r8 = r0.X
            boolean r7 = r0.o
            cv5 r4 = r0.Y
            defpackage.wx3.H(r9)
            goto L4f
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            defpackage.wx3.H(r9)
            t97 r9 = r4.a
            java.lang.Object r9 = r9.getValue()
            lw5 r9 = (defpackage.lw5) r9
            r0.Y = r4
            r0.o = r7
            r0.X = r8
            r0.x0 = r3
            java.lang.Object r9 = r9.a(r5, r6, r0)
            if (r9 != r1) goto L4f
            return r1
        L4f:
            iw5 r9 = (defpackage.iw5) r9
            r4.getClass()
            tt8 r4 = c(r9, r7, r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv5.a(vo8, java.lang.Long, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(int r5, long r6, boolean r8, kotlin.coroutines.Continuation r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof defpackage.bv5
            if (r0 == 0) goto L13
            r0 = r9
            bv5 r0 = (defpackage.bv5) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            bv5 r0 = new bv5
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r9 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            boolean r8 = r0.o
            cv5 r4 = r0.X
            defpackage.wx3.H(r9)
            goto L4b
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            defpackage.wx3.H(r9)
            t97 r9 = r4.a
            java.lang.Object r9 = r9.getValue()
            lw5 r9 = (defpackage.lw5) r9
            r0.X = r4
            r0.o = r8
            r0.w0 = r3
            java.lang.Object r9 = r9.b(r5, r6, r0)
            if (r9 != r1) goto L4b
            return r1
        L4b:
            iw5 r9 = (defpackage.iw5) r9
            r4.getClass()
            r4 = 0
            tt8 r4 = c(r9, r4, r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cv5.b(int, long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
