package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qb3 extends l5e implements i26 {
    public long X;
    public int Y;
    public final /* synthetic */ rb3 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb3(rb3 rb3Var, Continuation continuation) {
        super(2, continuation);
        this.Z = rb3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((qb3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new qb3(this.Z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0043 -> B:14:0x0046). Please report as a decompilation issue!!! */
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
            r2 = -1
            rb3 r4 = r10.Z
            r5 = 1
            if (r1 == 0) goto L1b
            if (r1 != r5) goto L13
            long r6 = r10.X
            defpackage.wx3.H(r11)
            goto L46
        L13:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1b:
            defpackage.wx3.H(r11)
            grd r11 = r4.C0
            java.lang.Object r11 = r11.getValue()
            java.lang.Number r11 = (java.lang.Number) r11
            long r6 = r11.longValue()
        L2a:
            int r11 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r11 >= 0) goto L48
            grd r11 = r4.C0
            java.lang.Long r1 = new java.lang.Long
            r1.<init>(r6)
            r8 = 0
            r11.m(r8, r1)
            r10.X = r6
            r10.Y = r5
            r8 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r11 = defpackage.ek8.q(r8, r10)
            if (r11 != r0) goto L46
            return r0
        L46:
            long r6 = r6 + r2
            goto L2a
        L48:
            jue r10 = defpackage.jue.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qb3.o(java.lang.Object):java.lang.Object");
    }
}
