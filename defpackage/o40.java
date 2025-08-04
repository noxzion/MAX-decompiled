package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o40 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ r40 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o40(r40 r40Var, Continuation continuation) {
        super(2, continuation);
        this.Y = r40Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        o40 o40Var = (o40) n((x40) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        o40Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        o40 o40Var = new o40(this.Y, continuation);
        o40Var.X = obj;
        return o40Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r4) {
        /*
            r3 = this;
            defpackage.wx3.H(r4)
            java.lang.Object r4 = r3.X
            x40 r4 = (defpackage.x40) r4
            r40 r3 = r3.Y
            r3.U0 = r4
            if (r4 == 0) goto L2d
            java.lang.Long r0 = r3.S0
            java.lang.Long r1 = r4.a
            boolean r0 = defpackage.hhd.f(r1, r0)
            if (r0 != 0) goto L18
            goto L2d
        L18:
            qr4 r0 = defpackage.qr4.b
            o20 r4 = r4.c
            boolean r0 = defpackage.hhd.f(r4, r0)
            if (r0 == 0) goto L29
            r0 = 0
            r1 = 0
            t60 r2 = r3.H0
            r2.c(r0, r1)
        L29:
            r3.d(r4)
            goto L32
        L2d:
            m54 r4 = defpackage.m54.b
            r3.d(r4)
        L32:
            jue r3 = defpackage.jue.a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o40.o(java.lang.Object):java.lang.Object");
    }
}
