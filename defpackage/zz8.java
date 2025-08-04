package defpackage;

import android.app.Application;
import android.content.Context;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class zz8 extends taf {
    public static final /* synthetic */ k77[] I1 = {new hc9(zz8.class, "markAsUnreadJob", "getMarkAsUnreadJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, zz8.class, "markMessageAsReadJob", "getMarkMessageAsReadJob()Lkotlinx/coroutines/Job;"), new hc9(zz8.class, "scrollClickJob", "getScrollClickJob()Lkotlinx/coroutines/Job;"), new hc9(zz8.class, "attachClickJob", "getAttachClickJob()Lkotlinx/coroutines/Job;"), new hc9(zz8.class, "linkInterceptJob", "getLinkInterceptJob()Lkotlinx/coroutines/Job;"), new hc9(zz8.class, "keyboardActionJob", "getKeyboardActionJob()Lkotlinx/coroutines/Job;"), new hc9(zz8.class, "saveVideoProgressJob", "getSaveVideoProgressJob()Lkotlinx/coroutines/Job;")};
    public final ikc A0;
    public final epc A1;
    public final l83 B0;
    public final l05 B1;
    public final nxc C0;
    public final ConcurrentHashMap C1;
    public final f03 D0;
    public final HashSet D1;
    public final lz E0;
    public final r7e E1;
    public final String F0;
    public final pj5 F1;
    public final ju3 G0;
    public final grd G1;
    public final t97 H0;
    public final t0c H1;
    public final t97 I0;
    public final t97 J0;
    public final t97 K0;
    public final t97 L0;
    public final t97 M0;
    public final t97 N0;
    public final t97 O0;
    public final t97 P0;
    public final t97 Q0;
    public final t97 R0;
    public final t97 S0;
    public final t97 T0;
    public final t97 U0;
    public final t97 V0;
    public final t97 W0;
    public final mu7 X;
    public final t97 X0;
    public final pae Y;
    public final t97 Y0;
    public final sya Z;
    public final t97 Z0;
    public final t97 a1;
    public final f19 b;
    public final t97 b1;
    public final we1 c;
    public final t97 c1;
    public final t97 d1;
    public final t97 e1;
    public final t97 f1;
    public final t97 g1;
    public final t97 h1;
    public final t97 i1;
    public final ydc j1;
    public final e3 k1;
    public final e3 l1;
    public final e3 m1;
    public final e3 n1;
    public final ax8 o;
    public final e3 o1;
    public final e3 p1;
    public final e3 q1;
    public final t0c r1;
    public final grd s1;
    public final t0c t1;
    public final t0c u1;
    public final grd v1;
    public final bv2 w0;
    public final t0c w1;
    public final acc x0;
    public final AtomicBoolean x1;
    public final s86 y0;
    public final l05 y1;
    public final nu7 z0;
    public final l05 z1;

    public zz8(f19 f19Var, we1 we1Var, fw fwVar, mu7 mu7Var) {
        xv8 xv8Var = xv8.a;
        pae dispatchers = xv8Var.getDispatchers();
        sya syaVar = (sya) xv8Var.getAccessor().c(sya.class);
        bv2 bv2Var = (bv2) xv8Var.getAccessor().c(bv2.class);
        acc accVar = new acc(xv8Var.getAccessor().d(xzc.class), xv8Var.getAccessor().d(jb5.class), xv8Var.getAccessor().d(kvd.class), 1);
        pae paeVar = (pae) xv8Var.getAccessor().c(pae.class);
        r7e r7eVarD = xv8Var.getAccessor().d(sce.class);
        r7e r7eVarD2 = xv8Var.getAccessor().d(bv2.class);
        r7e r7eVarD3 = xv8Var.getAccessor().d(b29.class);
        s86 s86Var = new s86();
        s86Var.a = paeVar;
        s86Var.b = s86.class.getName();
        s86Var.c = r7eVarD;
        s86Var.o = r7eVarD2;
        s86Var.X = r7eVarD3;
        r7e r7eVarD4 = xv8Var.getAccessor().d(m0c.class);
        nu7 nu7Var = new nu7();
        nu7Var.a = nu7.class.getName();
        nu7Var.b = r7eVarD4;
        ikc ikcVarB = xv8Var.b();
        Context context = (Context) xv8Var.getAccessor().c(Context.class);
        ju3 ju3VarB = ((n3a) ((pae) xv8Var.getAccessor().c(pae.class))).b();
        r7e r7eVarD5 = xv8Var.getAccessor().d(ed3.class);
        r7e r7eVarD6 = xv8Var.getAccessor().d(b29.class);
        ikc ikcVarB2 = xv8Var.b();
        l83 l83Var = new l83();
        l83Var.a = context;
        l83Var.b = ju3VarB;
        l83Var.c = ikcVarB2;
        l83Var.d = r7eVarD6;
        l83Var.e = r7eVarD5;
        l83Var.f = ez3.O(3, new xd3(9));
        l83Var.g = ez3.O(3, new xd3(10));
        r7e r7eVarD7 = xv8Var.getAccessor().d(pk.class);
        r7e r7eVarD8 = xv8Var.getAccessor().d(tt0.class);
        r7e r7eVarD9 = xv8Var.getAccessor().d(b29.class);
        nxc nxcVar = new nxc();
        nxcVar.a = nxc.class.getName();
        nxcVar.b = r7eVarD7;
        nxcVar.c = r7eVarD8;
        nxcVar.o = r7eVarD9;
        f03 f03Var = (f03) xv8Var.getAccessor().c(f03.class);
        lz lzVar = (lz) xv8Var.getAccessor().c(lz.class);
        r7e r7eVarD10 = xv8Var.getAccessor().d(pk.class);
        r7e r7eVarD11 = xv8Var.getAccessor().d(hba.class);
        r7e r7eVarD12 = xv8Var.getAccessor().d(Application.class);
        r7e r7eVarD13 = xv8Var.getAccessor().d(xzc.class);
        r7e r7eVarD14 = xv8Var.getAccessor().d(ap3.class);
        r7e r7eVarD15 = xv8Var.getAccessor().d(b29.class);
        r7e r7eVarD16 = xv8Var.getAccessor().d(gn8.class);
        r7e r7eVarD17 = xv8Var.getAccessor().d(ap8.class);
        r7e r7eVarD18 = xv8Var.getAccessor().d(pj2.class);
        r7e r7eVarD19 = xv8Var.getAccessor().d(e29.class);
        r7e r7eVarD20 = xv8Var.getAccessor().d(do8.class);
        r7e r7eVarD21 = xv8Var.getAccessor().d(sk7.class);
        r7e r7eVarD22 = xv8Var.getAccessor().d(kp2.class);
        r7e r7eVarD23 = xv8Var.getAccessor().d(h29.class);
        r7e r7eVarD24 = xv8Var.getAccessor().d(cr8.class);
        r7e r7eVarD25 = xv8Var.getAccessor().d(bs8.class);
        r7e r7eVarD26 = xv8Var.getAccessor().d(nve.class);
        r7e r7eVarD27 = xv8Var.getAccessor().d(hc5.class);
        tt0 tt0Var = (tt0) xv8Var.getAccessor().c(tt0.class);
        pae dispatchers2 = xv8Var.getDispatchers();
        long j = f19Var.a;
        ew8 ew8Var = new ew8(j, tt0Var, dispatchers2);
        k19 k19Var = new k19((tt0) xv8Var.getAccessor().c(tt0.class), xv8Var.getDispatchers());
        r7e r7eVarD28 = xv8Var.getAccessor().d(luf.class);
        r7e r7eVarD29 = xv8Var.getAccessor().d(al.class);
        r7e r7eVarD30 = xv8Var.getAccessor().d(ef7.class);
        r7e r7eVarD31 = xv8Var.getAccessor().d(ed3.class);
        r7e r7eVarD32 = xv8Var.getAccessor().d(gj.class);
        r7e r7eVarD33 = xv8Var.getAccessor().d(n76.class);
        r7e r7eVarD34 = xv8Var.getAccessor().d(hb2.class);
        r7e r7eVarD35 = xv8Var.getAccessor().d(okc.class);
        r7e r7eVarD36 = xv8Var.getAccessor().d(iq1.class);
        r7e r7eVarD37 = xv8Var.getAccessor().d(u5f.class);
        this.b = f19Var;
        this.c = we1Var;
        this.o = fwVar;
        this.X = mu7Var;
        this.Y = dispatchers;
        this.Z = syaVar;
        this.w0 = bv2Var;
        this.x0 = accVar;
        this.y0 = s86Var;
        this.z0 = nu7Var;
        this.A0 = ikcVarB;
        this.B0 = l83Var;
        this.C0 = nxcVar;
        this.D0 = f03Var;
        this.E0 = lzVar;
        this.F0 = zz8.class.getName();
        n3a n3aVar = (n3a) dispatchers;
        this.G0 = n3aVar.b().limitedParallelism(1, "messages-list-vm-io");
        this.H0 = r7eVarD10;
        this.I0 = r7eVarD13;
        this.J0 = r7eVarD12;
        this.K0 = r7eVarD16;
        this.L0 = r7eVarD15;
        this.M0 = r7eVarD19;
        this.N0 = r7eVarD11;
        this.O0 = r7eVarD14;
        this.P0 = r7eVarD24;
        this.Q0 = r7eVarD17;
        this.R0 = r7eVarD20;
        this.S0 = r7eVarD18;
        this.T0 = r7eVarD22;
        this.U0 = r7eVarD21;
        this.V0 = r7eVarD25;
        this.W0 = r7eVarD26;
        this.X0 = r7eVarD27;
        this.Y0 = r7eVarD28;
        this.Z0 = r7eVarD29;
        this.a1 = r7eVarD30;
        this.b1 = r7eVarD31;
        this.c1 = r7eVarD32;
        this.d1 = r7eVarD33;
        this.e1 = r7eVarD34;
        this.f1 = r7eVarD35;
        this.g1 = r7eVarD36;
        this.h1 = r7eVarD23;
        this.i1 = r7eVarD37;
        this.j1 = new ydc(p23.B(new m02(1), new m02(0)));
        this.k1 = hwf.t();
        this.l1 = hwf.t();
        this.m1 = hwf.t();
        this.n1 = hwf.t();
        this.o1 = hwf.t();
        this.p1 = hwf.t();
        this.q1 = hwf.t();
        t0c t0cVarM = ((aw2) bv2Var).m(j);
        this.r1 = t0cVarM;
        grd grdVarA = hrd.a(tw8.o);
        this.s1 = grdVarA;
        t0c t0cVar = new t0c(grdVarA);
        this.t1 = t0cVar;
        Continuation continuation = null;
        v11 v11Var = new v11(t0cVarM, t0cVar, new c3(this, continuation, 19), 4);
        hw4 hw4Var = hw4.a;
        qr4 qr4Var = ucd.a;
        this.u1 = ez3.d0(v11Var, this.a, qr4Var, hw4Var);
        grd grdVarA2 = hrd.a(jpc.e);
        this.v1 = grdVarA2;
        this.w1 = new t0c(grdVarA2);
        this.x1 = new AtomicBoolean(false);
        this.y1 = new l05(0);
        this.z1 = new l05(1);
        this.A1 = new epc();
        this.B1 = new l05(0);
        this.C1 = new ConcurrentHashMap(0);
        this.D1 = new HashSet();
        this.E1 = new r7e(new zu4(r7eVarD16, 16, this));
        this.F1 = ez3.J(new ik5(grdVarA, 28), n3aVar.a());
        grd grdVarA3 = hrd.a(null);
        this.G1 = grdVarA3;
        this.H1 = ez3.d0(ez3.s(new ik5(grdVarA, 29), new ik5(t0cVarM, 2), grdVarA3, new b81(this, continuation, 2)), this.a, qr4Var, null);
        i7c i7cVar = new i7c();
        i7cVar.a = f19Var.f;
        ez3.N(ez3.J(new ck5(new djc(new uz8(new v11(new ik5(t0cVarM, 2), fwVar.B, new z9(3, continuation, 22), 4), null, this)), new ox8(this, i7cVar, null), 5), n3aVar.a()), this.a);
        taf.n(this, n3aVar.b(), null, new px8(this, null), 2);
        ez3.N(new ck5(ew8Var.e, new qx8(this, null), 5), this.a);
        ez3.N(new ck5(new s0c(k19Var.a), new rx8(this, null), 5), this.a);
        ((nb9) syaVar.a).e(syaVar.g);
        syaVar.b();
        xs7.E(this.a, null, null, new sx8(this, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object q(defpackage.zz8 r23, defpackage.i22 r24, java.util.List r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz8.q(zz8, i22, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object r(defpackage.zz8 r12, long r13, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz8.r(zz8, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object s(defpackage.zz8 r12, defpackage.vo8 r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz8.s(zz8, vo8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object t(defpackage.zz8 r28, defpackage.vo8 r29, kotlin.coroutines.Continuation r30) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz8.t(zz8, vo8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final x99 A() {
        return (x99) this.E1.getValue();
    }

    public final hba B() {
        return (hba) this.N0.getValue();
    }

    public final void C(String str) {
        qod qodVarD = xs7.D(this.a, ((n3a) this.Y).b(), ru3.b, new ey8(str, this, null));
        this.o1.o1(this, I1[4], qodVarD);
    }

    public final void D(String str) {
        String strA;
        if (str == null || (strA = ((gg7) ((al) this.Z0.getValue())).a(str)) == null) {
            return;
        }
        C(strA);
    }

    public final void E(long j) {
        xs7.E(this.a, null, null, new gy8(this, j, null), 3);
    }

    public final void F(long j, boolean z) {
        boolean z2 = ((tw8) this.s1.getValue()).f(j) >= 0;
        String str = this.F0;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "loadIfNeedAndScrollToMessageByTime: is message with time=" + j + " loaded=" + z2, null);
        }
        if (z2) {
            epc epcVar = this.A1;
            epcVar.getClass();
            epcVar.a.setValue(new bpc(j, true, true, true, z));
        } else {
            ((fw) this.o).r(j);
            epc epcVar2 = this.A1;
            epcVar2.getClass();
            epcVar2.a.setValue(new bpc(j, false, true, true, z));
        }
    }

    public final boolean G(rz rzVar, long j, String str) {
        if (A().d()) {
            A().e(j);
            return true;
        }
        if (rzVar instanceof ag3) {
            return false;
        }
        if (((rzVar instanceof w13) && str == null) || (rzVar instanceof m40)) {
            return false;
        }
        ru3 ru3Var = ru3.b;
        jy8 jy8Var = new jy8(rzVar, this, j, str, null);
        qod qodVarD = xs7.D(this.a, this.G0, ru3Var, jy8Var);
        this.n1.o1(this, I1[3], qodVarD);
        return true;
    }

    public final boolean H(MessageModel messageModel) {
        this.l1.o1(this, I1[1], xs7.D(this.a, this.G0, ru3.b, new ly8(this, messageModel, null)));
        return messageModel.b != 0;
    }

    public final void I(int i, List list) {
        Long l;
        long jLongValue;
        MessageModel messageModelE;
        rz rzVar;
        ak4 ak4Var;
        Long l2;
        int i2 = a7a.y;
        l05 l05Var = this.y1;
        if (i == i2) {
            Long l3 = (Long) o23.X(list);
            if (l3 != null) {
                taf.o(l05Var, new ied(l3.longValue()));
                return;
            }
            return;
        }
        int i3 = a7a.v;
        t0c t0cVar = this.t1;
        l05 l05Var2 = this.B1;
        if (i == i3) {
            if (list.size() != 1) {
                bx8.c.getClass();
                taf.o(l05Var2, bx8.Z1(list, false));
                return;
            }
            Long l4 = (Long) o23.X(list);
            if (l4 != null) {
                MessageModel messageModelE2 = ((tw8) t0cVar.a.getValue()).e(l4.longValue());
                if (messageModelE2 == null) {
                    return;
                }
                bx8 bx8Var = bx8.c;
                boolean z = messageModelE2.y0.d instanceof pc5;
                bx8Var.getClass();
                taf.o(l05Var2, bx8.Z1(list, z));
                return;
            }
            return;
        }
        int i4 = a7a.q;
        pae paeVar = this.Y;
        if (i == i4) {
            taf.n(this, ((n3a) paeVar).b(), null, new ty8(this, list, null), 2);
            return;
        }
        if (i == a7a.z) {
            taf.n(this, ((n3a) paeVar).b(), null, new vy8(this, list, null), 2);
            return;
        }
        int i5 = a7a.w;
        ContextScope contextScope = this.a;
        if (i == i5) {
            this.k1.o1(this, I1[0], xs7.D(contextScope, ((n3a) paeVar).b(), ru3.b, new xy8(this, list, null)));
            return;
        }
        if (i == a7a.s) {
            taf.n(this, ((n3a) paeVar).b(), null, new yy8(this, list, null), 2);
            return;
        }
        if (i == a7a.m) {
            taf.n(this, ((n3a) paeVar).b(), null, new zy8(this, list, null), 2);
            return;
        }
        if (i == a7a.n) {
            taf.n(this, ((n3a) paeVar).b(), null, new az8(this, list, null), 2);
            return;
        }
        if (i == a7a.k) {
            Long l5 = (Long) o23.X(list);
            if (l5 != null) {
                u(l5.longValue(), j63.SPAM);
                return;
            }
            return;
        }
        if (i == a7a.j) {
            Long l6 = (Long) o23.X(list);
            if (l6 != null) {
                u(l6.longValue(), j63.PORNO);
                return;
            }
            return;
        }
        if (i == a7a.g) {
            Long l7 = (Long) o23.X(list);
            if (l7 != null) {
                u(l7.longValue(), j63.EXTREMISM);
                return;
            }
            return;
        }
        if (i == a7a.h) {
            Long l8 = (Long) o23.X(list);
            if (l8 != null) {
                u(l8.longValue(), j63.FAKE);
                return;
            }
            return;
        }
        if (i == a7a.l) {
            Long l9 = (Long) o23.X(list);
            if (l9 != null) {
                u(l9.longValue(), j63.THREAT);
                return;
            }
            return;
        }
        if (i == a7a.i) {
            Long l10 = (Long) o23.X(list);
            if (l10 != null) {
                u(l10.longValue(), j63.OTHER);
                return;
            }
            return;
        }
        if (i == a7a.x) {
            i22 i22Var = (i22) this.r1.a.getValue();
            if (i22Var == null || (l2 = (Long) o23.X(list)) == null) {
                return;
            }
            if (i22Var.X != null) {
                kc3 kc3Var = an8.a;
                taf.o(l05Var, new ded(Collections.singletonList(l2), new hge(c7a.J), null, p23.B(new kc3(a7a.o, new hge(c7a.H), 3, false), new kc3(a7a.p, new hge(c7a.I), 3, false), an8.a)));
                return;
            } else {
                kc3 kc3Var2 = an8.a;
                taf.o(l05Var, new ded(Collections.singletonList(l2), new hge(c7a.G), null, p23.B(new kc3(a7a.o, new hge(c7a.H), 3, false), new kc3(a7a.p, new hge(c7a.I), 3, false), an8.a)));
                return;
            }
        }
        if (i == a7a.o) {
            taf.n(this, ((n3a) paeVar).b(), null, new bz8(this, list, null), 2);
            return;
        }
        if (i == a7a.p) {
            taf.n(this, ((n3a) paeVar).b(), null, new cz8(this, list, null), 2);
            return;
        }
        if (i == a7a.C) {
            taf.n(this, ((n3a) paeVar).b(), null, new dz8(this, list, null), 2);
            return;
        }
        if (i == a7a.B) {
            Long l11 = (Long) o23.X(list);
            if (l11 != null) {
                A().e(l11.longValue());
                return;
            }
            return;
        }
        if (i == a7a.u) {
            Long l12 = (Long) o23.X(list);
            if (l12 != null) {
                taf.o(l05Var, new fed(l12.longValue()));
                return;
            }
            return;
        }
        if (i == a7a.c) {
            taf.n(this, ((n3a) paeVar).b(), null, new py8(this, list, null), 2);
            return;
        }
        if (i == a7a.b) {
            taf.n(this, ((n3a) paeVar).b(), null, new ry8(this, null), 2);
            return;
        }
        if (i == a7a.a) {
            taf.n(this, ((n3a) paeVar).b(), null, new sy8(this, list, null), 2);
            return;
        }
        int i6 = a7a.A;
        HashSet hashSet = this.D1;
        if (i == i6) {
            Long l13 = (Long) o23.X(list);
            if (l13 != null) {
                long jLongValue2 = l13.longValue();
                if (hashSet.contains(l13)) {
                    return;
                }
                hashSet.add(l13);
                taf.n(this, ((n3a) paeVar).b(), null, new xx8(this, jLongValue2, null), 2);
                return;
            }
            return;
        }
        if (i == a7a.r) {
            Long l14 = (Long) o23.X(list);
            if (l14 != null) {
                long jLongValue3 = l14.longValue();
                if (hashSet.contains(l14)) {
                    return;
                }
                hashSet.add(l14);
                l83 l83Var = this.B0;
                l83Var.getClass();
                ez3.N(new ck5(ez3.J(new djc(new vt3(l83Var, jLongValue3, null)), (ju3) l83Var.b), new vx8(this, jLongValue3, null), 5), contextScope);
                return;
            }
            return;
        }
        if (i != opb.messages_list_context_action_share_externally || (l = (Long) o23.X(list)) == null || (messageModelE = ((tw8) t0cVar.a.getValue()).e((jLongValue = l.longValue()))) == null || (rzVar = messageModelE.y0.d) == null) {
            return;
        }
        if (!(rzVar instanceof pc5)) {
            if (rzVar instanceof wid) {
                wid widVar = (wid) rzVar;
                bx8 bx8Var2 = bx8.c;
                long j = widVar.c.a;
                ak4 ak4Var2 = ak4.b;
                bx8Var2.getClass();
                taf.o(l05Var2, bx8.b2(jLongValue, j, widVar.b, ak4Var2));
                return;
            }
            return;
        }
        pc5 pc5Var = (pc5) rzVar;
        bx8 bx8Var3 = bx8.c;
        int iT = hr1.t(pc5Var.j);
        if (iT == 0) {
            ak4Var = ak4.o;
        } else if (iT == 1) {
            ak4Var = ak4.b;
        } else if (iT == 2) {
            ak4Var = ak4.Y;
        } else {
            if (iT != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ak4Var = ak4.w0;
        }
        ak4 ak4Var3 = ak4Var;
        bx8Var3.getClass();
        taf.o(l05Var2, bx8.b2(jLongValue, pc5Var.a, pc5Var.c, ak4Var3));
    }

    public final void J(long j, boolean z, boolean z2, boolean z3) {
        this.D1.remove(Long.valueOf(j));
        if (!z) {
            hba hbaVarB = B();
            hbaVarB.f(new vba(phc.J));
            hbaVarB.h(new hge(c7a.p0));
            hbaVarB.j();
            return;
        }
        int i = z2 ? c7a.o0 : z3 ? c7a.m0 : c7a.n0;
        hba hbaVarB2 = B();
        hbaVarB2.f(new vba(phc.m));
        hbaVarB2.h(new hge(i));
        hbaVarB2.j();
    }

    public final void K(qod qodVar) {
        this.m1.o1(this, I1[2], qodVar);
    }

    @Override // defpackage.taf
    public final void p() {
        ((fw) this.o).h();
        sya syaVar = this.Z;
        e3 e3Var = syaVar.d;
        k77[] k77VarArr = sya.i;
        g37 g37Var = (g37) e3Var.T0(syaVar, k77VarArr[0]);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        syaVar.d.o1(syaVar, k77VarArr[0], null);
        syaVar.e.setValue(null);
        ((nb9) syaVar.a).s(syaVar.g);
        this.C1.clear();
        this.D1.clear();
        lz lzVar = this.E0;
        e3 e3Var2 = lzVar.d;
        k77[] k77VarArr2 = lz.f;
        g37 g37Var2 = (g37) e3Var2.T0(lzVar, k77VarArr2[0]);
        if (g37Var2 != null) {
            g37Var2.cancel(null);
        }
        lzVar.d.o1(lzVar, k77VarArr2[0], null);
        lzVar.e.setValue(null);
    }

    public final void u(long j, j63 j63Var) {
        taf.n(this, ((n3a) this.Y).b(), null, new ux8(this, j63Var, j, null), 2);
    }

    public final js8 v() {
        i22 i22Var = (i22) this.r1.a.getValue();
        if (i22Var == null) {
            return null;
        }
        boolean zG = i22Var.G();
        o62 o62Var = i22Var.b;
        if (zG) {
            return new fs8(o62Var.a);
        }
        if (i22Var.F()) {
            tf3 tf3VarK = i22Var.k();
            if (tf3VarK != null) {
                return new hs8(tf3VarK.n());
            }
            return null;
        }
        if (!i22Var.J()) {
            return new gs8(o62Var.a);
        }
        tf3 tf3VarK2 = i22Var.k();
        if (tf3VarK2 != null) {
            return new is8(tf3VarK2.n());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object w(long r6, java.lang.String r8, long r9, boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            r5 = this;
            boolean r0 = r12 instanceof defpackage.yx8
            if (r0 == 0) goto L13
            r0 = r12
            yx8 r0 = (defpackage.yx8) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            yx8 r0 = new yx8
            r0.<init>(r5, r12)
        L18:
            java.lang.Object r12 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.lang.String r8 = r0.o
            defpackage.wx3.H(r12)
            goto L92
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            defpackage.wx3.H(r12)
            t97 r12 = r5.I0
            java.lang.Object r12 = r12.getValue()
            xzc r12 = (defpackage.xzc) r12
            vqc r12 = (defpackage.vqc) r12
            r12.getClass()
            ru.ok.tamtam.android.prefs.PmsKey r2 = ru.ok.tamtam.android.prefs.PmsKey.f85newmediaviewerenabled
            r4 = 0
            boolean r12 = r12.m(r2, r4)
            if (r12 == 0) goto L7b
            bx8 r5 = defpackage.bx8.c
            r5.getClass()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r12 = ":attach/viewer?chat_id="
            r5.<init>(r12)
            r5.append(r6)
            java.lang.String r6 = "&attach_id="
            r5.append(r6)
            r5.append(r8)
            java.lang.String r6 = "&msg_id="
            r5.append(r6)
            r5.append(r9)
            java.lang.String r6 = "&single="
            r5.append(r6)
            r5.append(r11)
            java.lang.String r5 = r5.toString()
            a34 r6 = new a34
            r6.<init>(r5)
            goto Laf
        L7b:
            t97 r5 = r5.U0
            java.lang.Object r5 = r5.getValue()
            sk7 r5 = (defpackage.sk7) r5
            mv9 r5 = defpackage.sk7.a(r5, r9)
            r0.o = r8
            r0.Z = r3
            java.lang.Object r12 = defpackage.e07.d(r5, r0)
            if (r12 != r1) goto L92
            return r1
        L92:
            xm8 r12 = (defpackage.xm8) r12
            xv8 r5 = defpackage.xv8.a
            w4 r5 = r5.getAccessor()
            java.lang.Class<na7> r6 = defpackage.na7.class
            java.lang.Object r5 = r5.c(r6)
            na7 r5 = (defpackage.na7) r5
            r5.getClass()
            nr8 r5 = new nr8
            r5.<init>(r12)
            ofa r6 = new ofa
            r6.<init>(r5, r8)
        Laf:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz8.w(long, java.lang.String, long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object x(long r9, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.zx8
            if (r0 == 0) goto L13
            r0 = r11
            zx8 r0 = (defpackage.zx8) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            zx8 r0 = new zx8
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.wx3.H(r11)
            goto L43
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L2f:
            defpackage.wx3.H(r11)
            t97 r8 = r8.K0
            java.lang.Object r8 = r8.getValue()
            gn8 r8 = (defpackage.gn8) r8
            r0.Y = r3
            java.io.Serializable r11 = r8.c(r9, r0)
            if (r11 != r1) goto L43
            return r1
        L43:
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            es r8 = new es
            r9 = 2
            r8.<init>(r9, r11)
            xz6 r9 = new xz6
            r10 = 22
            r9.<init>(r10)
            sg5 r8 = defpackage.myc.M(r8, r9)
            h87 r9 = new h87
            bn8 r2 = defpackage.bn8.a
            java.lang.Class<bn8> r3 = defpackage.bn8.class
            java.lang.String r4 = "convert"
            r1 = 1
            java.lang.String r5 = "convert$message_list_release(Lru/ok/tamtam/messages/MessageAction;)Lone/me/sdk/contextmenu/ContextMenuAction;"
            r6 = 0
            r7 = 6
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            vqe r10 = new vqe
            r10.<init>(r8, r9)
            java.util.List r8 = defpackage.myc.U(r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz8.x(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final b29 y() {
        return (b29) this.L0.getValue();
    }

    public final nve z() {
        return (nve) this.W0.getValue();
    }
}
