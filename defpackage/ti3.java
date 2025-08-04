package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ti3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ hj3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti3(hj3 hj3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = hj3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ti3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ti3(this.Y, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a5 A[RETURN] */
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
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            hj3 r7 = r11.Y
            if (r1 == 0) goto L2f
            if (r1 == r6) goto L2b
            if (r1 == r5) goto L27
            if (r1 == r4) goto L23
            if (r1 != r3) goto L1b
            defpackage.wx3.H(r12)
            goto La5
        L1b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L23:
            defpackage.wx3.H(r12)
            goto L98
        L27:
            defpackage.wx3.H(r12)
            goto L74
        L2b:
            defpackage.wx3.H(r12)
            goto L44
        L2f:
            defpackage.wx3.H(r12)
            t97 r12 = r7.w
            java.lang.Object r12 = r12.getValue()
            cn3 r12 = (defpackage.cn3) r12
            r11.X = r6
            long r8 = r7.n
            r12.a(r8)
            if (r2 != r0) goto L44
            return r0
        L44:
            r12 = 48
            float r12 = (float) r12
            android.content.res.Resources r1 = defpackage.dh4.c()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            float r12 = r12 * r1
            int r12 = defpackage.a24.X(r12)
            hcd r1 = r7.e
            v9b r6 = new v9b
            int r8 = defpackage.i8a.F0
            hge r9 = new hge
            r9.<init>(r8)
            zx1 r8 = new zx1
            r10 = 19
            r8.<init>(r10, r7)
            r6.<init>(r9, r12, r8)
            r11.X = r5
            java.lang.Object r12 = r1.a(r6, r11)
            if (r12 != r0) goto L74
            return r0
        L74:
            t97 r12 = r7.p
            java.lang.Object r12 = r12.getValue()
            bv2 r12 = (defpackage.bv2) r12
            aw2 r12 = (defpackage.aw2) r12
            long r5 = r7.n
            i22 r12 = r12.q(r5)
            if (r12 == 0) goto L98
            hcd r1 = r7.d
            y8b r5 = new y8b
            long r8 = r12.a
            r5.<init>(r8)
            r11.X = r4
            java.lang.Object r12 = r1.a(r5, r11)
            if (r12 != r0) goto L98
            return r0
        L98:
            hcd r12 = r7.d
            v03 r1 = defpackage.v03.b
            r11.X = r3
            java.lang.Object r11 = r12.a(r1, r11)
            if (r11 != r0) goto La5
            return r0
        La5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti3.o(java.lang.Object):java.lang.Object");
    }
}
