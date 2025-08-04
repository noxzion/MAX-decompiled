package defpackage;

import android.content.res.Resources;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import ru.ok.tamtam.exception.ChatNotFoundException;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class t52 {
    public static final yz I = new yz(10);
    public static final yz J = new yz(9);
    public static final EnumSet K;
    public static final EnumSet L;
    public static final EnumSet M;
    public static final ak0 N;
    public final nj4 A;
    public final nj4 B;
    public final t97 C;
    public final nj4 D;
    public s52 G;
    public final nj4 l;
    public final tt0 m;
    public final g2b n;
    public final nj4 o;
    public final nj4 p;
    public final nj4 q;
    public final nj4 r;
    public final nj4 s;
    public final nj4 t;
    public final qmc u;
    public final nj4 v;
    public final nj4 w;
    public final nj4 x;
    public final qmc y;
    public final qmc z;
    public i22 a = null;
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ConcurrentHashMap c = new ConcurrentHashMap();
    public final ConcurrentHashMap d = new ConcurrentHashMap();
    public final ConcurrentHashMap e = new ConcurrentHashMap();
    public final ConcurrentHashMap f = new ConcurrentHashMap();
    public final ConcurrentHashMap g = new ConcurrentHashMap();
    public final ConcurrentHashMap h = new ConcurrentHashMap();
    public volatile boolean i = false;
    public final l73 j = new l73();
    public final Set k = Collections.synchronizedSet(new HashSet());
    public final grd E = hrd.a(null);
    public final yr F = new yr(0);
    public final ReentrantLock H = new ReentrantLock();

    static {
        m62 m62Var = m62.a;
        m62 m62Var2 = m62.b;
        K = EnumSet.of(m62Var, m62Var2, m62.c, m62.X, m62.o, m62.Y, m62.Z);
        L = EnumSet.of(m62Var, m62Var2);
        M = EnumSet.of(m62Var);
        N = new ak0(17);
    }

    public t52(nj4 nj4Var, tt0 tt0Var, g2b g2bVar, nj4 nj4Var2, nj4 nj4Var3, nj4 nj4Var4, nj4 nj4Var5, nj4 nj4Var6, nj4 nj4Var7, qmc qmcVar, nj4 nj4Var8, nj4 nj4Var9, nj4 nj4Var10, nj4 nj4Var11, qmc qmcVar2, qmc qmcVar3, nj4 nj4Var12, nj4 nj4Var13, t97 t97Var) {
        this.l = nj4Var;
        this.m = tt0Var;
        this.n = g2bVar;
        this.o = nj4Var2;
        this.D = nj4Var11;
        this.p = nj4Var3;
        this.q = nj4Var4;
        this.r = nj4Var5;
        this.s = nj4Var6;
        this.t = nj4Var7;
        this.u = qmcVar;
        this.v = nj4Var8;
        this.w = nj4Var9;
        this.x = nj4Var10;
        this.y = qmcVar2;
        this.z = qmcVar3;
        this.A = nj4Var12;
        this.B = nj4Var13;
        this.C = t97Var;
    }

    public static b62 G(y52 y52Var, Set set) {
        if (e00.G0.equals(set)) {
            b62 b62Var = y52Var.q;
            return b62Var != null ? b62Var : b62.g;
        }
        if (e00.H0.equals(set)) {
            b62 b62Var2 = y52Var.r;
            return b62Var2 != null ? b62Var2 : b62.g;
        }
        if (e00.I0.equals(set)) {
            b62 b62Var3 = y52Var.s;
            return b62Var3 != null ? b62Var3 : b62.g;
        }
        if (e00.J0.equals(set)) {
            b62 b62Var4 = y52Var.t;
            return b62Var4 != null ? b62Var4 : b62.g;
        }
        if (e00.K0.equals(set)) {
            b62 b62Var5 = y52Var.u;
            return b62Var5 != null ? b62Var5 : b62.g;
        }
        if (e00.L0.equals(set)) {
            b62 b62Var6 = y52Var.v;
            return b62Var6 != null ? b62Var6 : b62.g;
        }
        if (e00.M0.equals(set)) {
            b62 b62Var7 = y52Var.w;
            return b62Var7 != null ? b62Var7 : b62.g;
        }
        b62 b62Var8 = b62.f;
        return new b62(null, 0, 0L, 0L, Collections.emptyList());
    }

    public static b62 H(o62 o62Var, Set set) {
        if (e00.G0.equals(set)) {
            b62 b62Var = o62Var.q;
            return b62Var != null ? b62Var : b62.g;
        }
        if (e00.H0.equals(set)) {
            b62 b62Var2 = o62Var.r;
            return b62Var2 != null ? b62Var2 : b62.g;
        }
        if (e00.I0.equals(set)) {
            b62 b62Var3 = o62Var.s;
            return b62Var3 != null ? b62Var3 : b62.g;
        }
        if (e00.J0.equals(set)) {
            b62 b62Var4 = o62Var.t;
            return b62Var4 != null ? b62Var4 : b62.g;
        }
        if (e00.K0.equals(set)) {
            b62 b62Var5 = o62Var.u;
            return b62Var5 != null ? b62Var5 : b62.g;
        }
        if (e00.L0.equals(set)) {
            b62 b62Var6 = o62Var.v;
            return b62Var6 != null ? b62Var6 : b62.g;
        }
        if (e00.M0.equals(set)) {
            b62 b62Var7 = o62Var.w;
            return b62Var7 != null ? b62Var7 : b62.g;
        }
        b62 b62Var8 = b62.f;
        return new b62(null, 0, 0L, 0L, Collections.emptyList());
    }

    public static boolean K(o62 o62Var, Set set) {
        return e00.G0.equals(set) ? o62Var.q != null : e00.H0.equals(set) ? o62Var.r != null : e00.I0.equals(set) ? o62Var.s != null : e00.J0.equals(set) ? o62Var.t != null : e00.K0.equals(set) ? o62Var.u != null : e00.L0.equals(set) ? o62Var.v != null : e00.M0.equals(set) && o62Var.w != null;
    }

    public static /* synthetic */ String a(String str) {
        return wn6.i("syncSelf(", str, "): unlocked");
    }

    public static void a0(y52 y52Var, Set set, b62 b62Var) {
        if (e00.G0.equals(set)) {
            y52Var.q = b62Var;
            return;
        }
        if (e00.H0.equals(set)) {
            y52Var.r = b62Var;
            return;
        }
        if (e00.I0.equals(set)) {
            y52Var.s = b62Var;
            return;
        }
        if (e00.J0.equals(set)) {
            y52Var.t = b62Var;
            return;
        }
        if (e00.K0.equals(set)) {
            y52Var.u = b62Var;
        } else if (e00.L0.equals(set)) {
            y52Var.v = b62Var;
        } else if (e00.M0.equals(set)) {
            y52Var.w = b62Var;
        }
    }

    public static void l0(y52 y52Var, vo8 vo8Var) {
        if (vo8Var.n()) {
            return;
        }
        y52Var.j = vo8Var.b;
        long j = y52Var.k;
        long j2 = vo8Var.o;
        if (j2 > j) {
            y52Var.k = j2;
            return;
        }
        long j3 = vo8Var.A0;
        if (j3 > j) {
            y52Var.k = j3;
        }
    }

    public static boolean m(i22 i22Var, EnumSet enumSet, boolean z, jb5 jb5Var) {
        o62 o62Var = i22Var.b;
        if (o62Var.b != n62.c) {
            if (!z && i22Var.H() && i22Var.b0() && !i22Var.a0() && i22Var.I()) {
                return true;
            }
            if (i22Var.H() && !i22Var.b0() && i22Var.A() && o62Var.a().e == 0) {
                return false;
            }
            return enumSet.contains(o62Var.c);
        }
        if (i22Var.G() && !i22Var.e0() && o62Var.a().e == 0) {
            return false;
        }
        if (z) {
            boolean z2 = ((kb5) jb5Var).s() && (i22Var.w() || i22Var.a0() || d8.v(i22Var.d(i22Var.Y), 512));
            if ((i22Var.v() || z2) && i22Var.A()) {
                return true;
            }
        } else if (i22Var.Z()) {
            return true;
        }
        return false;
    }

    public static void q(y52 y52Var) {
        f62 f62Var = y52Var.p;
        if (f62Var == null) {
            f62Var = f62.h;
        }
        e62 e62VarA = f62Var.a();
        e62VarA.e = 0L;
        y52Var.p = new f62(e62VarA);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void t(defpackage.y52 r13, long r14, long r16, int r18, long r19, java.util.Map r21, long r22, int r24, long r25, long r27, java.lang.String r29, java.lang.String r30, defpackage.x3a r31) {
        /*
            r0 = r13
            r1 = r14
            r3 = r16
            r5 = r18
            r6 = r19
            r8 = r31
            r9 = 2
            r10 = 0
            if (r5 == r9) goto L13
            int r12 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r12 == 0) goto L15
        L13:
            r0.l = r3
        L15:
            if (r5 == r9) goto L1b
            int r3 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r3 == 0) goto L1d
        L1b:
            r0.a = r1
        L1d:
            int r1 = defpackage.hr1.t(r18)
            r2 = 3
            r3 = 1
            if (r1 == r3) goto L35
            n62 r4 = defpackage.n62.b
            if (r1 == r9) goto L37
            if (r1 == r2) goto L32
            r10 = 4
            if (r1 == r10) goto L2f
            goto L37
        L2f:
            n62 r4 = defpackage.n62.o
            goto L37
        L32:
            n62 r4 = defpackage.n62.c
            goto L37
        L35:
            n62 r4 = defpackage.n62.a
        L37:
            r0.b = r4
            if (r5 != r2) goto L60
            java.lang.Long r1 = java.lang.Long.valueOf(r19)
            java.util.List r1 = java.util.Collections.singletonList(r1)
            r0.I = r1
            java.lang.Long r1 = java.lang.Long.valueOf(r19)
            w52 r2 = new w52
            r2.<init>()
            r2.b = r6
            r4 = 2047(0x7ff, float:2.868E-42)
            r2.a = r4
            x52 r4 = new x52
            r4.<init>(r2)
            java.util.Map r1 = java.util.Collections.singletonMap(r1, r4)
            r13.e(r1)
        L60:
            if (r24 == 0) goto L6d
            int r1 = defpackage.hr1.t(r24)
            if (r1 == r3) goto L69
            goto L6a
        L69:
            r9 = r3
        L6a:
            r0.r0 = r9
            goto L6f
        L6d:
            r0.r0 = r9
        L6f:
            m62 r1 = defpackage.m62.Z
            r0.c = r1
            r0.d = r6
            int r1 = r21.size()
            r0.G = r1
            java.util.Map r1 = r13.d()
            r2 = r21
            r1.putAll(r2)
            r1 = r22
            r0.k = r1
            r1 = r25
            r0.p0 = r1
            r1 = r27
            r0.q0 = r1
            r1 = r29
            r0.g = r1
            r1 = r30
            r0.h = r1
            if (r8 == 0) goto La7
            java.lang.Object r1 = r8.b
            long[] r1 = (long[]) r1
            int r2 = r1.length
            if (r2 <= 0) goto La7
            g62 r2 = new g62
            r2.<init>(r1)
            goto La8
        La7:
            r2 = 0
        La8:
            r0.D = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t52.t(y52, long, long, int, long, java.util.Map, long, int, long, long, java.lang.String, java.lang.String, x3a):void");
    }

    public final p62 A(long j) {
        p62 p62Var = (p62) this.e.get(Long.valueOf(j));
        return (p62Var != null || this.i) ? p62Var : ((hz3) ((a04) this.l.get())).b.e(j);
    }

    public final i22 B(long j) {
        ConcurrentHashMap concurrentHashMap = this.f;
        i22 i22Var = (i22) concurrentHashMap.get(Long.valueOf(j));
        if (i22Var != null) {
            return n(i22Var);
        }
        e();
        return n((i22) concurrentHashMap.get(Long.valueOf(j)));
    }

    public final ArrayList C(EnumSet enumSet, boolean z, w1b w1bVar) {
        boolean zTest;
        e();
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f.entrySet().iterator();
        while (it.hasNext()) {
            i22 i22Var = (i22) ((Map.Entry) it.next()).getValue();
            if (w1bVar != null) {
                try {
                    zTest = w1bVar.test(i22Var);
                } catch (Exception unused) {
                }
            } else {
                zTest = true;
            }
            if (zTest && m(i22Var, enumSet, z, ((j2b) this.n).e)) {
                arrayList.add(i22Var);
            }
        }
        return arrayList;
    }

    public final List D(Comparator comparator) {
        ArrayList arrayListW = w(null);
        Collections.sort(arrayListW, comparator);
        return Collections.unmodifiableList(arrayListW);
    }

    public final i22 E(long j) {
        return (i22) this.c.get(Long.valueOf(j ^ J()));
    }

    public final int F() {
        Iterator it = this.f.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((i22) it.next()).b.a().e != 0) {
                i++;
            }
        }
        return i;
    }

    public final mc9 I(long j) {
        Long lValueOf = Long.valueOf(j);
        yr yrVar = this.F;
        Object objA = yrVar.get(lValueOf);
        if (objA == null) {
            objA = hrd.a(null);
            yrVar.put(lValueOf, objA);
        }
        return (mc9) objA;
    }

    public final long J() {
        return ((j2b) this.n).a.s();
    }

    public final boolean L(long j, z52 z52Var) {
        i22 i22VarB = B(j);
        return i22VarB != null && i22VarB.b.B.contains(z52Var);
    }

    public final p62 M(long j) {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "t52", us8.i(j, "insertDialog contactId="), null);
        }
        long J2 = J();
        long J3 = J() ^ j;
        yr yrVar = new yr(2);
        yrVar.put(Long.valueOf(J2), 0L);
        yrVar.put(Long.valueOf(j), 0L);
        y52 y52Var = new y52();
        t(y52Var, J3, J3, 2, J2, yrVar, 0L, 3, 0L, 0L, "", "", null);
        o62 o62Var = new o62(y52Var);
        i22 i22VarE = E(j);
        if (i22VarE == null) {
            return new p62(((hz3) ((a04) this.l.get())).b.d(o62Var), o62Var);
        }
        ((hz3) ((a04) this.l.get())).b.g(i22VarE.a, o62Var);
        return new p62(i22VarE.a, i22VarE.b);
    }

    public final vo8 N(long j, ym8 ym8Var) throws Throwable {
        udd.q("t52", "insertMessageIfNeeded");
        if (ym8Var == null) {
            return null;
        }
        nj4 nj4Var = this.s;
        vo8 vo8VarJ = ((to8) nj4Var.get()).j(j, ym8Var.a);
        if (vo8VarJ != null) {
            return vo8VarJ;
        }
        long j2 = ym8Var.Y;
        if (j2 != 0) {
            nec necVar = ((hz3) ((to8) nj4Var.get()).a).c;
            jp8 jp8VarH = necVar.d().h(j, j2);
            vo8 vo8VarB = jp8VarH != null ? necVar.b(jp8VarH) : null;
            if (vo8VarB != null) {
                udd.p("t52", "last message for chat %d founded by cid %d. Update it", Long.valueOf(j), Long.valueOf(j2));
                nec necVar2 = ((hz3) ((a04) this.l.get())).c;
                s59 s59Var = bp8.b;
                necVar2.getClass();
                necVar2.o(ym8Var, j, false, null);
                ((to8) nj4Var.get()).w(vo8VarB, fu7.g(ym8Var.w0, (zpc) this.q.get()));
                return ((to8) nj4Var.get()).q(vo8VarB.b);
            }
        }
        udd.p("t52", "insertMessageIfNeeded: insert message, cid = %d, chatId = %d, chatId = %d", Long.valueOf(j2), Long.valueOf(j), Long.valueOf(ym8Var.b));
        return ((to8) nj4Var.get()).q(((to8) nj4Var.get()).f(j, J(), ym8Var));
    }

    public final void O() throws Resources.NotFoundException {
        yia yiaVar;
        e();
        if (this.f.isEmpty()) {
            return;
        }
        Iterator it = this.f.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                this.m.c(new mw2(Collections.emptyList(), true));
                return;
            }
            i22 i22Var = (i22) it.next();
            boolean z = i22Var.y0 != null;
            boolean z2 = i22Var.z0 != null;
            boolean z3 = i22Var.B0 != null;
            boolean z4 = i22Var.A0.get() != null;
            i22Var.y0 = null;
            i22Var.z0 = null;
            i22Var.B0 = null;
            i22Var.A0.set(null);
            if (z) {
                i22Var.h0();
            }
            if (z2) {
                i22Var.g0();
            }
            if (z3) {
                i22Var.i0();
            }
            if (z4 && (yiaVar = (yia) i22Var.A0.updateAndGet(new g22(i22Var, 0))) != null) {
            }
        }
    }

    public final boolean P(i22 i22Var) {
        i22 i22Var2 = this.a;
        return i22Var2 != null && i22Var.a == i22Var2.a;
    }

    public final void Q(long j) {
        i22 i22VarB = B(j);
        if (i22VarB != null) {
            h(j, false, new j9(this, 17, i22VarB));
        }
        i22 i22VarI = i(j, m62.b);
        eha ehaVar = (eha) this.v.get();
        long j2 = i22VarI.b.a;
        ehaVar.getClass();
        eha.a(j2);
        pk pkVar = (pk) this.p.get();
        o62 o62Var = i22VarI.b;
        long j3 = o62Var.a;
        gy9 gy9Var = (gy9) pkVar;
        if (gy9Var.o(j)) {
            gy9.w(gy9Var, new w92(((j2b) gy9Var.z()).a.n(), j, j3));
        }
        t97 t97Var = this.C;
        if (t97Var.getValue() != null) {
            b92 b92Var = (b92) ((v72) t97Var.getValue());
            b92Var.getClass();
            xs7.E(b92Var.Z, null, null, new o82(b92Var, o62Var.a, null), 3);
        }
        mw2 mw2Var = new mw2(Collections.singletonList(Long.valueOf(j)), true);
        tt0 tt0Var = this.m;
        tt0Var.c(mw2Var);
        tt0Var.c(new ea7(j));
    }

    public final void R(long j, y52 y52Var, vo8 vo8Var) {
        udd.p("t52", "onControlMessage, chatId = %d, messageDb.event = %s", Long.valueOf(y52Var.a), vo8Var.f().a);
        t00 t00VarF = vo8Var.f();
        int iOrdinal = t00VarF.a.ordinal();
        z52 z52Var = z52.c;
        switch (iOrdinal) {
            case 1:
            case 2:
                Iterator it = t00VarF.c.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    if (!L(j, z52Var)) {
                        y52Var.d().put(l, 0L);
                    }
                }
                break;
            case 3:
                boolean zL = L(j, z52Var);
                long j2 = t00VarF.b;
                if (!zL) {
                    y52Var.d().remove(Long.valueOf(j2));
                }
                if (j2 == J()) {
                    y52Var.c = m62.b;
                    break;
                }
                break;
            case 4:
                Map mapD = y52Var.d();
                long j3 = vo8Var.Y;
                mapD.remove(Long.valueOf(j3));
                if (j3 == J()) {
                    y52Var.c = m62.o;
                    break;
                }
                break;
            case 5:
                if (!L(j, z52.a)) {
                    y52Var.g = t00VarF.d;
                    break;
                }
                break;
            case 6:
                if (!L(j, z52.b)) {
                    y52Var.h = t00VarF.f;
                    break;
                }
                break;
        }
    }

    public final i22 S(long j, long j2, vo8 vo8Var) {
        StringBuilder sbK = hr1.k(j, "onMsgSend, chatId = ", ", serverChatId = ");
        sbK.append(j2);
        sbK.append(", messageDb = ");
        sbK.append(vo8Var);
        udd.q("t52", sbK.toString());
        return h(j, true, new u42(this, j2, vo8Var, j));
    }

    public final i22 T(final long j, final boolean z, final vo8 vo8Var, final boolean z2, final long j2) {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.X;
            StringBuilder sbK = hr1.k(j, "onNotifMessage: chatId=", ",message=");
            sbK.append(vo8Var.b);
            sbK.append(",updateNewMessage=");
            sbK.append(z2);
            fn6Var.d(tn7Var, "t52", sbK.toString(), null);
        }
        return h(j, true, new of3() { // from class: v42
            /* JADX WARN: Removed duplicated region for block: B:80:0x0197  */
            @Override // defpackage.of3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void accept(java.lang.Object r32) {
                /*
                    Method dump skipped, instructions count: 480
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.v42.accept(java.lang.Object):void");
            }
        });
    }

    public final void U(long j, p62 p62Var) {
        this.d.put(Long.valueOf(j), p62Var);
        o62 o62Var = p62Var.c;
        long j2 = o62Var.a;
        if (j2 != 0 || o62Var.f(((j2b) this.n).a.s())) {
            this.e.put(Long.valueOf(j2), p62Var);
        }
        this.b.put(Long.valueOf(p62Var.c.l), p62Var);
    }

    public final void V(long j, boolean z) {
        udd.q("t52", "removeFromFavorites: " + j);
        Z(j, 0L, z);
    }

    public final void W(long j, z52 z52Var) {
        if (L(j, z52Var)) {
            h(j, false, new k52(z52Var, 0));
        }
    }

    public final p62 X(long j) {
        o72 o72Var;
        xdc xdcVar = ((hz3) ((a04) this.l.get())).b;
        yp2 yp2VarC = xdcVar.c();
        yp2VarC.getClass();
        pec pecVarA = pec.a(1, "SELECT * FROM chats WHERE id = ?");
        pecVarA.j(1, j);
        aec aecVar = yp2VarC.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "server_id");
            int iO3 = gp0.o(cursorO, "data");
            int iO4 = gp0.o(cursorO, "favourite_index");
            int iO5 = gp0.o(cursorO, "sort_time");
            int iO6 = gp0.o(cursorO, "cid");
            if (cursorO.moveToFirst()) {
                o72Var = new o72(cursorO.getLong(iO), cursorO.getLong(iO2), yp2VarC.a().a(cursorO.isNull(iO3) ? null : cursorO.getBlob(iO3)), cursorO.getLong(iO4), cursorO.getLong(iO5), cursorO.getLong(iO6));
            } else {
                o72Var = null;
            }
            if (o72Var != null) {
                return xdcVar.a(o72Var);
            }
            return null;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public final void Y(long j, boolean z) {
        udd.p("t52", "setChatSubscribedToUpdates: chatId=%d, subscribed=%b", Long.valueOf(j), Boolean.valueOf(z));
        try {
        } catch (Throwable th) {
            udd.s("t52", "setChatSubscribedToUpdates fail!", th);
        }
    }

    public final void Z(long j, long j2, boolean z) {
        h(j, false, new f00(j2, 3));
        if (z) {
            ((gy9) ((pk) this.p.get())).r(j);
        }
        this.m.c(new mw2(Collections.singletonList(Long.valueOf(j)), true));
    }

    public final i22 b(n62 n62Var, List list, String str, String str2) {
        p62 p62Var;
        if (n62Var == n62.a) {
            p62Var = M(((Long) list.get(0)).longValue());
        } else {
            long J2 = J();
            long jNanoTime = System.nanoTime();
            yr yrVar = new yr(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                yrVar.put((Long) it.next(), 0L);
            }
            yrVar.put(Long.valueOf(J2), 0L);
            y52 y52Var = new y52();
            t(y52Var, 0L, jNanoTime, 3, J2, yrVar, 0L, 3, 0L, 0L, str, str2, null);
            o62 o62Var = new o62(y52Var);
            p62Var = new p62(((hz3) ((a04) this.l.get())).b.d(o62Var), o62Var);
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "t52", "add chat; chatId=" + p62Var.b + ",type=" + n62Var, null);
        }
        U(p62Var.b, p62Var);
        return h0(p62Var.b, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.i22 b0(defpackage.j22 r49, defpackage.tn2 r50) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t52.b0(j22, tn2):i22");
    }

    public final void c(long j, z52 z52Var) {
        if (L(j, z52Var)) {
            return;
        }
        h(j, false, new k52(z52Var, 1));
    }

    public final zb9 c0(List list) {
        return (zb9) e0("storeChatsFromServer", new ic0(this, list, (Object) null, 20));
    }

    public final void d(long j, List list) {
        i22 i22VarB = B(j);
        if (i22VarB != null) {
            h(j, false, new d52(0, list));
            this.m.c(new mw2(Collections.singletonList(Long.valueOf(i22VarB.a)), false));
        }
    }

    public final zb9 d0(List list, Map map) {
        return (zb9) e0("storeChatsFromServer", new ic0(this, list, map, 20));
    }

    public final void e() {
        if (this.i) {
            return;
        }
        f0("awaitLoading", new w42(this, 0));
    }

    public final Object e0(String str, r3e r3eVar) {
        fn6 fn6Var;
        fn6 fn6Var2;
        fn6 fn6Var3;
        if (str != null) {
            fn6 fn6Var4 = udd.e;
            if (fn6Var4 != null && fn6Var4.c()) {
                fn6Var4.d(tn7.X, "t52", "syncSelf(" + str + ')', null);
            }
            if (this.H.isLocked() && (fn6Var3 = udd.e) != null && fn6Var3.c()) {
                tn7 tn7Var = tn7.Z;
                StringBuilder sbM = hr1.m("syncSelf(", str, "): self is locked! ");
                sbM.append(this.H.getHoldCount());
                fn6Var3.d(tn7Var, "t52", sbM.toString(), null);
            }
        }
        this.H.lock();
        try {
            Object obj = r3eVar.get();
            this.H.unlock();
            if (str != null && (fn6Var2 = udd.e) != null && fn6Var2.c()) {
                fn6Var2.d(tn7.X, "t52", a(str), null);
            }
            return obj;
        } catch (Throwable th) {
            this.H.unlock();
            if (str != null && (fn6Var = udd.e) != null && fn6Var.c()) {
                fn6Var.d(tn7.X, "t52", a(str), null);
            }
            throw th;
        }
    }

    public final v63 f() {
        l73 l73Var = this.j;
        return (l73Var.a.get() == l73.X && l73Var.c == null) ? c73.a : l73Var;
    }

    public final void f0(String str, Runnable runnable) {
        e0(str, new zx1(6, runnable));
    }

    public final i22 g(p62 p62Var, vo8 vo8Var) {
        i22 i22VarB = ((p72) this.x.get()).b(p62Var, vo8Var);
        f0(null, new a52(this, p62Var.b, i22VarB, true));
        return i22VarB;
    }

    public final void g0(long j) {
        i22 i22VarB = B(j);
        if (i22VarB != null) {
            l(0L, i22VarB);
            ((gy9) ((pk) this.p.get())).r(i22VarB.a);
            t97 t97Var = this.C;
            if (t97Var.getValue() != null) {
                v72 v72Var = (v72) t97Var.getValue();
                long j2 = i22VarB.b.a;
                b92 b92Var = (b92) v72Var;
                qod qodVar = b92Var.L0;
                if (qodVar != null) {
                    qodVar.cancel((CancellationException) null);
                }
                u82 u82Var = new u82(b92Var, null);
                b92Var.L0 = xs7.E(b92Var.Z, b92Var.Y, null, u82Var, 2);
            }
        }
    }

    public final i22 h(long j, boolean z, of3 of3Var) {
        if (z(j) == null) {
            e();
        }
        p62 p62VarZ = z(j);
        if (p62VarZ == null) {
            udd.q("t52", "changeChatField: chat with id = " + j + " not found");
            return null;
        }
        y52 y52VarH = p62VarZ.c.h();
        try {
            of3Var.accept(y52VarH);
            U(j, new p62(j, new o62(y52VarH)));
            ((luf) this.w.get()).a(new k1d(j));
            return h0(j, z);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    public final i22 h0(long j, boolean z) {
        vo8 vo8VarJ;
        i22 i22VarB = B(j);
        p62 p62VarZ = z(j);
        if (p62VarZ == null) {
            throw new ChatNotFoundException(us8.i(j, "chat is null for #"));
        }
        if (i22VarB == null || z) {
            return g(p62VarZ, null);
        }
        o62 o62Var = p62VarZ.c;
        long j2 = o62Var.j;
        o62 o62Var2 = i22VarB.b;
        boolean z2 = true;
        boolean z3 = j2 == o62Var2.j;
        boolean z4 = o62Var.L == o62Var2.L;
        boolean z5 = o62Var.j0 == o62Var2.j0;
        if (!z3 || !z4 || !z5) {
            return g(p62VarZ, null);
        }
        boolean zE = i22VarB.E();
        nj4 nj4Var = this.x;
        xm8 xm8Var = i22VarB.c;
        i22 i22VarB2 = (zE && xm8Var == null && (vo8VarJ = ((to8) this.s.get()).j(j, o62Var.j)) != null) ? ((p72) nj4Var.get()).b(p62VarZ, vo8VarJ) : null;
        if (i22VarB2 == null) {
            i22VarB2 = ((p72) nj4Var.get()).a(j, ((j2b) this.n).a.s(), p62VarZ.c, xm8Var, i22VarB.o, i22VarB.X);
            i22VarB2.l0((di3) this.r.get());
        }
        i22 i22Var = i22VarB2;
        f0(null, new a52(this, j, i22Var, z2));
        return i22Var;
    }

    public final i22 i(long j, m62 m62Var) {
        return h(j, false, new zx1(5, m62Var));
    }

    public final void i0(long j, long j2) {
        udd.p("t52", "updateChatLastSearchClickTime: chatId=%d, chatSearchClickTime=%d", Long.valueOf(j), Long.valueOf(j2));
        p62 p62VarZ = z(j);
        if (p62VarZ != null) {
            if (p62VarZ.c.Y < j2 || j2 == 0) {
                h(j, false, new f00(j2, 5));
            }
        }
    }

    public final void j(long j, m62 m62Var) {
        udd.q("t52", "changeDialogStatus, contactId = " + j + ", status = " + m62Var);
        i22 i22VarE = E(j);
        if (i22VarE != null) {
            long j2 = i22VarE.a;
            i(j2, m62Var);
            this.m.c(new mw2(Collections.singletonList(Long.valueOf(j2)), true));
        }
    }

    public final void j0(long j, o62 o62Var, long j2) {
        udd.p("t52", "updateChatWriteTime: chatId=%d, chatWriteTime=%d", Long.valueOf(j), Long.valueOf(j2));
        if (o62Var == null || o62Var.Z >= j2) {
            return;
        }
        h(j, false, new f00(j2, 9));
    }

    public final void k(long j, long j2, j4a j4aVar) {
        udd.p("t52", "Change draft: %d, draft = %s draftUpdateTime = %d", Long.valueOf(j), j4aVar, Long.valueOf(j2));
        i22 i22VarH = h(j, false, new b52(this, j4aVar, j2, 0));
        t97 t97Var = this.C;
        if (t97Var.getValue() != null) {
            ((b92) ((v72) t97Var.getValue())).k(j, i22VarH);
        }
        this.m.c(new mw2(Collections.singletonList(Long.valueOf(j)), true));
    }

    public final i22 k0(final long j, final vo8 vo8Var, final boolean z) {
        if (vo8Var != null && vo8Var.n()) {
            return B(j);
        }
        udd.q("t52", "updateLastMessage: chatId = " + j + ", messageDb = " + vo8Var + ", force = " + z);
        return h(j, true, new of3() { // from class: i52
            @Override // defpackage.of3
            public final void accept(Object obj) {
                y52 y52Var = (y52) obj;
                t52 t52Var = this.a;
                t52Var.getClass();
                vo8 vo8Var2 = vo8Var;
                if (vo8Var2 == null) {
                    y52Var.j = 0L;
                } else {
                    vo8 vo8VarQ = ((to8) t52Var.s.get()).q(y52Var.j);
                    if (z || vo8VarQ == null || vo8Var2.o > vo8VarQ.o) {
                        t52.l0(y52Var, vo8Var2);
                    }
                }
                t52Var.m.c(new mw2(Collections.singletonList(Long.valueOf(j)), true));
            }
        });
    }

    public final void l(long j, i22 i22Var) {
        StringBuilder sb = new StringBuilder("changeMuteUntil, chatId = ");
        long j2 = i22Var.a;
        sb.append(j2);
        sb.append(", dontDisturbUntil = ");
        sb.append(j);
        udd.q("t52", sb.toString());
        h(j2, false, new f00(j, 2));
        t97 t97Var = this.C;
        if (t97Var.getValue() != null) {
            v72 v72Var = (v72) t97Var.getValue();
            long j3 = i22Var.b.a;
            b92 b92Var = (b92) v72Var;
            qod qodVar = b92Var.L0;
            if (qodVar != null) {
                qodVar.cancel((CancellationException) null);
            }
            u82 u82Var = new u82(b92Var, null);
            b92Var.L0 = xs7.E(b92Var.Z, b92Var.Y, null, u82Var, 2);
        }
        this.m.c(new mw2(Collections.singletonList(Long.valueOf(j2)), false));
    }

    public final void m0(String str, long j, long j2, long j3) {
        udd.p("t52", "updateLastPushMessage %d", Long.valueOf(j));
        i22 i22VarY = y(j);
        if (i22VarY == null) {
            udd.R("t52", null, "updateLastPushMessage: chat not found! %d", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
            return;
        }
        z42 z42Var = new z42(j2, str, j3);
        long j4 = i22VarY.a;
        h(j4, true, z42Var);
        this.m.c(new mw2(Collections.singletonList(Long.valueOf(j4)), true));
    }

    public final i22 n(i22 i22Var) {
        if (i22Var == null) {
            return null;
        }
        if (i22Var.c == null) {
            o62 o62Var = i22Var.b;
            if (o62Var.j != 0) {
                p62 p62VarX = X(i22Var.a);
                vo8 vo8VarQ = ((to8) this.s.get()).q(o62Var.j);
                if (vo8VarQ == null) {
                    return i22Var;
                }
                udd.T("t52", "checkChat! lastMessage is null but chat.data.getLastMessageId() not 0", new Object[0]);
                ((r4a) ((g15) this.o.get())).c(new HandledException("check.chat.error"), false);
                U(p62VarX.b, p62VarX);
                return g(p62VarX, vo8VarQ);
            }
        }
        return i22Var;
    }

    public final void n0(int i, long j) {
        udd.q("t52", "updateNewMessages, chatId = " + j + ", count = " + i);
        h(j, false, new hc0(i, 3, this));
        this.m.c(new mw2(Collections.singletonList(Long.valueOf(j)), false));
    }

    public final void o(long j, long j2) {
        udd.p("t52", "clearChatInternal: id=%d, time=%d", Long.valueOf(j), Long.valueOf(j2));
        i22 i22VarB = B(j);
        if (i22VarB != null) {
            eha ehaVar = (eha) this.v.get();
            long j3 = i22VarB.b.a;
            ehaVar.getClass();
            eha.a(j3);
        }
        I(j).setValue(null);
        h(j, false, new f00(1 + j2, 7));
        r(j, j2);
        h(j, false, new f00(j2, 6));
        l89 l89Var = new l89(j, 0L, j2, md4.REGULAR);
        tt0 tt0Var = this.m;
        tt0Var.c(l89Var);
        tt0Var.c(new mw2(Collections.singletonList(Long.valueOf(j)), false));
    }

    public final void o0(long j) {
        udd.p("t52", "updatePinMessage: chatId = %d", Long.valueOf(j));
        h0(j, true);
    }

    public final void p(long j) {
        udd.p("t52", "clearDraft, chatId = %d", Long.valueOf(j));
        i22 i22VarB = B(j);
        if (i22VarB == null) {
            udd.R("t52", null, "clearDraft: chat is null", Arrays.copyOf(new Object[0], 0));
        } else {
            k(j, i22VarB.b.g0, null);
        }
    }

    public final i22 p0(long j, final long j2, final long j3, final int i, final boolean z) {
        udd.p("t52", "updateReadMark: chatId=%d, userId=%d, mark=%d, newMessages=%d, notifySelfReadMarkChangedListener=%b", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Integer.valueOf(i), Boolean.valueOf(z));
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        i22 i22VarH = h(j, false, new of3() { // from class: o52
            @Override // defpackage.of3
            public final void accept(Object obj) {
                y52 y52Var = (y52) obj;
                t52 t52Var = this.a;
                t52Var.getClass();
                Map mapD = y52Var.d();
                long j4 = j2;
                Long l = (Long) mapD.get(Long.valueOf(j4));
                if (l == null) {
                    return;
                }
                long jLongValue = l.longValue();
                long j5 = j3;
                boolean z2 = false;
                boolean z3 = jLongValue != j5;
                if (z3) {
                    mapD.put(Long.valueOf(j4), Long.valueOf(j5));
                }
                int i2 = i;
                if (i2 >= 0) {
                    y52Var.m = i2;
                }
                if (z && z3 && j4 == t52Var.J()) {
                    z2 = true;
                }
                atomicBoolean.set(z2);
            }
        });
        if (atomicBoolean.get()) {
            nj4 nj4Var = this.B;
            if (nj4Var.get() != null) {
                ((kq9) nj4Var.get()).e(j, j3);
            }
        }
        return i22VarH;
    }

    public final int r(long j, long j2) {
        udd.p("t52", "clearMessagesInChat id=%d, time=%d", Long.valueOf(j), Long.valueOf(j2));
        to8 to8Var = (to8) this.s.get();
        to8Var.getClass();
        int iD = to8Var.d(j, j2, md4.REGULAR);
        u(j, null, j2);
        v(j);
        return iD;
    }

    public final void s() {
        if (this.i && !this.f.isEmpty()) {
            for (i22 i22Var : this.f.values()) {
                i22Var.y0 = null;
                i22Var.z0 = null;
                i22Var.B0 = null;
                i22Var.A0.set(null);
            }
            this.m.c(new mw2(Collections.emptyList(), true));
        }
    }

    public final void u(long j, y52 y52Var, long j2) {
        if (j2 == Long.MAX_VALUE) {
            j2--;
        }
        vo8 vo8VarR = ((to8) this.s.get()).r(j, 1 + j2);
        udd.p("t52", "findAndUpdateFirstMessage, chatId = %d, time = %s, message = %s", Long.valueOf(j), ez3.T(Long.valueOf(j2)), vo8VarR);
        if (y52Var == null) {
            h(j, false, new f00(vo8VarR != null ? vo8VarR.b : 0L, 4));
        } else {
            y52Var.x = vo8VarR != null ? vo8VarR.b : 0L;
        }
    }

    public final void v(long j) {
        to8 to8Var = (to8) this.s.get();
        to8Var.getClass();
        k0(j, to8Var.p(j, md4.REGULAR), true);
    }

    public final ArrayList w(ak0 ak0Var) {
        j2b j2bVar = (j2b) this.n;
        return C(L, false, new qh0(j2bVar.a.s(), j2bVar.b.u(), ak0Var));
    }

    public final dhd x(long j) {
        i22 i22Var = (i22) this.f.get(Long.valueOf(j));
        if (i22Var != null) {
            return dhd.g(i22Var);
        }
        return new o73(new mv9(2, new f52(this, j, 0)), f()).m(this.y);
    }

    public final i22 y(long j) {
        ConcurrentHashMap concurrentHashMap = this.g;
        i22 i22Var = (i22) concurrentHashMap.get(Long.valueOf(j));
        if (i22Var != null) {
            return i22Var;
        }
        e();
        return (i22) concurrentHashMap.get(Long.valueOf(j));
    }

    public final p62 z(long j) {
        p62 p62Var = (p62) this.d.get(Long.valueOf(j));
        return (p62Var != null || this.i) ? p62Var : X(j);
    }
}
