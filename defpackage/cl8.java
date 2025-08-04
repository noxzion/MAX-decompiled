package defpackage;

import android.util.LongSparseArray;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class cl8 extends taf {
    public static final /* synthetic */ k77[] O0 = {new hc9(cl8.class, "loadContentJob", "getLoadContentJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, cl8.class, "loadMembersJob", "getLoadMembersJob()Lkotlinx/coroutines/Job;"), new hc9(cl8.class, "loadReactionsJob", "getLoadReactionsJob()Lkotlinx/coroutines/Job;")};
    public final t97 A0;
    public final t97 B0;
    public final t97 C0;
    public final t97 D0;
    public final li8 E0;
    public final e3 F0;
    public final e3 G0;
    public final e3 H0;
    public final LongSparseArray I0;
    public final grd J0;
    public final t0c K0;
    public final l05 L0;
    public final r7e M0;
    public final String N0;
    public final xzc X;
    public final f03 Y;
    public final pae Z;
    public final long b;
    public final long c;
    public final long o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    public cl8(long j, long j2, long j3) {
        xv8 xv8Var = xv8.a;
        xzc xzcVar = (xzc) xv8Var.getAccessor().c(xzc.class);
        f03 f03Var = (f03) xv8Var.getAccessor().c(f03.class);
        pae dispatchers = xv8Var.getDispatchers();
        r7e r7eVarD = xv8Var.getAccessor().d(bv2.class);
        r7e r7eVarD2 = xv8Var.getAccessor().d(b29.class);
        r7e r7eVarD3 = xv8Var.getAccessor().d(ap3.class);
        r7e r7eVarD4 = xv8Var.getAccessor().d(q2b.class);
        r7e r7eVarD5 = xv8Var.getAccessor().d(v86.class);
        r7e r7eVarD6 = xv8Var.getAccessor().d(l86.class);
        r7e r7eVarD7 = xv8Var.getAccessor().d(o2b.class);
        r7e r7eVarD8 = xv8Var.getAccessor().d(r59.class);
        this.b = j;
        this.c = j2;
        this.o = j3;
        this.X = xzcVar;
        this.Y = f03Var;
        this.Z = dispatchers;
        this.w0 = r7eVarD;
        this.x0 = r7eVarD2;
        this.y0 = r7eVarD3;
        this.z0 = r7eVarD4;
        this.A0 = r7eVarD5;
        this.B0 = r7eVarD6;
        this.C0 = r7eVarD7;
        this.D0 = r7eVarD8;
        w4 w4Var = ((ww8) xv8Var.getAccessor().c(ww8.class)).a;
        this.E0 = new li8(j2, j, (tt0) w4Var.c(tt0.class), (pae) w4Var.c(pae.class));
        this.F0 = hwf.t();
        this.G0 = hwf.t();
        this.H0 = hwf.t();
        this.I0 = new LongSparseArray();
        grd grdVarA = hrd.a(hw4.a);
        this.J0 = grdVarA;
        this.K0 = new t0c(grdVarA);
        this.L0 = new l05(0);
        this.M0 = new r7e(new qk8(0, this));
        this.N0 = cl8.class.getName();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void q(defpackage.cl8 r20) {
        /*
            r0 = r20
            android.util.LongSparseArray r1 = r0.I0
            int r2 = r1.size()
            if (r2 != 0) goto Lc
            goto L7f
        Lc:
            grd r0 = r0.J0
            java.lang.Object r2 = r0.getValue()
            java.util.List r2 = (java.util.List) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = defpackage.q23.H(r2, r4)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L23:
            boolean r4 = r2.hasNext()
            r5 = 0
            if (r4 == 0) goto L7c
            java.lang.Object r4 = r2.next()
            pg7 r4 = (defpackage.pg7) r4
            boolean r6 = r4 instanceof defpackage.di8
            if (r6 == 0) goto L37
            r5 = r4
            di8 r5 = (defpackage.di8) r5
        L37:
            if (r5 == 0) goto L70
            long r5 = r5.a
            int r7 = r1.indexOfKey(r5)
            if (r7 < 0) goto L70
            di8 r4 = (defpackage.di8) r4
            java.lang.Object r5 = r1.get(r5)
            r16 = r5
            ryb r16 = (defpackage.ryb) r16
            long r7 = r4.a
            di8 r5 = new di8
            boolean r15 = r4.x0
            boolean r13 = r4.y0
            java.lang.CharSequence r9 = r4.b
            mge r10 = r4.c
            java.lang.String r11 = r4.o
            boolean r12 = r4.X
            r19 = r1
            r20 = r2
            long r1 = r4.Y
            java.lang.CharSequence r4 = r4.Z
            r6 = r5
            r18 = r13
            r13 = r1
            r1 = r15
            r15 = r4
            r17 = r1
            r6.<init>(r7, r9, r10, r11, r12, r13, r15, r16, r17, r18)
            r4 = r5
            goto L74
        L70:
            r19 = r1
            r20 = r2
        L74:
            r3.add(r4)
            r2 = r20
            r1 = r19
            goto L23
        L7c:
            r0.m(r5, r3)
        L7f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl8.q(cl8):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object r(defpackage.cl8 r9, defpackage.i22 r10, kotlin.coroutines.Continuation r11) throws java.lang.Throwable {
        /*
            boolean r0 = r11 instanceof defpackage.uk8
            if (r0 == 0) goto L13
            r0 = r11
            uk8 r0 = (defpackage.uk8) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            uk8 r0 = new uk8
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            jue r3 = defpackage.jue.a
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L4e
            if (r2 == r6) goto L44
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L34
            java.lang.Object r9 = r0.o
            mc9 r9 = (defpackage.mc9) r9
            defpackage.wx3.H(r11)
            goto La7
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            java.lang.Object r9 = r0.o
            mc9 r9 = (defpackage.mc9) r9
            defpackage.wx3.H(r11)
            goto L95
        L44:
            i22 r10 = r0.X
            java.lang.Object r9 = r0.o
            cl8 r9 = (defpackage.cl8) r9
            defpackage.wx3.H(r11)
            goto L68
        L4e:
            defpackage.wx3.H(r11)
            t97 r11 = r9.x0
            java.lang.Object r11 = r11.getValue()
            b29 r11 = (defpackage.b29) r11
            r0.o = r9
            r0.X = r10
            r0.w0 = r6
            long r6 = r9.c
            java.lang.Object r11 = r11.a(r6, r0)
            if (r11 != r1) goto L68
            goto Lb2
        L68:
            vo8 r11 = (defpackage.vo8) r11
            boolean r2 = r9.w()
            grd r6 = r9.J0
            r7 = 0
            if (r2 == 0) goto Lac
            if (r11 != 0) goto L76
            goto Lac
        L76:
            o62 r2 = r10.b
            int r2 = r2.c()
            o62 r8 = r10.b
            java.util.Map r8 = r8.e
            int r8 = r8.size()
            if (r2 > r8) goto L99
            r0.o = r6
            r0.X = r7
            r0.w0 = r5
            r2 = 0
            java.io.Serializable r11 = r9.u(r10, r11, r2, r0)
            if (r11 != r1) goto L94
            goto Lb2
        L94:
            r9 = r6
        L95:
            r9.setValue(r11)
            goto Laa
        L99:
            r0.o = r6
            r0.X = r7
            r0.w0 = r4
            java.io.Serializable r11 = r9.v(r10, r11, r0)
            if (r11 != r1) goto La6
            goto Lb2
        La6:
            r9 = r6
        La7:
            r9.setValue(r11)
        Laa:
            r1 = r3
            goto Lb2
        Lac:
            hw4 r9 = defpackage.hw4.a
            r6.m(r7, r9)
            goto Laa
        Lb2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl8.r(cl8, i22, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object s(defpackage.cl8 r5, defpackage.i22 r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof defpackage.wk8
            if (r0 == 0) goto L13
            r0 = r7
            wk8 r0 = (defpackage.wk8) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            wk8 r0 = new wk8
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            cl8 r5 = r0.o
            defpackage.wx3.H(r7)
            goto L54
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            defpackage.wx3.H(r7)
            java.lang.String r7 = r5.N0
            java.lang.String r2 = "load reactions"
            defpackage.udd.q(r7, r2)
            pae r7 = r5.Z
            n3a r7 = (defpackage.n3a) r7
            ju3 r7 = r7.b()
            xk8 r2 = new xk8
            r2.<init>(r5, r6, r3)
            r0.o = r5
            r0.Z = r4
            java.lang.Object r7 = defpackage.xs7.U(r7, r2, r0)
            if (r7 != r1) goto L54
            goto L97
        L54:
            as8 r7 = (defpackage.as8) r7
            java.lang.String r6 = r5.N0
            fn6 r0 = defpackage.udd.e
            if (r0 != 0) goto L5d
            goto L74
        L5d:
            boolean r1 = r0.c()
            if (r1 == 0) goto L74
            tn7 r1 = defpackage.tn7.X
            java.util.List r2 = r7.a
            int r2 = r2.size()
            java.lang.String r4 = "reactions count: "
            java.lang.String r2 = defpackage.wn6.h(r2, r4)
            r0.d(r1, r6, r2, r3)
        L74:
            android.util.LongSparseArray r6 = r5.I0
            r6.clear()
            java.util.List r6 = r7.a
            java.util.Iterator r6 = r6.iterator()
        L7f:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L95
            java.lang.Object r7 = r6.next()
            ur8 r7 = (defpackage.ur8) r7
            android.util.LongSparseArray r0 = r5.I0
            long r1 = r7.a
            ryb r7 = r7.b
            r0.put(r1, r7)
            goto L7f
        L95:
            jue r1 = defpackage.jue.a
        L97:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl8.s(cl8, i22, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.taf
    public final void p() {
        this.I0.clear();
        li8 li8Var = this.E0;
        li8Var.c.f(li8Var);
    }

    public final i22 t() {
        return (i22) ((aw2) ((bv2) this.w0.getValue())).m(this.b).a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:22:0x00a5, B:26:0x00ad], limit reached: 102 */
    /* JADX WARN: Path cross not found for [B:26:0x00ad, B:22:0x00a5], limit reached: 102 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0119 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0252  */
    /* JADX WARN: Type inference failed for: r3v17, types: [int] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0193 -> B:17:0x0058). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.Serializable u(defpackage.i22 r17, defpackage.vo8 r18, boolean r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl8.u(i22, vo8, boolean, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v5, types: [lg7, r2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.io.Serializable v(defpackage.i22 r8, defpackage.vo8 r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl8.v(i22, vo8, kotlin.coroutines.Continuation):java.io.Serializable");
    }

    public final boolean w() {
        i22 i22VarT = t();
        if (i22VarT == null || i22VarT.J() || i22VarT.G() || this.o == 0) {
            return false;
        }
        o62 o62Var = i22VarT.b;
        return o62Var.c() <= ((Number) this.M0.getValue()).intValue() && o62Var.c() > 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object x(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.yk8
            if (r0 == 0) goto L13
            r0 = r5
            yk8 r0 = (defpackage.yk8) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            yk8 r0 = new yk8
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            cl8 r4 = r0.X
            cl8 r0 = r0.o
            defpackage.wx3.H(r5)
            goto L4c
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            defpackage.wx3.H(r5)
            t97 r5 = r4.y0
            java.lang.Object r5 = r5.getValue()
            ap3 r5 = (defpackage.ap3) r5
            r0.o = r4
            r0.X = r4
            r0.w0 = r3
            java.lang.Object r5 = r5.d(r0)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            r0 = r4
        L4c:
            tf3 r5 = (defpackage.tf3) r5
            uj3 r5 = defpackage.fu7.t(r5)
            t97 r1 = r0.C0
            java.lang.Object r1 = r1.getValue()
            o2b r1 = (defpackage.o2b) r1
            f03 r0 = r0.Y
            lqc r0 = (defpackage.lqc) r0
            long r2 = r0.s()
            l2b r0 = r1.b(r2)
            m2b r0 = defpackage.fu7.m(r0)
            bh2 r1 = new bh2
            r2 = 0
            r1.<init>(r5, r0, r2)
            di8 r4 = r4.y(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl8.x(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final di8 y(bh2 bh2Var) {
        mge lgeVar;
        int i = ((o2b) this.C0.getValue()).b(bh2Var.a.a).a;
        boolean z = i == 10 || i == 20 || i == 40;
        fj0 fj0Var = fj0.c;
        uj3 uj3Var = bh2Var.a;
        String strD = uj3Var.d(fj0Var);
        tj3 tj3Var = tj3.BOT;
        List list = uj3Var.y0;
        boolean zContains = list.contains(tj3Var);
        long j = uj3Var.a;
        if (zContains && list.contains(tj3.SERVICE_ACCOUNT)) {
            lgeVar = new hge(c7a.s0);
        } else if (list.contains(tj3Var)) {
            lgeVar = new hge(c7a.u);
        } else {
            q2b q2bVar = (q2b) this.z0.getValue();
            q2bVar.getClass();
            tf3 tf3VarH = ((di3) ((dqc) q2bVar.X.getValue()).a.c(di3.class)).h(j, false);
            boolean z2 = tf3VarH != null && tf3VarH.c();
            m2b m2bVar = bh2Var.b;
            lgeVar = new lge(q2bVar.a(j, z2, m2bVar != null ? fu7.l(m2bVar) : null));
        }
        mge mgeVar = lgeVar;
        String strA = uj3Var.a();
        String str = strA == null ? "" : strA;
        if (strD == null) {
            strD = "";
        }
        ryb rybVar = (ryb) this.I0.get(j);
        boolean z3 = j == ((lqc) this.Y).s();
        Pattern pattern = t5a.a;
        String strB = uj3Var.b();
        return new di8(uj3Var.a, str, mgeVar, strD, z, bh2Var.c, t5a.b(strB != null ? strB : "", uj3Var.c()), rybVar, true, z3);
    }
}
