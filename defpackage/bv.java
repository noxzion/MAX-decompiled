package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bv extends l5e implements i26 {
    public int X;
    public int Y;
    public final /* synthetic */ yc4 Z;
    public final /* synthetic */ yc4 w0;
    public final /* synthetic */ fw x0;
    public final /* synthetic */ long y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv(zc4 zc4Var, zc4 zc4Var2, fw fwVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Z = zc4Var;
        this.w0 = zc4Var2;
        this.x0 = fwVar;
        this.y0 = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bv) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new bv((zc4) this.Z, (zc4) this.w0, this.x0, this.y0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r8) {
        /*
            r7 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r7.Y
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            defpackage.wx3.H(r8)
            goto L67
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1b:
            int r1 = r7.X
            defpackage.wx3.H(r8)
            goto L46
        L21:
            defpackage.wx3.H(r8)
            goto L33
        L25:
            defpackage.wx3.H(r8)
            r7.Y = r4
            yc4 r8 = r7.Z
            java.lang.Object r8 = r8.a(r7)
            if (r8 != r0) goto L33
            return r0
        L33:
            java.lang.Number r8 = (java.lang.Number) r8
            int r1 = r8.intValue()
            r7.X = r1
            r7.Y = r3
            yc4 r8 = r7.w0
            java.lang.Object r8 = r8.a(r7)
            if (r8 != r0) goto L46
            return r0
        L46:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            if (r1 > 0) goto L50
            if (r8 <= 0) goto L67
        L50:
            k77[] r8 = defpackage.fw.F
            fw r8 = r7.x0
            long r3 = r8.i()
            long r5 = r7.y0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L67
            r7.Y = r2
            java.lang.Object r7 = r8.s(r5, r7)
            if (r7 != r0) goto L67
            return r0
        L67:
            jue r7 = defpackage.jue.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv.o(java.lang.Object):java.lang.Object");
    }
}
