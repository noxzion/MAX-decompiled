package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class mm5 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ vcd Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ lc9 w0;
    public final /* synthetic */ Object x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm5(vcd vcdVar, pj5 pj5Var, grd grdVar, Object obj, Continuation continuation) {
        super(2, continuation);
        this.Y = vcdVar;
        this.Z = pj5Var;
        this.w0 = grdVar;
        this.x0 = obj;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((mm5) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new mm5(this.Y, this.Z, (grd) this.w0, this.x0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0058 A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r9) {
        /*
            r8 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r8.X
            r2 = 4
            r3 = 3
            r4 = 1
            pj5 r5 = r8.Z
            r6 = 2
            lc9 r7 = r8.w0
            if (r1 == 0) goto L27
            if (r1 == r4) goto L23
            if (r1 == r6) goto L1f
            if (r1 == r3) goto L23
            if (r1 != r2) goto L17
            goto L23
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1f:
            defpackage.wx3.H(r9)
            goto L50
        L23:
            defpackage.wx3.H(r9)
            goto L77
        L27:
            defpackage.wx3.H(r9)
            qr4 r9 = defpackage.ucd.a
            vcd r1 = r8.Y
            if (r1 != r9) goto L39
            r8.X = r4
            java.lang.Object r8 = r5.c(r7, r8)
            if (r8 != r0) goto L77
            return r0
        L39:
            y76 r9 = defpackage.ucd.b
            r4 = 0
            if (r1 != r9) goto L59
            zqd r9 = r7.i()
            km5 r1 = new km5
            r1.<init>(r6, r4)
            r8.X = r6
            java.lang.Object r9 = defpackage.ez3.E(r9, r1, r8)
            if (r9 != r0) goto L50
            return r0
        L50:
            r8.X = r3
            java.lang.Object r8 = r5.c(r7, r8)
            if (r8 != r0) goto L77
            return r0
        L59:
            zqd r9 = r7.i()
            pj5 r9 = r1.j(r9)
            pj5 r9 = defpackage.ez3.z(r9)
            lm5 r1 = new lm5
            java.lang.Object r3 = r8.x0
            grd r7 = (defpackage.grd) r7
            r1.<init>(r5, r7, r3, r4)
            r8.X = r2
            java.lang.Object r8 = defpackage.ez3.q(r9, r1, r8)
            if (r8 != r0) goto L77
            return r0
        L77:
            jue r8 = defpackage.jue.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm5.o(java.lang.Object):java.lang.Object");
    }
}
