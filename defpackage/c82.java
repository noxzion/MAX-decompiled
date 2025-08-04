package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class c82 extends l5e implements i26 {
    public b92 X;
    public int Y;
    public final /* synthetic */ b92 Z;
    public final /* synthetic */ String w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c82(b92 b92Var, String str, Continuation continuation) {
        super(2, continuation);
        this.Z = b92Var;
        this.w0 = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((c82) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new c82(this.Z, this.w0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b3 A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r12) {
        /*
            r11 = this;
            r0 = 4
            pu3 r1 = defpackage.pu3.a
            int r2 = r11.Y
            jue r3 = defpackage.jue.a
            r4 = 1
            java.lang.String r5 = r11.w0
            r6 = 3
            r7 = 2
            b92 r8 = r11.Z
            if (r2 == 0) goto L34
            if (r2 == r4) goto L30
            if (r2 == r7) goto L2c
            if (r2 == r6) goto L25
            if (r2 != r0) goto L1d
            defpackage.wx3.H(r12)
            goto Lb3
        L1d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L25:
            b92 r8 = r11.X
            defpackage.wx3.H(r12)
            goto La5
        L2c:
            defpackage.wx3.H(r12)
            goto L94
        L30:
            defpackage.wx3.H(r12)
            goto L64
        L34:
            defpackage.wx3.H(r12)
            java.lang.String r12 = defpackage.b92.O0
            udc r12 = r8.e()
            r11.Y = r4
            r12.getClass()
            java.lang.String r2 = "SELECT options FROM chat_folder WHERE id=? "
            pec r2 = defpackage.pec.a(r4, r2)
            if (r5 != 0) goto L4e
            r2.W(r4)
            goto L51
        L4e:
            r2.f(r4, r5)
        L51:
            android.os.CancellationSignal r9 = new android.os.CancellationSignal
            r9.<init>()
            sdc r10 = new sdc
            r10.<init>(r12, r2, r0)
            aec r12 = r12.a
            java.lang.Object r12 = defpackage.r1g.g(r12, r9, r10, r11)
            if (r12 != r1) goto L64
            return r1
        L64:
            byte[] r12 = (byte[]) r12
            java.util.Set r12 = defpackage.kjd.u(r12)
            fr5 r2 = defpackage.fr5.c
            boolean r12 = r12.contains(r2)
            if (r12 == 0) goto L7a
            java.lang.String r11 = defpackage.b92.O0
            java.lang.String r12 = "try to delete not deleted folder!"
            defpackage.udd.U(r11, r12)
            return r3
        L7a:
            java.lang.String r12 = defpackage.b92.O0
            udc r12 = r8.e()
            r11.Y = r7
            r12.getClass()
            ndc r2 = new ndc
            r7 = 0
            r2.<init>(r12, r5, r7)
            aec r12 = r12.a
            java.lang.Object r12 = defpackage.a24.m0(r12, r2, r11)
            if (r12 != r1) goto L94
            return r1
        L94:
            java.lang.String r12 = defpackage.b92.O0
            udc r12 = r8.e()
            r11.X = r8
            r11.Y = r6
            java.lang.Object r12 = r12.d(r11)
            if (r12 != r1) goto La5
            return r1
        La5:
            java.util.List r12 = (java.util.List) r12
            r2 = 0
            r11.X = r2
            r11.Y = r0
            java.lang.Object r11 = defpackage.b92.j(r8, r12, r4, r11)
            if (r11 != r1) goto Lb3
            return r1
        Lb3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c82.o(java.lang.Object):java.lang.Object");
    }
}
