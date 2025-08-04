package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vg9 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ xg9 Z;
    public final /* synthetic */ mnc w0;
    public final /* synthetic */ eja x0;
    public final /* synthetic */ ln7 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vg9(int i, xg9 xg9Var, mnc mncVar, eja ejaVar, ln7 ln7Var, Continuation continuation) {
        super(2, continuation);
        this.Y = i;
        this.Z = xg9Var;
        this.w0 = mncVar;
        this.x0 = ejaVar;
        this.y0 = ln7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vg9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new vg9(this.Y, this.Z, this.w0, this.x0, this.y0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r13) {
        /*
            r12 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r12.X
            mnc r2 = r12.w0
            r3 = 1
            jue r4 = defpackage.jue.a
            xg9 r5 = r12.Z
            r6 = 3
            r7 = 2
            if (r1 == 0) goto L26
            if (r1 == r3) goto L22
            if (r1 == r7) goto L1e
            if (r1 != r6) goto L16
            goto L1e
        L16:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1e:
            defpackage.wx3.H(r13)
            goto L67
        L22:
            defpackage.wx3.H(r13)
            goto L36
        L26:
            defpackage.wx3.H(r13)
            int r8 = r12.Y
            if (r8 != r3) goto L4f
            r12.X = r3
            java.lang.Object r13 = defpackage.xg9.a(r5, r12)
            if (r13 != r0) goto L36
            return r0
        L36:
            r12.X = r7
            r5.getClass()
            int r6 = r2.a
            r7 = 0
            int r8 = r12.Y
            eja r9 = r12.x0
            r10 = 1
            r11 = r12
            java.lang.Object r12 = r5.h(r6, r7, r8, r9, r10, r11)
            if (r12 != r0) goto L4b
            goto L4c
        L4b:
            r12 = r4
        L4c:
            if (r12 != r0) goto L67
            return r0
        L4f:
            r12.X = r6
            r5.getClass()
            int r6 = r2.a
            ln7 r7 = r12.y0
            eja r9 = r12.x0
            r10 = 0
            r11 = r12
            java.lang.Object r12 = r5.h(r6, r7, r8, r9, r10, r11)
            if (r12 != r0) goto L63
            goto L64
        L63:
            r12 = r4
        L64:
            if (r12 != r0) goto L67
            return r0
        L67:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vg9.o(java.lang.Object):java.lang.Object");
    }
}
