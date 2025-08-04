package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kg3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ bh3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg3(bh3 bh3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = bh3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((kg3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new kg3(this.Y, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0084 -> B:24:0x0087). Please report as a decompilation issue!!! */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r8) {
        /*
            r7 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r7.X
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            bh3 r6 = r7.Y
            if (r1 == 0) goto L26
            if (r1 == r4) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            defpackage.wx3.H(r8)
            goto L87
        L16:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1e:
            defpackage.wx3.H(r8)
            goto L47
        L22:
            defpackage.wx3.H(r8)
            goto L32
        L26:
            defpackage.wx3.H(r8)
            r7.X = r4
            java.lang.Object r8 = defpackage.bh3.r(r6, r7)
            if (r8 != r0) goto L32
            return r0
        L32:
            bg3 r8 = (defpackage.bg3) r8
            grd r1 = r6.y0
            java.util.List r8 = java.util.Collections.singletonList(r8)
            r1.m(r5, r8)
            r7.X = r3
            r8 = 0
            java.io.Serializable r8 = defpackage.bh3.q(r6, r8, r7)
            if (r8 != r0) goto L47
            return r0
        L47:
            wia r8 = (defpackage.wia) r8
            java.lang.Object r1 = r8.a
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r8 = r8.b
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            grd r3 = r6.y0
            java.lang.Object r4 = r3.getValue()
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.ArrayList r1 = defpackage.o23.i0(r4, r1)
            r3.m(r5, r1)
        L64:
            grd r1 = r6.y0
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            int r1 = r1.size()
            if (r1 >= r8) goto La5
            grd r8 = r6.y0
            java.lang.Object r8 = r8.getValue()
            java.util.List r8 = (java.util.List) r8
            int r8 = r8.size()
            r7.X = r2
            java.io.Serializable r8 = defpackage.bh3.q(r6, r8, r7)
            if (r8 != r0) goto L87
            return r0
        L87:
            wia r8 = (defpackage.wia) r8
            java.lang.Object r1 = r8.a
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r8 = r8.b
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            grd r3 = r6.y0
            java.lang.Object r4 = r3.getValue()
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.ArrayList r1 = defpackage.o23.i0(r4, r1)
            r3.m(r5, r1)
            goto L64
        La5:
            jue r7 = defpackage.jue.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kg3.o(java.lang.Object):java.lang.Object");
    }
}
