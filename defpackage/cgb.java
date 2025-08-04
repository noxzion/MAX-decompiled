package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cgb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fgb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgb(fgb fgbVar, Continuation continuation) {
        super(2, continuation);
        this.Y = fgbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((cgb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new cgb(this.Y, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r6) {
        /*
            r5 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r5.X
            r2 = 2
            r3 = 1
            fgb r4 = r5.Y
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            defpackage.wx3.H(r6)
            goto L37
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1a:
            defpackage.wx3.H(r6)
            goto L2c
        L1e:
            defpackage.wx3.H(r6)
            h5b r6 = r4.T0
            r5.X = r3
            java.lang.Object r6 = r6.B(r5)
            if (r6 != r0) goto L2c
            return r0
        L2c:
            h5b r6 = r4.T0
            r5.X = r2
            java.lang.Object r6 = r6.n(r5)
            if (r6 != r0) goto L37
            return r0
        L37:
            i22 r6 = (defpackage.i22) r6
            if (r6 == 0) goto L49
            l05 r5 = r4.F0
            vdb r0 = new vdb
            r6b r1 = defpackage.r6b.c
            long r2 = r6.a
            r0.<init>(r2, r1)
            defpackage.taf.o(r5, r0)
        L49:
            jue r5 = defpackage.jue.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cgb.o(java.lang.Object):java.lang.Object");
    }
}
