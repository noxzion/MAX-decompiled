package defpackage;

/* loaded from: classes.dex */
public final class acc {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public acc(t97 t97Var, t97 t97Var2, t97 t97Var3, int i) {
        switch (i) {
            case 1:
                this.a = t97Var3;
                this.b = t97Var;
                this.c = t97Var2;
                break;
            default:
                this.a = t97Var;
                this.b = t97Var2;
                this.c = t97Var3;
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kotlin.coroutines.Continuation r25) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            boolean r2 = r1 instanceof defpackage.brf
            if (r2 == 0) goto L17
            r2 = r1
            brf r2 = (defpackage.brf) r2
            int r3 = r2.Z
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.Z = r3
            goto L1c
        L17:
            brf r2 = new brf
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.X
            pu3 r3 = defpackage.pu3.a
            int r4 = r2.Z
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L36
            if (r4 != r5) goto L2e
            acc r0 = r2.o
            defpackage.wx3.H(r1)
            goto L93
        L2e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L36:
            defpackage.wx3.H(r1)
            t97 r1 = r0.b
            java.lang.Object r1 = r1.getValue()
            xzc r1 = (defpackage.xzc) r1
            vqc r1 = (defpackage.vqc) r1
            r1.getClass()
            ru.ok.tamtam.android.prefs.PmsKey r4 = ru.ok.tamtam.android.prefs.PmsKey.f126welcomestickerids
            java.lang.String r4 = r4.name()
            java.util.List r1 = r1.g(r4, r6)
            r4 = 0
            if (r1 == 0) goto L5d
            java.lang.String[] r7 = new java.lang.String[r4]
            java.lang.Object[] r1 = r1.toArray(r7)
            java.lang.String[] r1 = (java.lang.String[]) r1
            if (r1 != 0) goto L5f
        L5d:
            java.lang.String[] r1 = new java.lang.String[r4]
        L5f:
            int r4 = r1.length
            if (r4 != 0) goto L63
            return r6
        L63:
            jxb r4 = defpackage.kxb.a
            int r7 = r1.length
            if (r7 == 0) goto Lcc
            int r7 = r1.length
            r4.getClass()
            d3 r4 = defpackage.kxb.b
            int r4 = r4.g(r7)
            r1 = r1[r4]
            if (r1 == 0) goto Lcb
            java.lang.Long r1 = defpackage.o0e.H(r1)
            if (r1 == 0) goto Lcb
            long r7 = r1.longValue()
            t97 r1 = r0.a
            java.lang.Object r1 = r1.getValue()
            kvd r1 = (defpackage.kvd) r1
            r2.o = r0
            r2.Z = r5
            java.io.Serializable r1 = r1.a(r7, r2)
            if (r1 != r3) goto L93
            return r3
        L93:
            osd r1 = (defpackage.osd) r1
            if (r1 == 0) goto Lcb
            ktd r2 = new ktd
            t97 r0 = r0.c
            java.lang.Object r0 = r0.getValue()
            jb5 r0 = (defpackage.jb5) r0
            kb5 r0 = (defpackage.kb5) r0
            boolean r0 = r0.v()
            if (r0 == 0) goto Lab
            java.lang.String r6 = r1.D0
        Lab:
            r16 = r6
            r20 = 0
            r21 = 0
            long r8 = r1.a
            long r12 = r1.z0
            r10 = r12
            java.lang.String r14 = r1.w0
            java.lang.String r15 = r1.A0
            int r0 = r1.b
            r17 = r0
            int r0 = r1.c
            r18 = r0
            r19 = 0
            r23 = 7744(0x1e40, float:1.0852E-41)
            r7 = r2
            r7.<init>(r8, r10, r12, r14, r15, r16, r17, r18, r19, r20, r21, r23)
            r6 = r2
        Lcb:
            return r6
        Lcc:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "Array is empty."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.acc.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
