package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b66 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ m66 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b66(m66 m66Var, Continuation continuation) {
        super(2, continuation);
        this.Z = m66Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((b66) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        b66 b66Var = new b66(this.Z, continuation);
        b66Var.Y = obj;
        return b66Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r11) {
        /*
            r10 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r10.X
            jue r2 = defpackage.jue.a
            r3 = 2
            r4 = 1
            java.lang.String r5 = "m66"
            m66 r6 = r10.Z
            r7 = 0
            if (r1 == 0) goto L2f
            if (r1 == r4) goto L24
            if (r1 != r3) goto L1c
            java.lang.Object r10 = r10.Y
            ou3 r10 = (defpackage.ou3) r10
            defpackage.wx3.H(r11)
            goto L9c
        L1c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L24:
            java.lang.Object r1 = r10.Y
            ou3 r1 = (defpackage.ou3) r1
            defpackage.wx3.H(r11)
            r9 = r1
            r1 = r11
            r11 = r9
            goto L60
        L2f:
            defpackage.wx3.H(r11)
            java.lang.Object r11 = r10.Y
            ou3 r11 = (defpackage.ou3) r11
            java.lang.String r1 = "loadMoreItems(): loadingItemsJob start"
            defpackage.udd.q(r5, r1)
            grd r1 = r6.D0
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r1.m(r7, r8)
            grd r1 = r6.F0
            java.lang.Object r1 = r1.getValue()
            o46 r1 = (defpackage.o46) r1
            if (r1 != 0) goto L4d
            return r2
        L4d:
            j56 r8 = r6.C0
            int r8 = r8.b
            r10.Y = r11
            r10.X = r4
            gl7 r4 = r6.X
            bv6 r4 = (defpackage.bv6) r4
            java.lang.Object r1 = r4.d(r1, r8, r10)
            if (r1 != r0) goto L60
            return r0
        L60:
            fl7 r1 = (defpackage.fl7) r1
            grd r4 = r6.D0
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            r4.m(r7, r8)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r8 = "loadMoreItems(): get result "
            r4.<init>(r8)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            defpackage.udd.q(r5, r4)
            boolean r4 = defpackage.n1g.A(r11)
            if (r4 != 0) goto L81
            return r2
        L81:
            boolean r4 = r1 instanceof defpackage.dl7
            if (r4 == 0) goto L86
            return r2
        L86:
            boolean r4 = r1 instanceof defpackage.el7
            if (r4 == 0) goto Lba
            el7 r1 = (defpackage.el7) r1
            java.util.List r1 = r1.a
            r10.Y = r11
            r10.X = r3
            java.lang.Object r10 = defpackage.m66.q(r6, r1, r10)
            if (r10 != r0) goto L99
            return r0
        L99:
            r9 = r11
            r11 = r10
            r10 = r9
        L9c:
            java.util.List r11 = (java.util.List) r11
            boolean r10 = defpackage.n1g.A(r10)
            if (r10 != 0) goto La5
            return r2
        La5:
            grd r10 = r6.A0
            java.lang.Object r0 = r10.getValue()
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.ArrayList r11 = defpackage.o23.i0(r0, r11)
            r10.m(r7, r11)
            java.lang.String r10 = "loadMoreItems(): loadingItemsJob finish"
            defpackage.udd.q(r5, r10)
            return r2
        Lba:
            kotlin.NoWhenBranchMatchedException r10 = new kotlin.NoWhenBranchMatchedException
            r10.<init>()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b66.o(java.lang.Object):java.lang.Object");
    }
}
