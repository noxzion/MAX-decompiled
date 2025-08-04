package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ksa extends taf {
    public static final /* synthetic */ k77[] K0;
    public final t97 A0;
    public final e3 B0;
    public final t0c C0;
    public final grd D0;
    public final t0c E0;
    public final grd F0;
    public final t0c G0;
    public final grd H0;
    public final grd I0;
    public volatile zb9 J0;
    public final f03 X;
    public final s16 Y;
    public final q72 Z;
    public final String b;
    public final kr2 c;
    public final ok3 o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    static {
        hc9 hc9Var = new hc9(ksa.class, "searchJob", "getSearchJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        K0 = new k77[]{hc9Var};
    }

    public ksa(String str, kr2 kr2Var, ok3 ok3Var, f03 f03Var, tsa tsaVar, q72 q72Var, pae paeVar, t97 t97Var, rw6 rw6Var, r7e r7eVar) {
        tp2 tp2Var = tp2.a;
        r7e r7eVarD = tp2Var.getAccessor().d(xzc.class);
        r7e r7eVarD2 = tp2Var.getAccessor().d(qkc.class);
        this.b = str;
        this.c = kr2Var;
        this.o = ok3Var;
        this.X = f03Var;
        this.Y = tsaVar;
        this.Z = q72Var;
        this.w0 = t97Var;
        this.x0 = rw6Var;
        this.y0 = r7eVar;
        this.z0 = r7eVarD;
        this.A0 = r7eVarD2;
        this.B0 = hwf.t();
        hw4 hw4Var = hw4.a;
        grd grdVarA = hrd.a(hw4Var);
        this.C0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(Boolean.TRUE);
        this.D0 = grdVarA2;
        this.E0 = new t0c(grdVarA2);
        Continuation continuation = null;
        grd grdVarA3 = hrd.a(null);
        this.F0 = grdVarA3;
        this.G0 = new t0c(grdVarA3);
        this.H0 = hrd.a(0L);
        grd grdVarA4 = hrd.a(hw4Var);
        this.I0 = grdVarA4;
        this.J0 = tq7.a();
        ck5 ck5Var = new ck5(new gsa(new v11(kr2Var.C0, grdVarA4, new c3(this, continuation, 21), 4), this, 1), new tg9(2, grdVarA, mc9.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 8), 5);
        n3a n3aVar = (n3a) paeVar;
        ez3.N(ez3.J(ck5Var, n3aVar.a()), this.a);
        String strF = ((i03) f03Var).f("user.Phone", null);
        StringBuilder sb = new StringBuilder();
        int length = strF.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strF.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        Long lH = o0e.H(sb.toString());
        ez3.N(ez3.J(new ck5(new da1(new v11(this.o.a(), new ck5(new gsa(new gsa(this.H0, this, 0), this, 2), new bsa(2, null)), new tt2(3, continuation, 1), 4), new rt2(new gu6(9), 3), this, lH, 4), new tg9(2, this.I0, mc9.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 7), 5), n3aVar.a()), this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final defpackage.ira q(defpackage.ksa r16, defpackage.pi2 r17) {
        /*
            r0 = r17
            r16.getClass()
            java.lang.Long r1 = r0.G0
            java.lang.CharSequence r2 = r0.o
            if (r1 == 0) goto L1c
            if (r2 == 0) goto L13
            int r1 = r2.length()
            if (r1 != 0) goto L1c
        L13:
            int r1 = defpackage.h2a.G
            hge r2 = new hge
            r2.<init>(r1)
        L1a:
            r9 = r2
            goto L27
        L1c:
            if (r2 == 0) goto L25
            lge r1 = new lge
            r1.<init>(r2)
            r9 = r1
            goto L27
        L25:
            r2 = 0
            goto L1a
        L27:
            q72 r1 = defpackage.q72.a
            r2 = r16
            q72 r2 = r2.Z
            if (r2 == r1) goto L3b
            q72 r1 = defpackage.q72.b
            if (r2 != r1) goto L38
            boolean r1 = r0.J0
            if (r1 == 0) goto L38
            goto L3b
        L38:
            r1 = 0
        L39:
            r15 = r1
            goto L3d
        L3b:
            r1 = 1
            goto L39
        L3d:
            ira r1 = new ira
            zta r13 = new zta
            yta r2 = defpackage.yta.a
            long r4 = r0.a
            r13.<init>(r4, r2)
            boolean r12 = r0.y0
            java.lang.CharSequence r14 = r0.I0
            long r6 = r0.H0
            java.lang.CharSequence r8 = r0.c
            android.net.Uri r10 = r0.b
            boolean r11 = r0.x0
            r3 = r1
            r3.<init>(r4, r6, r8, r9, r10, r11, r12, r13, r14, r15)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ksa.q(ksa, pi2):ira");
    }

    @Override // defpackage.taf
    public final void p() {
        r().h = null;
    }

    public final vs7 r() {
        return (vs7) this.w0.getValue();
    }
}
