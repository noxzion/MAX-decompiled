package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class p40 extends l5e implements i26 {
    public /* synthetic */ float X;
    public final /* synthetic */ r40 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p40(r40 r40Var, Continuation continuation) {
        super(2, continuation);
        this.Y = r40Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        p40 p40Var = (p40) n(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2);
        jue jueVar = jue.a;
        p40Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        p40 p40Var = new p40(this.Y, continuation);
        p40Var.X = ((Number) obj).floatValue();
        return p40Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r5) {
        /*
            r4 = this;
            defpackage.wx3.H(r5)
            float r5 = r4.X
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r5)
            r40 r4 = r4.Y
            x40 r5 = r4.U0
            r1 = 0
            if (r5 == 0) goto L14
            java.lang.Long r5 = r5.a
            goto L15
        L14:
            r5 = r1
        L15:
            t60 r2 = r4.H0
            if (r5 == 0) goto L43
            java.lang.Long r3 = r4.S0
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L30
            x40 r3 = r4.U0
            if (r3 == 0) goto L27
            o20 r1 = r3.c
        L27:
            qr4 r3 = defpackage.qr4.b
            boolean r1 = defpackage.hhd.f(r1, r3)
            if (r1 == 0) goto L30
            goto L43
        L30:
            boolean r1 = r2.K0
            if (r1 == 0) goto L35
            goto L48
        L35:
            float r0 = r0.floatValue()
            java.lang.Long r4 = r4.S0
            boolean r4 = r5.equals(r4)
            r2.c(r0, r4)
            goto L48
        L43:
            r4 = 0
            r5 = 0
            r2.c(r4, r5)
        L48:
            jue r4 = defpackage.jue.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p40.o(java.lang.Object):java.lang.Object");
    }
}
