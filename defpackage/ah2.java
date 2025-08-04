package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class ah2 extends taf implements t78 {
    public static final /* synthetic */ k77[] h1 = {new hc9(ah2.class, "videoFetchJob", "getVideoFetchJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, ah2.class, "newPageJob", "getNewPageJob()Lkotlinx/coroutines/Job;"), new hc9(ah2.class, "actionJob", "getActionJob()Lkotlinx/coroutines/Job;"), new hc9(ah2.class, "loadFrameJob", "getLoadFrameJob()Lkotlinx/coroutines/Job;")};
    public final String A0 = ah2.class.getName();
    public final t97 B0;
    public final t97 C0;
    public final t97 D0;
    public final t97 E0;
    public final t97 F0;
    public final t97 G0;
    public final t97 H0;
    public final t97 I0;
    public ax8 J0;
    public final Set K0;
    public final Set L0;
    public final AtomicReference M0;
    public final AtomicReference N0;
    public final AtomicReference O0;
    public final AtomicReference P0;
    public final AtomicLong Q0;
    public final l05 R0;
    public final l05 S0;
    public final grd T0;
    public final t0c U0;
    public final grd V0;
    public final t0c W0;
    public final boolean X;
    public final grd X0;
    public final boolean Y;
    public final t0c Y0;
    public final Context Z;
    public final grd Z0;
    public final t0c a1;
    public final long b;
    public final hcd b1;
    public final String c;
    public final s0c c1;
    public final e3 d1;
    public final e3 e1;
    public final e3 f1;
    public final e3 g1;
    public final long o;
    public final b29 w0;
    public final pae x0;
    public final pk y0;
    public final ew8 z0;

    public ah2(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7, t97 t97Var8, t97 t97Var9, long j, String str, long j2, boolean z, boolean z2, Context context, b29 b29Var, pae paeVar, pk pkVar, ew8 ew8Var) {
        this.b = j;
        this.c = str;
        this.o = j2;
        this.X = z;
        this.Y = z2;
        this.Z = context;
        this.w0 = b29Var;
        this.x0 = paeVar;
        this.y0 = pkVar;
        this.z0 = ew8Var;
        this.B0 = t97Var;
        this.C0 = t97Var3;
        this.D0 = t97Var4;
        this.E0 = t97Var5;
        this.F0 = t97Var6;
        this.G0 = t97Var7;
        this.H0 = t97Var8;
        this.I0 = t97Var9;
        e00 e00Var = e00.PHOTO;
        e00 e00Var2 = e00.VIDEO;
        this.K0 = z3d.N("PHOTO", "VIDEO");
        this.L0 = z3d.N(e00Var, e00Var2);
        this.M0 = new AtomicReference(null);
        this.N0 = new AtomicReference(new zf2(false, false));
        this.O0 = new AtomicReference(null);
        this.P0 = new AtomicReference(null);
        this.Q0 = new AtomicLong();
        this.R0 = new l05(0);
        this.S0 = new l05(0);
        grd grdVarA = hrd.a(ag2.c);
        this.T0 = grdVarA;
        this.U0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(new yf2("", "", "", new xf2(null, false, false, 7)));
        this.V0 = grdVarA2;
        this.W0 = new t0c(grdVarA2);
        grd grdVarA3 = hrd.a(new bg2(null));
        this.X0 = grdVarA3;
        this.Y0 = new t0c(grdVarA3);
        grd grdVarA4 = hrd.a(new cg2((i68) null, 3));
        this.Z0 = grdVarA4;
        this.a1 = new t0c(grdVarA4);
        hcd hcdVarA = icd.a(1, 0, 2);
        this.b1 = hcdVarA;
        this.c1 = new s0c(hcdVarA);
        this.d1 = hwf.t();
        this.e1 = hwf.t();
        this.f1 = hwf.t();
        this.g1 = hwf.t();
        n3a n3aVar = (n3a) paeVar;
        taf.n(this, n3aVar.b(), null, new vf2(this, t97Var2, null), 2);
        ez3.N(ez3.J(new ck5(ew8Var.e, new wf2(this, null), 5), n3aVar.b()), this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object q(defpackage.ah2 r7, java.util.List r8, kotlin.coroutines.Continuation r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof defpackage.dg2
            if (r0 == 0) goto L16
            r0 = r9
            dg2 r0 = (defpackage.dg2) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.Z = r1
            goto L1b
        L16:
            dg2 r0 = new dg2
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            jue r3 = defpackage.jue.a
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            defpackage.wx3.H(r9)
            goto L89
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            ah2 r7 = r0.o
            defpackage.wx3.H(r9)
            goto L7c
        L3e:
            defpackage.wx3.H(r9)
            grd r9 = r7.T0
            java.lang.Object r9 = r9.getValue()
            ag2 r9 = (defpackage.ag2) r9
            java.util.List r9 = r9.a
            boolean r2 = r9.isEmpty()
            r2 = r2 ^ r5
            if (r2 == 0) goto L89
            int r2 = r8.size()
            int r9 = r9.size()
            if (r2 == r9) goto L89
            java.lang.String r9 = r7.A0
            java.lang.String r2 = "Media viewer. Items count changed. Try request new totalCount"
            defpackage.udd.q(r9, r2)
            java.lang.Object r8 = defpackage.o23.X(r8)
            k68 r8 = (defpackage.k68) r8
            if (r8 == 0) goto L7f
            long r8 = r8.j()
            r0.o = r7
            r0.Z = r5
            b29 r2 = r7.w0
            java.lang.Object r9 = r2.a(r8, r0)
            if (r9 != r1) goto L7c
            goto L95
        L7c:
            vo8 r9 = (defpackage.vo8) r9
            goto L80
        L7f:
            r9 = r6
        L80:
            if (r9 != 0) goto L8b
            java.lang.String r7 = r7.A0
            java.lang.String r8 = "Media viewer. Items count changed. Can't request new totalCount, msg is null"
            defpackage.udd.U(r7, r8)
        L89:
            r1 = r3
            goto L95
        L8b:
            r0.o = r6
            r0.Z = r4
            java.lang.Object r7 = r7.F(r9, r0)
            if (r7 != r1) goto L89
        L95:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah2.q(ah2, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object r(defpackage.ah2 r6, defpackage.qp8 r7, kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah2.r(ah2, qp8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object s(defpackage.ah2 r10, int r11, java.util.List r12, kotlin.coroutines.Continuation r13) {
        /*
            r10.getClass()
            boolean r0 = r13 instanceof defpackage.jg2
            if (r0 == 0) goto L16
            r0 = r13
            jg2 r0 = (defpackage.jg2) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.w0 = r1
            goto L1b
        L16:
            jg2 r0 = new jg2
            r0.<init>(r10, r13)
        L1b:
            java.lang.Object r13 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            jue r3 = defpackage.jue.a
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L43
            if (r2 == r4) goto L38
            if (r2 != r5) goto L30
            defpackage.wx3.H(r13)
            goto Lca
        L30:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L38:
            k68 r10 = r0.X
            ah2 r11 = r0.o
            defpackage.wx3.H(r13)
            r13 = r10
            r10 = r11
            goto Lbc
        L43:
            defpackage.wx3.H(r13)
            java.util.concurrent.atomic.AtomicReference r13 = r10.O0
            java.lang.Object r13 = r13.get()
            java.lang.String r13 = (java.lang.String) r13
            grd r2 = r10.T0
            r6 = -1
            if (r13 == 0) goto L7a
            java.lang.Object r7 = r2.getValue()
            ag2 r7 = (defpackage.ag2) r7
            java.util.List r7 = r7.a
            java.util.Iterator r7 = r7.iterator()
            r8 = 0
        L60:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L7a
            java.lang.Object r9 = r7.next()
            k68 r9 = (defpackage.k68) r9
            java.lang.String r9 = r9.x()
            boolean r9 = defpackage.hhd.f(r9, r13)
            if (r9 == 0) goto L77
            goto L7b
        L77:
            int r8 = r8 + 1
            goto L60
        L7a:
            r8 = r6
        L7b:
            if (r11 < 0) goto L7e
            goto L9d
        L7e:
            if (r8 < 0) goto L9c
            java.lang.Object r11 = r2.getValue()
            ag2 r11 = (defpackage.ag2) r11
            java.util.List r11 = r11.a
            int r11 = r11.size()
            int r13 = r12.size()
            if (r11 >= r13) goto L9a
            int r13 = r12.size()
            int r11 = r11 - r8
            int r11 = r13 - r11
            goto L9d
        L9a:
            r11 = r8
            goto L9d
        L9c:
            r11 = r6
        L9d:
            if (r11 < 0) goto Lca
            int r13 = r12.size()
            if (r11 >= r13) goto Lca
            java.lang.Object r13 = r12.get(r11)
            k68 r13 = (defpackage.k68) r13
            int r12 = r12.size()
            r0.o = r10
            r0.X = r13
            r0.w0 = r4
            java.lang.Object r11 = r10.D(r11, r13, r12, r0)
            if (r11 != r1) goto Lbc
            goto Lcb
        Lbc:
            r11 = 0
            r0.o = r11
            r0.X = r11
            r0.w0 = r5
            java.lang.Object r10 = r10.C(r13, r0)
            if (r10 != r1) goto Lca
            goto Lcb
        Lca:
            r1 = r3
        Lcb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah2.s(ah2, int, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object t(defpackage.ah2 r10, defpackage.vo8 r11, kotlin.coroutines.Continuation r12) {
        /*
            r10.getClass()
            boolean r0 = r12 instanceof defpackage.lg2
            if (r0 == 0) goto L16
            r0 = r12
            lg2 r0 = (defpackage.lg2) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.w0 = r1
            goto L1b
        L16:
            lg2 r0 = new lg2
            r0.<init>(r10, r12)
        L1b:
            java.lang.Object r12 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 4
            r4 = 3
            r5 = 1
            r6 = 2
            r7 = 0
            if (r2 == 0) goto L59
            if (r2 == r5) goto L4e
            if (r2 == r6) goto L47
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            defpackage.wx3.H(r12)
            goto Lbc
        L35:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3d:
            java.lang.Object r10 = r0.X
            k68 r10 = (defpackage.k68) r10
            ah2 r11 = r0.o
            defpackage.wx3.H(r12)
            goto Laf
        L47:
            ah2 r10 = r0.o
            defpackage.wx3.H(r12)
        L4c:
            r11 = r10
            goto L86
        L4e:
            java.lang.Object r10 = r0.X
            r11 = r10
            vo8 r11 = (defpackage.vo8) r11
            ah2 r10 = r0.o
            defpackage.wx3.H(r12)
            goto L6f
        L59:
            defpackage.wx3.H(r12)
            bv2 r12 = r10.w()
            r0.o = r10
            r0.X = r11
            r0.w0 = r5
            long r8 = r10.b
            java.lang.Object r12 = r12.d(r8, r0)
            if (r12 != r1) goto L6f
            goto Lbe
        L6f:
            i22 r12 = (defpackage.i22) r12
            t97 r2 = r10.C0
            java.lang.Object r2 = r2.getValue()
            l3a r2 = (defpackage.l3a) r2
            r0.o = r10
            r0.X = r7
            r0.w0 = r6
            java.lang.Object r12 = r2.h(r12, r11, r0)
            if (r12 != r1) goto L4c
            goto Lbe
        L86:
            one.me.messages.list.loader.MessageModel r12 = (one.me.messages.list.loader.MessageModel) r12
            java.util.List r10 = defpackage.gp0.H(r12)
            grd r12 = r11.T0
            ag2 r2 = new ag2
            r5 = 0
            r2.<init>(r10, r6, r5)
            r12.m(r7, r2)
            java.lang.Object r12 = defpackage.o23.V(r10)
            k68 r12 = (defpackage.k68) r12
            int r10 = r10.size()
            r0.o = r11
            r0.X = r12
            r0.w0 = r4
            java.lang.Object r10 = r11.D(r5, r12, r10, r0)
            if (r10 != r1) goto Lae
            goto Lbe
        Lae:
            r10 = r12
        Laf:
            r0.o = r7
            r0.X = r7
            r0.w0 = r3
            java.lang.Object r10 = r11.C(r10, r0)
            if (r10 != r1) goto Lbc
            goto Lbe
        Lbc:
            jue r1 = defpackage.jue.a
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah2.t(ah2, vo8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final boolean u(ah2 ah2Var, s78 s78Var) {
        if (s78Var != null) {
            if (s78Var.d == ah2Var.b) {
                Set set = s78Var.c;
                ArrayList arrayList = new ArrayList(q23.H(set, 10));
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(((e00) it.next()).toString());
                }
                if (o23.q0(arrayList).containsAll(ah2Var.K0)) {
                    return true;
                }
            }
        } else {
            ah2Var.getClass();
        }
        return false;
    }

    public final void A(long j, String str) {
        k68 k68VarX = x();
        if (k68VarX != null && k68VarX.j() == j && hhd.f(k68VarX.x(), str)) {
            taf.o(this.R0, new c05(4, false));
        }
    }

    public final void B(long j, String str) {
        k68 k68VarX = x();
        if (k68VarX != null && k68VarX.j() == j && hhd.f(k68VarX.x(), str)) {
            taf.o(this.R0, new c05(1, false));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object C(defpackage.k68 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah2.C(k68, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object D(int r11, defpackage.k68 r12, int r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah2.D(int, k68, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void E(int i) {
        qod qodVarN = taf.n(this, null, ru3.b, new ng2(this, i, null), 1);
        this.f1.o1(this, h1[2], qodVarN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object F(defpackage.vo8 r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah2.F(vo8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.t78
    public final s78 e() {
        s78 s78Var = (s78) this.M0.get();
        return s78Var == null ? new s78(0L, 0L, this.L0, this.b) : s78Var;
    }

    @Override // defpackage.taf
    public final void p() {
        ax8 ax8Var = this.J0;
        if (ax8Var != null) {
            ((fw) ax8Var).h();
        }
        ew8 ew8Var = this.z0;
        ew8Var.a.f(ew8Var);
    }

    public final void v(long j, String str) {
        String str2 = this.A0;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str2, "Media viewer. Call fetch video msg:" + j + ", attach:" + str, null);
        }
        this.d1.o1(this, h1[0], xs7.D(this.a, ((n3a) this.x0).b(), ru3.b, new eg2(this, j, str, null)));
    }

    public final bv2 w() {
        return (bv2) this.B0.getValue();
    }

    public final k68 x() {
        Object next;
        String str = (String) this.O0.get();
        Iterator it = ((ag2) this.T0.getValue()).a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (hhd.f(((k68) next).x(), str)) {
                break;
            }
        }
        return (k68) next;
    }

    public final k68 y(long j, String str) {
        Object next;
        Iterator it = ((ag2) this.U0.a.getValue()).a.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            k68 k68Var = (k68) next;
            if (k68Var.j() == j && str.equals(k68Var.x())) {
                break;
            }
        }
        return (k68) next;
    }

    public final void z(long j, String str) {
        k68 k68VarX = x();
        if (k68VarX != null && k68VarX.j() == j && hhd.f(k68VarX.x(), str)) {
            taf.o(this.R0, new c05(5, false));
        }
    }
}
