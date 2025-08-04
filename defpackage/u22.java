package defpackage;

/* loaded from: classes2.dex */
public final class u22 implements rj5 {
    public int a;
    public final /* synthetic */ rj5 b;
    public final /* synthetic */ y22 c;
    public final /* synthetic */ long o;

    public u22(rj5 rj5Var, y22 y22Var, long j) {
        this.c = y22Var;
        this.o = j;
        this.b = rj5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // defpackage.rj5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
        /*
            r11 = this;
            r0 = 0
            r1 = 1
            boolean r2 = r13 instanceof defpackage.t22
            if (r2 == 0) goto L15
            r2 = r13
            t22 r2 = (defpackage.t22) r2
            int r3 = r2.X
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            int r3 = r3 - r4
            r2.X = r3
            goto L1a
        L15:
            t22 r2 = new t22
            r2.<init>(r11, r13)
        L1a:
            java.lang.Object r13 = r2.o
            pu3 r3 = defpackage.pu3.a
            int r4 = r2.X
            if (r4 == 0) goto L31
            if (r4 != r1) goto L29
            defpackage.wx3.H(r13)
            goto Lab
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            defpackage.wx3.H(r13)
            int r13 = r11.a
            int r4 = r13 + 1
            r11.a = r4
            if (r13 < 0) goto Lae
            if (r13 != 0) goto La0
            r13 = r12
            tf3 r13 = (defpackage.tf3) r13
            if (r13 == 0) goto La0
            java.lang.String r13 = r13.d()
            if (r13 != 0) goto L4a
            goto La0
        L4a:
            y22 r4 = r11.c
            l05 r4 = r4.A0
            pcb r5 = new pcb
            int r6 = defpackage.l8a.c2
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            jge r7 = new jge
            java.util.List r13 = defpackage.cs.g0(r13)
            r7.<init>(r6, r13)
            kc3 r13 = new kc3
            int r6 = defpackage.j8a.x0
            int r8 = defpackage.l8a.d2
            hge r9 = new hge
            r9.<init>(r8)
            r13.<init>(r6, r9, r1, r0)
            kc3 r6 = new kc3
            int r8 = defpackage.j8a.y0
            int r9 = defpackage.l8a.e2
            hge r10 = new hge
            r10.<init>(r9)
            r9 = 2
            r6.<init>(r8, r10, r9, r0)
            kc3[] r13 = new defpackage.kc3[]{r13, r6}
            java.util.List r13 = defpackage.p23.B(r13)
            long r8 = r11.o
            long[] r6 = new long[r1]
            r6[r0] = r8
            wia r0 = new wia
            java.lang.String r8 = "profile:adminslist:ids_to_delete"
            r0.<init>(r8, r6)
            wia[] r0 = new defpackage.wia[]{r0}
            android.os.Bundle r0 = defpackage.jjd.j(r0)
            r6 = 0
            r5.<init>(r7, r6, r13, r0)
            defpackage.taf.o(r4, r5)
        La0:
            r2.X = r1
            rj5 r11 = r11.b
            java.lang.Object r11 = r11.a(r12, r2)
            if (r11 != r3) goto Lab
            return r3
        Lab:
            jue r11 = defpackage.jue.a
            return r11
        Lae:
            java.lang.ArithmeticException r11 = new java.lang.ArithmeticException
            java.lang.String r12 = "Index overflow has happened"
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u22.a(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
