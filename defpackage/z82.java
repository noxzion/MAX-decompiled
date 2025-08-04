package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z82 extends l5e implements i26 {
    public b92 X;
    public int Y;
    public final /* synthetic */ b92 Z;
    public final /* synthetic */ String w0;
    public final /* synthetic */ String x0;
    public final /* synthetic */ CharSequence y0 = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z82(b92 b92Var, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.Z = b92Var;
        this.w0 = str;
        this.x0 = str2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((z82) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new z82(this.Z, this.w0, this.x0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006f A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r11) {
        /*
            r10 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r10.Y
            r2 = 1
            r3 = 0
            b92 r4 = r10.Z
            r5 = 3
            r6 = 2
            if (r1 == 0) goto L28
            if (r1 == r2) goto L24
            if (r1 == r6) goto L1e
            if (r1 != r5) goto L16
            defpackage.wx3.H(r11)
            goto L70
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1e:
            b92 r4 = r10.X
            defpackage.wx3.H(r11)
            goto L63
        L24:
            defpackage.wx3.H(r11)
            goto L52
        L28:
            defpackage.wx3.H(r11)
            java.lang.String r11 = defpackage.b92.O0
            udc r11 = r4.e()
            java.lang.CharSequence r1 = r10.y0
            if (r1 == 0) goto L3a
            java.lang.String r1 = r1.toString()
            goto L3b
        L3a:
            r1 = r3
        L3b:
            r10.Y = r2
            r11.getClass()
            rdc r7 = new rdc
            java.lang.String r8 = r10.x0
            java.lang.String r9 = r10.w0
            r7.<init>(r11, r8, r1, r9)
            aec r11 = r11.a
            java.lang.Object r11 = defpackage.r1g.h(r11, r7, r10)
            if (r11 != r0) goto L52
            return r0
        L52:
            java.lang.String r11 = defpackage.b92.O0
            udc r11 = r4.e()
            r10.X = r4
            r10.Y = r6
            java.lang.Object r11 = r11.d(r10)
            if (r11 != r0) goto L63
            return r0
        L63:
            java.util.List r11 = (java.util.List) r11
            r10.X = r3
            r10.Y = r5
            java.lang.Object r10 = defpackage.b92.j(r4, r11, r2, r10)
            if (r10 != r0) goto L70
            return r0
        L70:
            jue r10 = defpackage.jue.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z82.o(java.lang.Object):java.lang.Object");
    }
}
