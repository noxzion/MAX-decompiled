package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class iq9 extends l5e implements i26 {
    public i22 X;
    public int Y;
    public final /* synthetic */ kq9 Z;
    public final /* synthetic */ long w0;
    public final /* synthetic */ long x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq9(kq9 kq9Var, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.Z = kq9Var;
        this.w0 = j;
        this.x0 = j2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((iq9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new iq9(this.Z, this.w0, this.x0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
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
            jue r2 = defpackage.jue.a
            r3 = 3
            r4 = 2
            r5 = 1
            kq9 r6 = r10.Z
            if (r1 == 0) goto L29
            if (r1 == r5) goto L25
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            defpackage.wx3.H(r11)
            goto L78
        L17:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1f:
            i22 r1 = r10.X
            defpackage.wx3.H(r11)
            goto L54
        L25:
            defpackage.wx3.H(r11)
            goto L41
        L29:
            defpackage.wx3.H(r11)
            t97 r11 = r6.b
            java.lang.Object r11 = r11.getValue()
            bv2 r11 = (defpackage.bv2) r11
            r10.Y = r5
            aw2 r11 = (defpackage.aw2) r11
            long r7 = r10.w0
            java.lang.Comparable r11 = r11.j(r7, r10)
            if (r11 != r0) goto L41
            return r0
        L41:
            r1 = r11
            i22 r1 = (defpackage.i22) r1
            if (r1 != 0) goto L47
            return r2
        L47:
            r10.X = r1
            r10.Y = r4
            long r4 = r10.x0
            java.lang.Object r11 = defpackage.kq9.b(r6, r1, r4, r10)
            if (r11 != r0) goto L54
            return r0
        L54:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L78
            t97 r11 = r6.X
            java.lang.Object r11 = r11.getValue()
            r4 = r11
            mr9 r4 = (defpackage.mr9) r4
            o62 r11 = r1.b
            long r5 = r11.a
            r11 = 0
            r10.X = r11
            r10.Y = r3
            long r7 = r10.x0
            r9 = r10
            java.lang.Object r10 = r4.g(r5, r7, r9)
            if (r10 != r0) goto L78
            return r0
        L78:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iq9.o(java.lang.Object):java.lang.Object");
    }
}
