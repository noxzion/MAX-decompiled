package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yb3 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ zb3 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb3(String str, zb3 zb3Var, Continuation continuation) {
        super(2, continuation);
        this.Z = str;
        this.w0 = zb3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yb3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yb3 yb3Var = new yb3(this.Z, this.w0, continuation);
        yb3Var.Y = obj;
        return yb3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0076 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0097  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r12) {
        /*
            r11 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r11.X
            jue r2 = defpackage.jue.a
            r3 = 0
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 1
            r8 = 2
            zb3 r9 = r11.w0
            if (r1 == 0) goto L3b
            if (r1 == r7) goto L37
            if (r1 == r8) goto L33
            if (r1 == r6) goto L2f
            if (r1 == r5) goto L27
            if (r1 != r4) goto L1f
            defpackage.wx3.H(r12)
            goto Lac
        L1f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L27:
            java.lang.Object r1 = r11.Y
            ou3 r1 = (defpackage.ou3) r1
            defpackage.wx3.H(r12)
            goto L90
        L2f:
            defpackage.wx3.H(r12)
            goto L83
        L33:
            defpackage.wx3.H(r12)
            goto L77
        L37:
            defpackage.wx3.H(r12)
            goto L66
        L3b:
            defpackage.wx3.H(r12)
            java.lang.Object r12 = r11.Y
            r1 = r12
            ou3 r1 = (defpackage.ou3) r1
            r7e r12 = defpackage.dy4.a
            java.lang.String r12 = r11.Z
            java.lang.String r12 = defpackage.dy4.a(r12)
            boolean r10 = defpackage.n1g.A(r1)
            if (r10 != 0) goto L52
            return r2
        L52:
            java.lang.String r10 = r9.b
            boolean r12 = defpackage.hhd.f(r12, r10)
            grd r10 = r9.Z
            if (r12 != 0) goto L84
            wb3 r12 = defpackage.wb3.c
            r11.X = r7
            r10.m(r3, r12)
            if (r2 != r0) goto L66
            return r0
        L66:
            int r12 = defpackage.zp4.o
            eq4 r12 = defpackage.eq4.SECONDS
            long r4 = defpackage.mt0.P(r8, r12)
            r11.X = r8
            java.lang.Object r12 = defpackage.ek8.r(r4, r11)
            if (r12 != r0) goto L77
            return r0
        L77:
            grd r12 = r9.Z
            wb3 r1 = defpackage.wb3.a
            r11.X = r6
            r12.m(r3, r1)
            if (r2 != r0) goto L83
            return r0
        L83:
            return r2
        L84:
            wb3 r12 = defpackage.wb3.b
            r11.Y = r1
            r11.X = r5
            r10.m(r3, r12)
            if (r2 != r0) goto L90
            return r0
        L90:
            boolean r12 = defpackage.n1g.A(r1)
            if (r12 != 0) goto L97
            return r2
        L97:
            r11.Y = r3
            r11.X = r4
            k77[] r12 = defpackage.zb3.A0
            r9.getClass()
            xb3 r12 = new xb3
            r12.<init>(r9, r3)
            java.lang.Object r11 = defpackage.n1g.f(r12, r11)
            if (r11 != r0) goto Lac
            return r0
        Lac:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yb3.o(java.lang.Object):java.lang.Object");
    }
}
