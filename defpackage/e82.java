package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e82 extends l5e implements i26 {
    public b92 X;
    public int Y;
    public final /* synthetic */ b92 Z;
    public final /* synthetic */ String w0;
    public final /* synthetic */ List x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e82(b92 b92Var, String str, List list, Continuation continuation) {
        super(2, continuation);
        this.Z = b92Var;
        this.w0 = str;
        this.x0 = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((e82) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new e82(this.Z, this.w0, this.x0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065 A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r9) {
        /*
            r8 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r8.Y
            r2 = 1
            b92 r3 = r8.Z
            r4 = 3
            r5 = 2
            if (r1 == 0) goto L27
            if (r1 == r2) goto L23
            if (r1 == r5) goto L1d
            if (r1 != r4) goto L15
            defpackage.wx3.H(r9)
            goto L66
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1d:
            b92 r3 = r8.X
            defpackage.wx3.H(r9)
            goto L58
        L23:
            defpackage.wx3.H(r9)
            goto L47
        L27:
            defpackage.wx3.H(r9)
            java.lang.String r9 = defpackage.b92.O0
            udc r9 = r3.e()
            r8.Y = r2
            r9.getClass()
            d25 r1 = new d25
            java.util.List r6 = r8.x0
            java.lang.String r7 = r8.w0
            r1.<init>(r9, r6, r7)
            aec r9 = r9.a
            java.lang.Object r9 = defpackage.r1g.h(r9, r1, r8)
            if (r9 != r0) goto L47
            return r0
        L47:
            java.lang.String r9 = defpackage.b92.O0
            udc r9 = r3.e()
            r8.X = r3
            r8.Y = r5
            java.lang.Object r9 = r9.d(r8)
            if (r9 != r0) goto L58
            return r0
        L58:
            java.util.List r9 = (java.util.List) r9
            r1 = 0
            r8.X = r1
            r8.Y = r4
            java.lang.Object r8 = defpackage.b92.j(r3, r9, r2, r8)
            if (r8 != r0) goto L66
            return r0
        L66:
            jue r8 = defpackage.jue.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e82.o(java.lang.Object):java.lang.Object");
    }
}
