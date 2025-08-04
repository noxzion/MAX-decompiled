package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class jq9 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ kq9 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq9(kq9 kq9Var, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.Y = kq9Var;
        this.Z = j;
        this.w0 = j2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jq9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jq9(this.Y, this.Z, this.w0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c9 A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r13) {
        /*
            r12 = this;
            pu3 r6 = defpackage.pu3.a
            int r0 = r12.X
            r7 = 5
            r8 = 4
            r1 = 3
            r2 = 2
            r3 = 1
            long r9 = r12.Z
            kq9 r11 = r12.Y
            if (r0 == 0) goto L3a
            if (r0 == r3) goto L35
            if (r0 == r2) goto L30
            if (r0 == r1) goto L2b
            if (r0 == r8) goto L26
            if (r0 != r7) goto L1e
            defpackage.wx3.H(r13)
            goto Lca
        L1e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L26:
            defpackage.wx3.H(r13)
            r0 = r13
            goto L91
        L2b:
            defpackage.wx3.H(r13)
            r0 = r13
            goto L76
        L30:
            defpackage.wx3.H(r13)
            r0 = r13
            goto L5f
        L35:
            defpackage.wx3.H(r13)
            r0 = r13
            goto L50
        L3a:
            defpackage.wx3.H(r13)
            t97 r0 = r11.b
            java.lang.Object r0 = r0.getValue()
            bv2 r0 = (defpackage.bv2) r0
            r12.X = r3
            aw2 r0 = (defpackage.aw2) r0
            java.lang.Object r0 = r0.k(r9, r12)
            if (r0 != r6) goto L50
            return r6
        L50:
            i22 r0 = (defpackage.i22) r0
            if (r0 == 0) goto L66
            r12.X = r2
            long r1 = r12.w0
            java.lang.Object r0 = defpackage.kq9.b(r11, r0, r1, r12)
            if (r0 != r6) goto L5f
            return r6
        L5f:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L7c
        L66:
            r12.X = r1
            long r1 = r12.Z
            long r3 = r12.w0
            kq9 r0 = r12.Y
            r5 = r12
            java.lang.Object r0 = r0.c(r1, r3, r5)
            if (r0 != r6) goto L76
            return r6
        L76:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L7c:
            if (r0 == 0) goto Lca
            t97 r0 = r11.b
            java.lang.Object r0 = r0.getValue()
            bv2 r0 = (defpackage.bv2) r0
            r12.X = r8
            aw2 r0 = (defpackage.aw2) r0
            java.lang.Object r0 = r0.k(r9, r12)
            if (r0 != r6) goto L91
            return r6
        L91:
            i22 r0 = (defpackage.i22) r0
            if (r0 == 0) goto Lb4
            o62 r0 = r0.b
            int r1 = r0.m
            if (r1 <= 0) goto La7
            t97 r0 = r11.o
            java.lang.Object r0 = r0.getValue()
            p7a r0 = (defpackage.p7a) r0
            r0.f(r9)
            goto Lb4
        La7:
            t97 r1 = r11.o
            java.lang.Object r1 = r1.getValue()
            p7a r1 = (defpackage.p7a) r1
            long r2 = r0.a
            r1.a(r2)
        Lb4:
            t97 r0 = r11.X
            java.lang.Object r0 = r0.getValue()
            mr9 r0 = (defpackage.mr9) r0
            r12.X = r7
            long r1 = r12.Z
            long r3 = r12.w0
            r5 = r12
            java.lang.Object r0 = r0.g(r1, r3, r5)
            if (r0 != r6) goto Lca
            return r6
        Lca:
            jue r0 = defpackage.jue.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jq9.o(java.lang.Object):java.lang.Object");
    }
}
