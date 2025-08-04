package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o82 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ b92 Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o82(b92 b92Var, long j, Continuation continuation) {
        super(2, continuation);
        this.Z = b92Var;
        this.w0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((o82) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        o82 o82Var = new o82(this.Z, this.w0, continuation);
        o82Var.Y = obj;
        return o82Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006a A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 3
            pu3 r1 = defpackage.pu3.a
            int r2 = r8.X
            r3 = 1
            b92 r4 = r8.Z
            r5 = 2
            if (r2 == 0) goto L2a
            if (r2 == r3) goto L26
            if (r2 == r5) goto L1d
            if (r2 != r0) goto L15
            defpackage.wx3.H(r9)
            goto L6b
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1d:
            java.lang.Object r2 = r8.Y
            r4 = r2
            b92 r4 = (defpackage.b92) r4
            defpackage.wx3.H(r9)
            goto L5d
        L26:
            defpackage.wx3.H(r9)     // Catch: java.lang.Throwable -> L4c
            goto L4c
        L2a:
            defpackage.wx3.H(r9)
            java.lang.Object r9 = r8.Y
            ou3 r9 = (defpackage.ou3) r9
            long r6 = r8.w0
            java.lang.String r9 = defpackage.b92.O0     // Catch: java.lang.Throwable -> L4c
            udc r9 = r4.e()     // Catch: java.lang.Throwable -> L4c
            r8.X = r3     // Catch: java.lang.Throwable -> L4c
            r9.getClass()     // Catch: java.lang.Throwable -> L4c
            ma5 r2 = new ma5     // Catch: java.lang.Throwable -> L4c
            r2.<init>(r9, r6, r0)     // Catch: java.lang.Throwable -> L4c
            aec r9 = r9.a     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r9 = defpackage.r1g.h(r9, r2, r8)     // Catch: java.lang.Throwable -> L4c
            if (r9 != r1) goto L4c
            return r1
        L4c:
            java.lang.String r9 = defpackage.b92.O0
            udc r9 = r4.e()
            r8.Y = r4
            r8.X = r5
            java.lang.Object r9 = r9.d(r8)
            if (r9 != r1) goto L5d
            return r1
        L5d:
            java.util.List r9 = (java.util.List) r9
            r2 = 0
            r8.Y = r2
            r8.X = r0
            java.lang.Object r8 = defpackage.b92.j(r4, r9, r3, r8)
            if (r8 != r1) goto L6b
            return r1
        L6b:
            jue r8 = defpackage.jue.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o82.o(java.lang.Object):java.lang.Object");
    }
}
