package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class kmf extends taf {
    public static final /* synthetic */ k77[] V0;
    public final t97 A0;
    public final t97 B0;
    public final t97 C0;
    public final t97 D0;
    public jff E0;
    public final e3 F0;
    public final b0d G0;
    public final grd H0;
    public final grd I0;
    public final grd J0;
    public final grd K0;
    public boolean L0;
    public volatile String M0;
    public final t0c N0;
    public final l05 O0;
    public final r7e P0;
    public final t97 Q0;
    public e57 R0;
    public ajf S0;
    public final ConcurrentHashMap T0;
    public qod U0;
    public final String X;
    public final u00 Y;
    public final f03 Z;
    public final long b;
    public final bff c;
    public final Long o;
    public final pv3 w0;
    public final p86 x0;
    public final t97 y0;
    public final t97 z0;

    static {
        hc9 hc9Var = new hc9(kmf.class, "reloadWebAppJob", "getReloadWebAppJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        V0 = new k77[]{hc9Var};
    }

    public kmf(long j, bff bffVar, Long l, String str) {
        uif uifVar = uif.a;
        long jS = ((lqc) ((f03) uifVar.getAccessor().c(f03.class))).s();
        Context context = (Context) uifVar.getAccessor().c(Context.class);
        final xzc xzcVar = (xzc) uifVar.getAccessor().c(xzc.class);
        final u00 u00Var = new u00();
        u00Var.a = j;
        u00Var.b = jS;
        u00Var.c = context;
        final int i = 0;
        u00Var.d = new r7e(new s16() { // from class: rpf
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        u00 u00Var2 = u00Var;
                        return new jpf(u00Var2.a, u00Var2.b, (Context) u00Var2.c, xzcVar);
                    default:
                        u00 u00Var3 = u00Var;
                        return new kpf(u00Var3.a, u00Var3.b, (Context) u00Var3.c, xzcVar);
                }
            }
        });
        final int i2 = 1;
        u00Var.e = new r7e(new s16() { // from class: rpf
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        u00 u00Var2 = u00Var;
                        return new jpf(u00Var2.a, u00Var2.b, (Context) u00Var2.c, xzcVar);
                    default:
                        u00 u00Var3 = u00Var;
                        return new kpf(u00Var3.a, u00Var3.b, (Context) u00Var3.c, xzcVar);
                }
            }
        });
        f03 f03Var = (f03) uifVar.getAccessor().c(f03.class);
        pv3 pv3Var = (pv3) uifVar.getAccessor().c(pv3.class);
        p86 p86Var = (p86) uifVar.getAccessor().c(p86.class);
        i57 i57Var = (i57) uifVar.getAccessor().c(i57.class);
        r7e r7eVarD = uifVar.getAccessor().d(pae.class);
        r7e r7eVarD2 = uifVar.getAccessor().d(bv2.class);
        r7e r7eVarD3 = uifVar.getAccessor().d(ap3.class);
        r7e r7eVarD4 = uifVar.getAccessor().d(iff.class);
        r7e r7eVarD5 = uifVar.getAccessor().d(jc5.class);
        r7e r7eVarD6 = uifVar.getAccessor().d(kff.class);
        this.b = j;
        this.c = bffVar;
        this.o = l;
        this.X = str;
        this.Y = u00Var;
        this.Z = f03Var;
        this.w0 = pv3Var;
        this.x0 = p86Var;
        this.y0 = r7eVarD;
        this.z0 = r7eVarD2;
        this.A0 = r7eVarD3;
        this.B0 = r7eVarD4;
        this.C0 = r7eVarD5;
        this.D0 = ez3.O(3, new r9c(13, r7eVarD6));
        this.F0 = hwf.t();
        this.G0 = new b0d(this.a, (pae) i57Var.a.getValue(), i57Var.b);
        grd grdVarA = hrd.a(oia.a);
        this.H0 = grdVarA;
        Boolean bool = Boolean.FALSE;
        grd grdVarA2 = hrd.a(bool);
        this.I0 = grdVarA2;
        this.J0 = hrd.a(bool);
        pj5 pj5VarZ = ez3.z(new v11(ez3.P(grdVarA, new amf(2, null)), grdVarA2, new ah1(3, null, 6), 4));
        e5f e5fVar = new e5f(new ik5(((ap3) r7eVarD3.getValue()).c(j), 2), 1);
        grd grdVarA3 = hrd.a("");
        this.K0 = grdVarA3;
        pj5 pj5VarZ2 = ez3.z(ez3.s(grdVarA3, e5fVar, pj5VarZ, new jmf(4, null)));
        pmf pmfVar = new pmf("", false, nmf.a);
        this.N0 = ez3.d0(pj5VarZ2, this.a, ucd.a, pmfVar);
        this.O0 = new l05(0);
        this.P0 = new r7e(new nya(this, 28, r7eVarD));
        this.Q0 = ez3.O(3, new q6e(11, this));
        this.T0 = new ConcurrentHashMap();
        taf.n(this, null, null, new xlf(this, null), 3);
        taf.n(this, ((n3a) ((pae) r7eVarD.getValue())).a(), null, new emf(this, null), 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object q(defpackage.kmf r9, defpackage.azd r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmf.q(kmf, azd, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object r(defpackage.kmf r4, defpackage.e57 r5, kotlin.coroutines.Continuation r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof defpackage.gmf
            if (r0 == 0) goto L16
            r0 = r6
            gmf r0 = (defpackage.gmf) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.Z = r1
            goto L1b
        L16:
            gmf r0 = new gmf
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r6 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            kmf r4 = r0.o
            defpackage.wx3.H(r6)
            goto L52
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            defpackage.wx3.H(r6)
            e57 r6 = r4.R0
            if (r6 == 0) goto L43
            s0 r2 = new s0
            r2.<init>()
            r6.b(r2)
        L43:
            r4.R0 = r5
            r0.o = r4
            r0.Z = r3
            grd r5 = r4.K0
            java.lang.Object r6 = defpackage.ez3.D(r5, r0)
            if (r6 != r1) goto L52
            goto L60
        L52:
            java.lang.String r6 = (java.lang.String) r6
            l05 r4 = r4.O0
            tlf r5 = new tlf
            r5.<init>(r6)
            defpackage.taf.o(r4, r5)
            jue r1 = defpackage.jue.a
        L60:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmf.r(kmf, e57, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.taf
    public final void p() {
        ckf ckfVar = (ckf) this.D0.getValue();
        ((tt0) ckfVar.a.getValue()).f(ckfVar);
        this.E0 = null;
        Iterator it = ((List) this.G0.o).iterator();
        while (it.hasNext()) {
            ((q57) it.next()).d(null);
        }
    }

    public final zgf s() {
        return (zgf) this.P0.getValue();
    }

    public final void t(boolean z) {
        zgf zgfVarS = s();
        zgfVarS.getClass();
        xs7.E(zgfVarS.c, null, null, new fgf(zgfVarS, null, z), 3);
    }

    public final void u(boolean z) {
        if (z) {
            ajf ajfVar = this.S0;
            if (ajfVar != null) {
                ajfVar.a(jue.a);
            }
        } else {
            ajf ajfVar2 = this.S0;
            if (ajfVar2 != null) {
                ajfVar2.b(new bjf());
            }
        }
        this.S0 = null;
    }

    public final void v(boolean z) {
        e57 e57Var = this.R0;
        if (e57Var == null) {
            return;
        }
        if (!z) {
            e57Var.b(new skf());
            return;
        }
        ap3 ap3Var = (ap3) this.A0.getValue();
        di3 di3Var = ap3Var.a;
        tf3 tf3VarI = di3Var.i(((j2b) di3Var.h).a.s(), false);
        if (tf3VarI == null) {
            tf3VarI = ap3Var.a(((Number) ap3Var.b.getValue()).longValue());
        }
        e57Var.a(String.valueOf(tf3VarI.o()));
    }
}
