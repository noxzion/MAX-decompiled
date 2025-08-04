package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class gf2 extends taf implements hu, t78 {
    public static final /* synthetic */ k77[] V0 = {new hc9(gf2.class, "attachClickJob", "getAttachClickJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, gf2.class, "confirmationBottomSheetJob", "getConfirmationBottomSheetJob()Lkotlinx/coroutines/Job;"), new hc9(gf2.class, "editMessageJob", "getEditMessageJob()Lkotlinx/coroutines/Job;")};
    public final r7e A0;
    public final t97 B0;
    public final yzc C0;
    public final kb5 D0;
    public final t97 E0;
    public final AtomicReference F0;
    public final t97 G0;
    public final e3 H0;
    public final e3 I0;
    public final e3 J0;
    public final r7e K0;
    public final r7e L0;
    public final grd M0;
    public final grd N0;
    public final l05 O0;
    public final r7e P0;
    public final r7e Q0;
    public final mb1 R0;
    public final grd S0;
    public final t0c T0;
    public final t97 U0;
    public final to8 X;
    public final pk Y;
    public final tt0 Z;
    public final long b;
    public final ie2 c;
    public final bv2 o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    public gf2(long j, ie2 ie2Var, kc2 kc2Var) {
        i6b i6bVar = i6b.a;
        bv2 bv2Var = (bv2) ((r7e) i6bVar.c()).getValue();
        r7e r7eVarD = i6bVar.getAccessor().d(sk7.class);
        r7e r7eVarD2 = i6bVar.getAccessor().d(yr4.class);
        r7e r7eVarD3 = i6bVar.getAccessor().d(ap8.class);
        r7e r7eVarD4 = i6bVar.getAccessor().d(hc5.class);
        gn8 gn8Var = (gn8) i6bVar.getAccessor().c(gn8.class);
        t97 t97VarF = i6bVar.f();
        t52 t52Var = (t52) i6bVar.getAccessor().c(t52.class);
        hb2 hb2Var = (hb2) i6bVar.getAccessor().d(hb2.class).getValue();
        r7e r7eVarD5 = i6bVar.getAccessor().d(r10.class);
        r7e r7eVarD6 = i6bVar.getAccessor().d(sya.class);
        to8 to8Var = (to8) i6bVar.getAccessor().c(to8.class);
        g2b g2bVar = (g2b) i6bVar.getAccessor().c(g2b.class);
        pk pkVar = (pk) ((r7e) i6bVar.b()).getValue();
        lce lceVar = (lce) i6bVar.getAccessor().c(lce.class);
        mbe mbeVar = (mbe) i6bVar.getAccessor().c(mbe.class);
        g15 g15Var = (g15) i6bVar.getAccessor().d(g15.class).getValue();
        tt0 tt0Var = (tt0) i6bVar.getAccessor().c(tt0.class);
        r7e r7eVarD7 = i6bVar.getAccessor().d(hba.class);
        this.b = j;
        this.c = ie2Var;
        this.o = bv2Var;
        this.X = to8Var;
        this.Y = pkVar;
        this.Z = tt0Var;
        this.w0 = r7eVarD;
        this.x0 = r7eVarD2;
        this.y0 = r7eVarD3;
        this.z0 = r7eVarD4;
        this.A0 = new r7e(new p22(14));
        this.B0 = r7eVarD7;
        j2b j2bVar = (j2b) g2bVar;
        this.C0 = j2bVar.b;
        this.D0 = j2bVar.e;
        this.E0 = r7eVarD6;
        this.F0 = new AtomicReference(null);
        this.G0 = t97VarF;
        this.H0 = hwf.t();
        this.I0 = hwf.t();
        this.J0 = hwf.t();
        this.K0 = new r7e(new p22(15));
        this.L0 = new r7e(new x2(gn8Var, 21, g2bVar));
        this.M0 = hrd.a(new wb9());
        this.N0 = hrd.a(new wb9());
        this.O0 = new l05(0);
        this.P0 = new r7e(new z41(this, t52Var, hb2Var, g2bVar, lceVar, mbeVar, g15Var, 1));
        this.Q0 = new r7e(new nl1(8, this));
        this.R0 = new mb1(1, this);
        grd grdVarA = hrd.a(le2.d);
        this.S0 = grdVarA;
        this.T0 = new t0c(grdVarA);
        this.U0 = ez3.O(3, new cp(g2bVar, hb2Var, r7eVarD5, r7eVarD6));
        i22 i22VarV = v();
        xm8 xm8Var = i22VarV != null ? i22VarV.c : null;
        if (xm8Var != null) {
            tt0Var.d(this);
            if (ie2Var == ie2.b) {
                sya syaVar = (sya) r7eVarD6.getValue();
                ((nb9) syaVar.a).e(syaVar.g);
                syaVar.b();
            }
            vc2 vc2VarX = x();
            if (vc2VarX != null) {
                vc2VarX.X.a(vc2VarX.c.b(new bu(vc2VarX, xm8Var, 0)));
                vc2VarX.Z = this;
            }
            ez3.N(ez3.J(new ck5(new bc(new ik5(new t0c(t52Var.I(j)), 2), 10, this), new ke2(this, null), 5), ((n3a) w()).a()), this.a);
            ez3.N(ez3.J(new ck5(new s0c(kc2Var.b), new zv(2, this, gf2.class, "handleChatMediaEvent", "handleChatMediaEvent(Lone/me/profile/screens/media/ChatMediaEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 7), 5), ((n3a) w()).a()), this.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object q(defpackage.gf2 r10, defpackage.ic2 r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.q(gf2, ic2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object r(defpackage.gf2 r18, defpackage.oh8 r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.r(gf2, oh8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void s(gf2 gf2Var) {
        hba hbaVar = (hba) gf2Var.B0.getValue();
        hbaVar.h(new hge(l8a.R1));
        hbaVar.f(new vba(phc.J));
        hbaVar.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object t(defpackage.gf2 r7, java.util.List r8, kotlin.coroutines.Continuation r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof defpackage.ff2
            if (r0 == 0) goto L16
            r0 = r9
            ff2 r0 = (defpackage.ff2) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.w0 = r1
            goto L1b
        L16:
            ff2 r0 = new ff2
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            long r7 = r0.X
            gf2 r0 = r0.o
            defpackage.wx3.H(r9)
            goto La1
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            defpackage.wx3.H(r9)
            grd r9 = r7.S0
            java.lang.Object r9 = r9.getValue()
            le2 r9 = (defpackage.le2) r9
            java.util.List r9 = r9.a
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto Lb8
            ie2 r9 = defpackage.ie2.a
            ie2 r2 = r7.c
            if (r2 != r9) goto Lb8
            int r9 = r8.size()
            java.util.ListIterator r8 = r8.listIterator(r9)
        L58:
            boolean r9 = r8.hasPrevious()
            r2 = 0
            if (r9 == 0) goto L77
            java.lang.Object r9 = r8.previous()
            r4 = r9
            rg6 r4 = (defpackage.rg6) r4
            boolean r5 = r4 instanceof defpackage.xm8
            if (r5 == 0) goto L58
            xm8 r4 = (defpackage.xm8) r4
            vo8 r4 = r4.a
            if (r4 == 0) goto L58
            boolean r4 = r4.m()
            if (r4 != r3) goto L58
            goto L78
        L77:
            r9 = r2
        L78:
            boolean r8 = r9 instanceof defpackage.xm8
            if (r8 == 0) goto L7f
            r2 = r9
            xm8 r2 = (defpackage.xm8) r2
        L7f:
            if (r2 == 0) goto L86
            vo8 r8 = r2.a
            long r8 = r8.b
            goto L88
        L86:
            r8 = 0
        L88:
            java.util.HashSet r2 = defpackage.e00.H0
            r0.o = r7
            r0.X = r8
            r0.w0 = r3
            bv2 r3 = r7.o
            aw2 r3 = (defpackage.aw2) r3
            long r4 = r7.b
            java.lang.Object r0 = r3.t(r4, r2, r0)
            if (r0 != r1) goto L9d
            goto Lba
        L9d:
            r6 = r0
            r0 = r7
            r7 = r8
            r9 = r6
        La1:
            b62 r9 = (defpackage.b62) r9
            long r1 = r9.d
            int r9 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r9 == 0) goto Lb8
            bv2 r9 = r0.o
            je2 r1 = new je2
            r2 = 0
            r1.<init>(r7, r2)
            aw2 r9 = (defpackage.aw2) r9
            long r7 = r0.b
            r9.f(r7, r1)
        Lb8:
            jue r1 = defpackage.jue.a
        Lba:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.t(gf2, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b7, code lost:
    
        r15 = (defpackage.r78) r2.U0.getValue();
        r12 = (java.util.Set) r2.Q0.getValue();
        r4.o = r2;
        r4.X = r0;
        r4.Y = r1;
        r4.Z = r9;
        r4.w0 = r8;
        r4.x0 = r8;
        r4.y0 = r7;
        r4.B0 = r6;
        r15.getClass();
        r13 = r2.c.ordinal();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e3, code lost:
    
        if (r13 == 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e5, code lost:
    
        if (r13 == r6) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e7, code lost:
    
        if (r13 == 2) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e9, code lost:
    
        if (r13 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00eb, code lost:
    
        r10 = r15.a(r11, r12, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ef, code lost:
    
        r18 = r1;
        r23 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fa, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fb, code lost:
    
        r10 = r15.c(r11, r12, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0100, code lost:
    
        r10 = r15.b(r11, r12, r1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0105, code lost:
    
        r13 = r11.a.D0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0109, code lost:
    
        if (r13 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010b, code lost:
    
        r13 = (java.util.List) r13.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x010f, code lost:
    
        if (r13 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0111, code lost:
    
        r14 = new java.util.ArrayList();
        r13 = r13.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x011e, code lost:
    
        if (r13.hasNext() == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0120, code lost:
    
        r5 = r13.next();
        r6 = (defpackage.o10) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0131, code lost:
    
        if (r12.contains(r6.a.toString()) == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0135, code lost:
    
        if (r6.s != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0137, code lost:
    
        r18 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x013d, code lost:
    
        if (r6.a == defpackage.j10.o) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x013f, code lost:
    
        r6 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0149, code lost:
    
        if (((defpackage.kb5) r15.d).u() != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0150, code lost:
    
        if (r6.i() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0152, code lost:
    
        r1 = r6.d.b;
        r6 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0157, code lost:
    
        if (r1 == 2) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0159, code lost:
    
        r14.add(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x015c, code lost:
    
        r1 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0162, code lost:
    
        r18 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0164, code lost:
    
        r6 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0166, code lost:
    
        r18 = r1;
        r14 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0169, code lost:
    
        r18 = r1;
        r14 = defpackage.hw4.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0172, code lost:
    
        if (r14.size() <= 1) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0174, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0176, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0177, code lost:
    
        r1 = defpackage.n1g.a(r4.b);
        r5 = new java.util.ArrayList(defpackage.q23.H(r14, 10));
        r6 = r14.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0190, code lost:
    
        if (r6.hasNext() == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0192, code lost:
    
        r19 = r15;
        r5.add(defpackage.xs7.d(r1, null, new defpackage.q78(r6.next(), null, r11, r10, r19), 3));
        r6 = r6;
        r2 = r2;
        r15 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01bc, code lost:
    
        r23 = r2;
        r10 = defpackage.lp.c(r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01c3, code lost:
    
        if (r10 != r3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01c5, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01c6, code lost:
    
        r11 = r23;
        r1 = r4;
        r2 = r7;
        r4 = r8;
        r7 = r4;
        r8 = r9;
        r9 = r18;
        r20 = r10;
        r10 = r0;
        r0 = r20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0216  */
    /* JADX WARN: Type inference failed for: r14v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x01c6 -> B:83:0x01d4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x01e2 -> B:85:0x01e7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object A(java.util.List r22, java.lang.Long r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.A(java.util.List, java.lang.Long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e3, code lost:
    
        if (r2.b(r11, (defpackage.le2) r12) == false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00da -> B:45:0x00dd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object B(long r9, boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.B(long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void C(int i, rh8 rh8Var) {
        ph8 ph8Var;
        CharSequence charSequence;
        CharSequence charSequence2;
        CharSequence charSequence3;
        int i2 = j8a.Z;
        l05 l05Var = this.O0;
        if (i == i2) {
            taf.o(l05Var, new md2(this.b, rh8Var.j()));
            return;
        }
        if (i == j8a.Y) {
            if (rh8Var instanceof oh8) {
                oh8 oh8Var = (oh8) rh8Var;
                taf.o(l05Var, new nd2(Long.valueOf(oh8Var.c), oh8Var.b, false));
                return;
            }
            if (rh8Var instanceof ph8) {
                ph8 ph8Var2 = (ph8) rh8Var;
                taf.o(l05Var, new nd2(Long.valueOf(ph8Var2.c), ph8Var2.b, true));
                return;
            } else if (rh8Var instanceof qh8) {
                qh8 qh8Var = (qh8) rh8Var;
                taf.o(l05Var, new nd2(Long.valueOf(qh8Var.c), qh8Var.b, true));
                return;
            } else {
                if (!(rh8Var instanceof jh8)) {
                    throw new NoWhenBranchMatchedException();
                }
                jh8 jh8Var = (jh8) rh8Var;
                taf.o(l05Var, new nd2(Long.valueOf(jh8Var.c), jh8Var.b, false));
                return;
            }
        }
        int i3 = j8a.d0;
        ContextScope contextScope = this.a;
        if (i == i3) {
            this.I0.o1(this, V0[1], xs7.D(contextScope, ((n3a) w()).b(), ru3.b, new ye2(this, rh8Var, null)));
            return;
        }
        if (i == j8a.X) {
            u(rh8Var, true);
            return;
        }
        if (i == j8a.W) {
            u(rh8Var, false);
            return;
        }
        if (i == j8a.a0) {
            ph8Var = rh8Var instanceof ph8 ? (ph8) rh8Var : null;
            if (ph8Var == null || (charSequence3 = ph8Var.Z) == null) {
                return;
            }
            taf.o(l05Var, new ld2(charSequence3.toString()));
            return;
        }
        if (i == j8a.V) {
            ph8Var = rh8Var instanceof ph8 ? (ph8) rh8Var : null;
            if (ph8Var == null || (charSequence2 = ph8Var.Z) == null) {
                return;
            }
            taf.o(l05Var, new hd2(charSequence2.toString()));
            hba hbaVar = (hba) this.B0.getValue();
            hbaVar.h(new hge(l8a.q1));
            hbaVar.f(new vba(phc.v));
            hbaVar.j();
            return;
        }
        if (i != j8a.c0) {
            if (i == j8a.b0 && (rh8Var instanceof qh8)) {
                xs7.E(contextScope, ((n3a) w()).b(), null, new cf2(this, rh8Var, null), 2);
                return;
            }
            return;
        }
        ph8Var = rh8Var instanceof ph8 ? (ph8) rh8Var : null;
        if (ph8Var == null || (charSequence = ph8Var.Z) == null) {
            return;
        }
        taf.o(l05Var, new od2(charSequence.toString()));
    }

    @Override // defpackage.t78
    public final s78 e() {
        s78 s78Var = (s78) this.F0.get();
        if (s78Var != null) {
            return s78Var;
        }
        Set set = (Set) this.Q0.getValue();
        ArrayList arrayList = new ArrayList(q23.H(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(e00.a((String) it.next()));
        }
        return new s78(0L, 0L, o23.w0(arrayList), this.b);
    }

    @Override // defpackage.fh6
    public final void k() {
        vc2 vc2VarX = x();
        if (vc2VarX == null) {
            return;
        }
        xs7.E(this.a, ((n3a) w()).b().plus(sk9.a), null, new xe2(this, vc2VarX, null), 2);
    }

    @Override // defpackage.taf
    public final void p() {
        vc2 vc2VarX = x();
        if (vc2VarX != null) {
            udd.q(vc2VarX.a, "clear");
            iu iuVar = vc2VarX.w0;
            iuVar.c();
            iuVar.a();
            synchronized (iuVar) {
                iuVar.c = null;
            }
            iu iuVar2 = vc2VarX.y0;
            iuVar2.c();
            iuVar2.a();
            synchronized (iuVar2) {
                iuVar2.c = null;
            }
            iu iuVar3 = vc2VarX.x0;
            iuVar3.c();
            iuVar3.a();
            synchronized (iuVar3) {
                iuVar3.c = null;
            }
            vc2VarX.X.d();
        }
        this.Z.f(this);
    }

    public final void u(rh8 rh8Var, boolean z) {
        qod qodVarD = xs7.D(this.a, ((n3a) w()).b(), ru3.b, new oe2(this, rh8Var, z, null));
        this.J0.o1(this, V0[2], qodVarD);
    }

    public final i22 v() {
        return (i22) ((aw2) this.o).m(this.b).a.getValue();
    }

    public final pae w() {
        return (pae) this.G0.getValue();
    }

    public final vc2 x() {
        return (vc2) this.P0.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object y(long r5, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof defpackage.pe2
            if (r0 == 0) goto L13
            r0 = r7
            pe2 r0 = (defpackage.pe2) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            pe2 r0 = new pe2
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            defpackage.wx3.H(r7)     // Catch: java.lang.Throwable -> L27
            goto L49
        L27:
            r4 = move-exception
            goto L4c
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.wx3.H(r7)
            t97 r4 = r4.w0     // Catch: java.lang.Throwable -> L27
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L27
            sk7 r4 = (defpackage.sk7) r4     // Catch: java.lang.Throwable -> L27
            mv9 r4 = defpackage.sk7.a(r4, r5)     // Catch: java.lang.Throwable -> L27
            r0.Y = r3     // Catch: java.lang.Throwable -> L27
            java.lang.Object r7 = defpackage.e07.d(r4, r0)     // Catch: java.lang.Throwable -> L27
            if (r7 != r1) goto L49
            return r1
        L49:
            xm8 r7 = (defpackage.xm8) r7     // Catch: java.lang.Throwable -> L27
            goto L51
        L4c:
            kcc r7 = new kcc
            r7.<init>(r4)
        L51:
            boolean r4 = r7 instanceof defpackage.kcc
            if (r4 == 0) goto L56
            r7 = 0
        L56:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.y(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object z(long r15, java.lang.String r17, long r18, boolean r20, kotlin.coroutines.Continuation r21) {
        /*
            r14 = this;
            r0 = r14
            r1 = r21
            boolean r2 = r1 instanceof defpackage.qe2
            if (r2 == 0) goto L16
            r2 = r1
            qe2 r2 = (defpackage.qe2) r2
            int r3 = r2.w0
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.w0 = r3
            goto L1b
        L16:
            qe2 r2 = new qe2
            r2.<init>(r14, r1)
        L1b:
            java.lang.Object r1 = r2.Y
            pu3 r3 = defpackage.pu3.a
            int r4 = r2.w0
            r5 = 1
            if (r4 == 0) goto L39
            if (r4 != r5) goto L31
            boolean r0 = r2.X
            java.lang.String r2 = r2.o
            defpackage.wx3.H(r1)
            r13 = r2
            r2 = r1
            r1 = r13
            goto L6d
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            defpackage.wx3.H(r1)
            yzc r1 = r0.C0
            r1.getClass()
            ru.ok.tamtam.android.prefs.PmsKey r4 = ru.ok.tamtam.android.prefs.PmsKey.f85newmediaviewerenabled
            r6 = 0
            boolean r1 = r1.m(r4, r6)
            if (r1 == 0) goto L58
            jd2 r0 = new jd2
            r6 = r0
            r7 = r15
            r9 = r18
            r11 = r17
            r12 = r20
            r6.<init>(r7, r9, r11, r12)
            goto L8f
        L58:
            r1 = r17
            r2.o = r1
            r4 = r20
            r2.X = r4
            r2.w0 = r5
            r5 = r18
            java.lang.Object r0 = r14.y(r5, r2)
            if (r0 != r3) goto L6b
            return r3
        L6b:
            r2 = r0
            r0 = r4
        L6d:
            xm8 r2 = (defpackage.xm8) r2
            if (r2 != 0) goto L73
            r0 = 0
            return r0
        L73:
            i6b r3 = defpackage.i6b.a
            w4 r3 = r3.getAccessor()
            java.lang.Class<na7> r4 = defpackage.na7.class
            java.lang.Object r3 = r3.c(r4)
            na7 r3 = (defpackage.na7) r3
            r3.getClass()
            nr8 r3 = new nr8
            r3.<init>(r2)
            kd2 r2 = new kd2
            r2.<init>(r3, r1, r0)
            r0 = r2
        L8f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf2.z(long, java.lang.String, long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
