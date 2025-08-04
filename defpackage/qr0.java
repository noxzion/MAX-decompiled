package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qr0 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr0(long j, Continuation continuation) {
        super(2, continuation);
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((qr0) n((rj5) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        qr0 qr0Var = new qr0(this.Z, continuation);
        qr0Var.Y = obj;
        return qr0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004c -> B:7:0x0013). Please report as a decompilation issue!!! */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r7) {
        /*
            r6 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r6.X
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L25
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r1 = r6.Y
            rj5 r1 = (defpackage.rj5) r1
            defpackage.wx3.H(r7)
        L13:
            r7 = r1
            goto L2c
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1d:
            java.lang.Object r1 = r6.Y
            rj5 r1 = (defpackage.rj5) r1
            defpackage.wx3.H(r7)
            goto L42
        L25:
            defpackage.wx3.H(r7)
            java.lang.Object r7 = r6.Y
            rj5 r7 = (defpackage.rj5) r7
        L2c:
            hu3 r1 = r6.b
            boolean r1 = defpackage.lp.u(r1)
            if (r1 == 0) goto L4f
            r6.Y = r7
            r6.X = r3
            long r4 = r6.Z
            java.lang.Object r1 = defpackage.ek8.r(r4, r6)
            if (r1 != r0) goto L41
            return r0
        L41:
            r1 = r7
        L42:
            so5 r7 = defpackage.so5.a
            r6.Y = r1
            r6.X = r2
            java.lang.Object r7 = r1.a(r7, r6)
            if (r7 != r0) goto L13
            return r0
        L4f:
            jue r6 = defpackage.jue.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr0.o(java.lang.Object):java.lang.Object");
    }
}
