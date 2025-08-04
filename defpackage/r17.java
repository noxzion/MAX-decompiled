package defpackage;

/* loaded from: classes.dex */
public final class r17 extends taf implements bd3 {
    public final e3 A0;
    public final e3 B0;
    public final p7c C0;
    public int D0;
    public final t97 X;
    public final t97 Y;
    public final l05 Z;
    public final /* synthetic */ waf b;
    public final t97 c;
    public final t97 o;
    public final hcd w0;
    public final q02 x0;
    public final grd y0;
    public final t0c z0;
    public static final /* synthetic */ k77[] F0 = {new hc9(r17.class, "findContactByPhoneJob", "getFindContactByPhoneJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, r17.class, "jobPhoneValidation", "getJobPhoneValidation()Lkotlinx/coroutines/Job;")};
    public static final g02 E0 = new g02(12);

    public r17() {
        x07 x07Var = x07.a;
        r7e r7eVarD = x07Var.getAccessor().d(u76.class);
        r7e r7eVarD2 = x07Var.getAccessor().d(loa.class);
        r7e r7eVarD3 = x07Var.getAccessor().d(bv2.class);
        r7e r7eVarD4 = x07Var.getAccessor().d(ap3.class);
        r7e r7eVarD5 = x07Var.getAccessor().d(ed3.class);
        r7e r7eVarD6 = x07Var.getAccessor().d(pae.class);
        waf wafVar = new waf(r7eVarD5, new xz6(4));
        this.b = wafVar;
        this.c = r7eVarD;
        this.o = r7eVarD3;
        this.X = r7eVarD4;
        this.Y = r7eVarD6;
        this.Z = new l05(0);
        hcd hcdVarB = icd.b(0, 0, 0, 7);
        this.w0 = hcdVarB;
        this.x0 = ez3.Q(hcdVarB, new ik5(wafVar.o, 2));
        grd grdVarA = hrd.a(u3a.b);
        this.y0 = grdVarA;
        this.z0 = ez3.d0(new da1(grdVarA, this, r7eVarD6, r7eVarD2, 3), this.a, ucd.a, new iv3((v3a) grdVarA.getValue(), Integer.MAX_VALUE, new hge(v5a.j)));
        this.A0 = hwf.t();
        this.B0 = hwf.t();
        this.C0 = new p7c("[^0-9+]");
        this.D0 = Integer.MAX_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object q(defpackage.r17 r6, java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof defpackage.k17
            if (r0 == 0) goto L13
            r0 = r9
            k17 r0 = (defpackage.k17) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            k17 r0 = new k17
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.o
            mge r6 = (defpackage.mge) r6
            defpackage.wx3.H(r9)
            goto L95
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            java.lang.Object r6 = r0.o
            r17 r6 = (defpackage.r17) r6
            defpackage.wx3.H(r9)
            goto L6d
        L3f:
            defpackage.wx3.H(r9)
            int r8 = r8.length()
            if (r8 != 0) goto L52
            int r7 = defpackage.rhc.e0
            hge r8 = new hge
            r8.<init>(r7)
        L4f:
            r7 = r6
            r6 = r8
            goto L81
        L52:
            int r8 = r7.length()
            int r9 = r6.D0
            if (r8 <= r9) goto L62
            int r7 = defpackage.rhc.f0
            hge r8 = new hge
            r8.<init>(r7)
            goto L4f
        L62:
            r0.o = r6
            r0.Z = r4
            java.lang.Object r9 = r(r7, r6, r0)
            if (r9 != r1) goto L6d
            goto L9d
        L6d:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r7 = r9.booleanValue()
            if (r7 == 0) goto L7d
            int r7 = defpackage.v5a.e
            hge r8 = new hge
            r8.<init>(r7)
            goto L4f
        L7d:
            r7 = 0
            r5 = r7
            r7 = r6
            r6 = r5
        L81:
            if (r6 == 0) goto L95
            hcd r7 = r7.w0
            b17 r8 = new b17
            r8.<init>(r6)
            r0.o = r6
            r0.Z = r3
            java.lang.Object r7 = r7.a(r8, r0)
            if (r7 != r1) goto L95
            goto L9d
        L95:
            if (r6 != 0) goto L98
            goto L99
        L98:
            r4 = 0
        L99:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
        L9d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r17.q(r17, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object r(java.lang.String r8, defpackage.r17 r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof defpackage.l17
            if (r0 == 0) goto L13
            r0 = r10
            l17 r0 = (defpackage.l17) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            l17 r0 = new l17
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            java.lang.Long r8 = r0.o
            defpackage.wx3.H(r10)
            goto L6e
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            defpackage.wx3.H(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            int r2 = r8.length()
            r5 = r4
        L3f:
            if (r5 >= r2) goto L53
            char r6 = r8.charAt(r5)
            char r6 = (char) r6
            char r7 = (char) r6
            boolean r7 = java.lang.Character.isDigit(r7)
            if (r7 == 0) goto L50
            r10.append(r6)
        L50:
            int r5 = r5 + 1
            goto L3f
        L53:
            java.lang.String r8 = r10.toString()
            java.lang.Long r8 = defpackage.o0e.H(r8)
            t97 r9 = r9.X
            java.lang.Object r9 = r9.getValue()
            ap3 r9 = (defpackage.ap3) r9
            r0.o = r8
            r0.Y = r3
            java.lang.Object r10 = r9.d(r0)
            if (r10 != r1) goto L6e
            return r1
        L6e:
            tf3 r10 = (defpackage.tf3) r10
            long r9 = r10.o()
            if (r8 != 0) goto L77
            goto L80
        L77:
            long r0 = r8.longValue()
            int r8 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r8 != 0) goto L80
            goto L81
        L80:
            r3 = r4
        L81:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r17.r(java.lang.String, r17, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.bd3
    public final s0c f() {
        return this.b.o;
    }

    @Override // defpackage.taf
    public final void p() {
        k77[] k77VarArr = F0;
        k77 k77Var = k77VarArr[0];
        e3 e3Var = this.A0;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[0], null);
        k77 k77Var2 = k77VarArr[1];
        e3 e3Var2 = this.B0;
        g37 g37Var2 = (g37) e3Var2.T0(this, k77Var2);
        if (g37Var2 != null) {
            g37Var2.cancel(null);
        }
        e3Var2.o1(this, k77VarArr[1], null);
    }
}
