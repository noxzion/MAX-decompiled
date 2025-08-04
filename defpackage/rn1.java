package defpackage;

/* loaded from: classes.dex */
public final class rn1 extends q02 {
    public final i26 Y;

    public rn1(i26 i26Var, hu3 hu3Var, int i, int i2) {
        super(i26Var, hu3Var, i, i2, 0);
        this.Y = i26Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.q02, defpackage.p02
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(defpackage.d5b r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.qn1
            if (r0 == 0) goto L13
            r0 = r6
            qn1 r0 = (defpackage.qn1) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            qn1 r0 = new qn1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            d5b r5 = r0.o
            defpackage.wx3.H(r6)
            goto L3f
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.wx3.H(r6)
            r0.o = r5
            r0.Z = r3
            java.lang.Object r4 = super.h(r5, r0)
            if (r4 != r1) goto L3f
            return r1
        L3f:
            a5b r5 = (defpackage.a5b) r5
            i02 r4 = r5.a
            boolean r4 = r4.p()
            if (r4 == 0) goto L4c
            jue r4 = defpackage.jue.a
            return r4
        L4c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rn1.h(d5b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.q02, defpackage.p02
    public final p02 j(hu3 hu3Var, int i, int i2) {
        return new rn1(this.Y, hu3Var, i, i2);
    }
}
