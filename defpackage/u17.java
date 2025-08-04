package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u17 extends l5e implements i26 {
    public tf3 X;
    public int Y;
    public final /* synthetic */ w17 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u17(w17 w17Var, Continuation continuation) {
        super(2, continuation);
        this.Z = w17Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((u17) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new u17(this.Z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cf A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r17) {
        /*
            r16 = this;
            r7 = r16
            pu3 r8 = defpackage.pu3.a
            int r0 = r7.Y
            jue r9 = defpackage.jue.a
            r10 = 0
            r11 = 3
            r1 = 2
            r2 = 1
            w17 r12 = r7.Z
            if (r0 == 0) goto L32
            if (r0 == r2) goto L2c
            if (r0 == r1) goto L23
            if (r0 != r11) goto L1b
            defpackage.wx3.H(r17)
            goto Lcf
        L1b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L23:
            tf3 r0 = r7.X
            defpackage.wx3.H(r17)
            r13 = r0
            r0 = r17
            goto L6f
        L2c:
            defpackage.wx3.H(r17)
            r0 = r17
            goto L46
        L32:
            defpackage.wx3.H(r17)
            t97 r0 = r12.c
            java.lang.Object r0 = r0.getValue()
            ap3 r0 = (defpackage.ap3) r0
            r7.Y = r2
            java.lang.Object r0 = r0.d(r7)
            if (r0 != r8) goto L46
            return r8
        L46:
            r13 = r0
            tf3 r13 = (defpackage.tf3) r13
            fj0 r0 = defpackage.fj0.c
            java.lang.String r0 = r13.p(r0)
            if (r0 == 0) goto L72
            fr6 r2 = defpackage.a06.u()
            r3 = 6
            tr6 r3 = defpackage.bz9.b(r0, r10, r3)
            r7.X = r13
            r7.Y = r1
            r4 = 0
            r6 = 14
            r14 = 0
            r0 = r2
            r1 = r3
            r2 = r14
            r5 = r16
            java.lang.Object r0 = defpackage.hhd.t(r0, r1, r2, r4, r5, r6)
            if (r0 != r8) goto L6f
            return r8
        L6f:
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            goto L73
        L72:
            r0 = r10
        L73:
            mjb r1 = new mjb
            java.lang.String r2 = r13.d()
            if (r2 != 0) goto L7d
            java.lang.String r2 = ""
        L7d:
            java.lang.String r3 = r13.j()
            mk9 r4 = one.me.sdk.uikit.qr.QrCodeGenerator.a
            t97 r4 = r12.X
            java.lang.Object r4 = r4.getValue()
            xzc r4 = (defpackage.xzc) r4
            vqc r4 = (defpackage.vqc) r4
            r4.getClass()
            ru.ok.tamtam.android.prefs.PmsKey r5 = ru.ok.tamtam.android.prefs.PmsKey.f47invitelink
            java.lang.String r6 = "https://max.ru"
            java.lang.String r4 = r4.q(r5, r6)
            r5 = 244(0xf4, float:3.42E-43)
            float r5 = (float) r5
            android.content.res.Resources r6 = defpackage.dh4.c()
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            float r6 = r6.density
            float r5 = r5 * r6
            int r5 = defpackage.a24.X(r5)
            r6 = 24
            float r6 = (float) r6
            android.content.res.Resources r13 = defpackage.dh4.c()
            android.util.DisplayMetrics r13 = r13.getDisplayMetrics()
            float r13 = r13.density
            float r6 = r6 * r13
            int r6 = defpackage.a24.X(r6)
            android.graphics.Bitmap r0 = one.me.sdk.uikit.qr.QrCodeGenerator.a(r4, r5, r6, r0)
            r1.<init>(r2, r3, r0)
            r7.X = r10
            r7.Y = r11
            grd r0 = r12.Z
            r0.m(r10, r1)
            if (r9 != r8) goto Lcf
            return r8
        Lcf:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u17.o(java.lang.Object):java.lang.Object");
    }
}
