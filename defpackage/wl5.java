package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class wl5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pj5 Z;
    public final /* synthetic */ k26 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl5(gj4 gj4Var, ox2 ox2Var, Continuation continuation) {
        super(2, continuation);
        this.Z = gj4Var;
        this.w0 = ox2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wl5) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wl5 wl5Var = new wl5((gj4) this.Z, (ox2) this.w0, continuation);
        wl5Var.Y = obj;
        return wl5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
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
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r5 = r5.Y
            vl5 r5 = (defpackage.vl5) r5
            defpackage.wx3.H(r6)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L11
            goto L3c
        L11:
            r6 = move-exception
            goto L38
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1b:
            defpackage.wx3.H(r6)
            java.lang.Object r6 = r5.Y
            rj5 r6 = (defpackage.rj5) r6
            pj5 r1 = r5.Z
            vl5 r3 = new vl5
            k26 r4 = r5.w0
            r3.<init>(r4, r6)
            r5.Y = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L36
            r5.X = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L36
            java.lang.Object r5 = r1.c(r3, r5)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L36
            if (r5 != r0) goto L3c
            return r0
        L36:
            r6 = move-exception
            r5 = r3
        L38:
            java.lang.Object r0 = r6.a
            if (r0 != r5) goto L3f
        L3c:
            jue r5 = defpackage.jue.a
            return r5
        L3f:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wl5.o(java.lang.Object):java.lang.Object");
    }
}
