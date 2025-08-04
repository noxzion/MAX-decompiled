package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o19 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ t97 Y;
    public final /* synthetic */ x19 Z;
    public final /* synthetic */ t97 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o19(t97 t97Var, t97 t97Var2, x19 x19Var, Continuation continuation) {
        super(2, continuation);
        this.Y = t97Var;
        this.Z = x19Var;
        this.w0 = t97Var2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((o19) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        x19 x19Var = this.Z;
        return new o19(this.Y, this.w0, x19Var, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r5.X
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 != r3) goto L11
            defpackage.wx3.H(r6)
            goto L45
        L11:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L19:
            defpackage.wx3.H(r6)
            goto L31
        L1d:
            defpackage.wx3.H(r6)
            t97 r6 = r5.Y
            java.lang.Object r6 = r6.getValue()
            ap3 r6 = (defpackage.ap3) r6
            r5.X = r4
            java.lang.Object r6 = r6.d(r5)
            if (r6 != r0) goto L31
            return r0
        L31:
            tf3 r6 = (defpackage.tf3) r6
            n19 r1 = new n19
            t97 r4 = r5.w0
            r1.<init>(r4, r6, r2)
            r5.X = r3
            r3 = 100
            java.lang.Object r6 = defpackage.ez3.m0(r3, r1, r5)
            if (r6 != r0) goto L45
            return r0
        L45:
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            if (r6 == 0) goto L64
            x19 r5 = r5.Z
            grd r5 = r5.z0
            java.lang.Object r0 = r5.getValue()
            wna r0 = (defpackage.wna) r0
            dk r0 = r0.a()
            androidx.core.graphics.drawable.IconCompat r6 = androidx.core.graphics.drawable.IconCompat.b(r6)
            r0.X = r6
            wna r6 = r0.a()
            r5.m(r2, r6)
        L64:
            jue r5 = defpackage.jue.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o19.o(java.lang.Object):java.lang.Object");
    }
}
