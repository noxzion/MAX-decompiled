package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ug9 extends l5e implements i26 {
    public ln7 X;
    public eja Y;
    public int Z;
    public final /* synthetic */ xg9 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug9(xg9 xg9Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = xg9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ug9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ug9(this.w0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2 A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r10) {
        /*
            r9 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r9.Z
            jue r2 = defpackage.jue.a
            r3 = 2
            r4 = 1
            xg9 r5 = r9.w0
            if (r1 == 0) goto L25
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L15
            defpackage.wx3.H(r10)
            goto Lc2
        L15:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1d:
            eja r1 = r9.Y
            ln7 r6 = r9.X
            defpackage.wx3.H(r10)
            goto L47
        L25:
            defpackage.wx3.H(r10)
            java.util.concurrent.atomic.AtomicReference r10 = r5.k
            java.lang.Object r10 = r10.get()
            r6 = r10
            ln7 r6 = (defpackage.ln7) r6
            java.util.concurrent.atomic.AtomicReference r10 = r5.j
            java.lang.Object r10 = r10.get()
            r1 = r10
            eja r1 = (defpackage.eja) r1
            r9.X = r6
            r9.Y = r1
            r9.Z = r4
            java.lang.Object r10 = defpackage.xg9.a(r5, r9)
            if (r10 != r0) goto L47
            return r0
        L47:
            if (r1 != 0) goto L4b
            eja r1 = defpackage.eja.e
        L4b:
            r10 = 0
            r9.X = r10
            r9.Y = r10
            r9.Z = r3
            r5.getClass()
            if (r6 == 0) goto L62
            java.util.Map r7 = r6.e
            if (r7 == 0) goto L62
            java.lang.String r8 = "screen_to"
            java.lang.Object r7 = r7.get(r8)
            goto L63
        L62:
            r7 = r10
        L63:
            boolean r8 = r7 instanceof java.lang.Integer
            if (r8 == 0) goto L6a
            java.lang.Integer r7 = (java.lang.Integer) r7
            goto L6b
        L6a:
            r7 = r10
        L6b:
            if (r7 != 0) goto L6e
            goto L8a
        L6e:
            int r8 = r7.intValue()
            if (r8 != r4) goto L8a
            if (r6 == 0) goto L81
            java.util.Map r4 = r6.e
            if (r4 == 0) goto L81
            java.lang.String r7 = "screen_from"
            java.lang.Object r4 = r4.get(r7)
            goto L82
        L81:
            r4 = r10
        L82:
            boolean r7 = r4 instanceof java.lang.Integer
            if (r7 == 0) goto L89
            r10 = r4
            java.lang.Integer r10 = (java.lang.Integer) r10
        L89:
            r7 = r10
        L8a:
            if (r7 != 0) goto L99
            java.lang.Class<xg9> r9 = defpackage.xg9.class
            java.lang.String r9 = r9.getName()
            java.lang.String r10 = "Can't send WARM_START event because last screenTo is empty"
            defpackage.udd.U(r9, r10)
        L97:
            r9 = r2
            goto Lbf
        L99:
            int r10 = r7.intValue()
            ht7 r10 = r5.b(r10, r6, r1)
            ln7 r10 = r5.c(r3, r10)
            java.util.concurrent.atomic.AtomicReference r1 = r5.k
            zx0 r3 = new zx0
            r4 = 8
            r3.<init>(r4, r10)
            r1.updateAndGet(r3)
            t97 r1 = r5.c
            java.lang.Object r1 = r1.getValue()
            bd r1 = (defpackage.bd) r1
            java.lang.Object r9 = r1.k(r10, r9)
            if (r9 != r0) goto L97
        Lbf:
            if (r9 != r0) goto Lc2
            return r0
        Lc2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ug9.o(java.lang.Object):java.lang.Object");
    }
}
