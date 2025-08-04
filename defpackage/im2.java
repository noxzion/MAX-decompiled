package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class im2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ nn2 Y;
    public final /* synthetic */ int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im2(nn2 nn2Var, int i, Continuation continuation) {
        super(2, continuation);
        this.Y = nn2Var;
        this.Z = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((im2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new im2(this.Y, this.Z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009d A[RETURN] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r14) {
        /*
            r13 = this;
            pu3 r0 = defpackage.pu3.a
            int r1 = r13.X
            jue r2 = defpackage.jue.a
            r3 = 2
            r4 = 1
            nn2 r5 = r13.Y
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L15
            defpackage.wx3.H(r14)
            goto L9e
        L15:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L1d:
            defpackage.wx3.H(r14)
            goto L2d
        L21:
            defpackage.wx3.H(r14)
            r13.X = r4
            java.lang.Object r14 = r5.y(r13)
            if (r14 != r0) goto L2d
            return r0
        L2d:
            java.lang.Number r14 = (java.lang.Number) r14
            long r8 = r14.longValue()
            int r14 = defpackage.qhc.m0
            int r1 = r13.Z
            if (r1 != r14) goto L4d
            t97 r14 = r5.z0
            java.lang.Object r14 = r14.getValue()
            f03 r14 = (defpackage.f03) r14
            lqc r14 = (defpackage.lqc) r14
            long r6 = r14.m()
            r10 = 3600000(0x36ee80, double:1.7786363E-317)
        L4a:
            long r6 = r6 + r10
        L4b:
            r10 = r6
            goto L80
        L4d:
            int r14 = defpackage.qhc.n0
            if (r1 != r14) goto L63
            t97 r14 = r5.z0
            java.lang.Object r14 = r14.getValue()
            f03 r14 = (defpackage.f03) r14
            lqc r14 = (defpackage.lqc) r14
            long r6 = r14.m()
            r10 = 18000000(0x112a880, double:8.8931816E-317)
            goto L4a
        L63:
            int r14 = defpackage.qhc.l0
            if (r1 != r14) goto L79
            t97 r14 = r5.z0
            java.lang.Object r14 = r14.getValue()
            f03 r14 = (defpackage.f03) r14
            lqc r14 = (defpackage.lqc) r14
            long r6 = r14.m()
            r10 = 86400000(0x5265c00, double:4.2687272E-316)
            goto L4a
        L79:
            int r14 = defpackage.qhc.o0
            if (r1 != r14) goto Lb2
            r6 = -1
            goto L4b
        L80:
            k77[] r14 = defpackage.nn2.g1
            pae r14 = r5.u()
            n3a r14 = (defpackage.n3a) r14
            ju3 r14 = r14.b()
            hm2 r1 = new hm2
            nn2 r7 = r13.Y
            r12 = 0
            r6 = r1
            r6.<init>(r7, r8, r10, r12)
            r13.X = r3
            java.lang.Object r13 = defpackage.xs7.U(r14, r1, r13)
            if (r13 != r0) goto L9e
            return r0
        L9e:
            l05 r13 = r5.c1
            dm2 r14 = new dm2
            int r0 = defpackage.rhc.I
            int r1 = defpackage.phc.m
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r1)
            r1 = 0
            r14.<init>(r0, r1, r4, r3)
            defpackage.taf.o(r13, r14)
        Lb2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im2.o(java.lang.Object):java.lang.Object");
    }
}
