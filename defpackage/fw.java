package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.internal.ContextScope;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class fw implements ax8, ta3 {
    public static final /* synthetic */ k77[] F;
    public final grd A;
    public final t0c B;
    public final grd C;
    public final mv4 D;
    public final ea6 E;
    public final long a;
    public final pae b;
    public final kh6 c;
    public final ew8 d;
    public final t97 e;
    public final t97 f;
    public final ku3 g;
    public final d3a h;
    public final pg6 i;
    public final yt j;
    public final o8c k;
    public final ua3 l;
    public final int m;
    public final int n;
    public final String o;
    public final t97 p;
    public final t97 q;
    public final t97 r;
    public final h37 s;
    public final hu3 t;
    public final ContextScope u;
    public final ContextScope v;
    public final ew w;
    public final t97 x;
    public final grd y;
    public final ou z;

    static {
        hc9 hc9Var = new hc9(fw.class, "historyBounds", "getHistoryBounds()Lru/ok/tamtam/loader/HistoryBounds;");
        m7c.a.getClass();
        F = new k77[]{hc9Var};
    }

    public fw(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, long j, pae paeVar, kh6 kh6Var, ew8 ew8Var, r7e r7eVar, r7e r7eVar2, ku3 ku3Var, d3a d3aVar, pg6 pg6Var, yt ytVar, o8c o8cVar, ua3 ua3Var, int i, int i2) {
        int i3 = 0;
        this.a = j;
        this.b = paeVar;
        this.c = kh6Var;
        this.d = ew8Var;
        this.e = r7eVar;
        this.f = r7eVar2;
        this.g = ku3Var;
        this.h = d3aVar;
        this.i = pg6Var;
        this.j = ytVar;
        this.k = o8cVar;
        this.l = ua3Var;
        this.m = i;
        this.n = i2;
        String str = fw.class.getName() + "#" + j;
        this.o = str;
        this.p = t97Var;
        this.q = t97Var2;
        this.r = t97Var3;
        h37 h37VarA = lp.a();
        this.s = h37VarA;
        n3a n3aVar = (n3a) paeVar;
        hu3 hu3VarPlus = n3aVar.a().plus(h37VarA).plus(new qj(this));
        this.t = hu3VarPlus;
        ContextScope contextScopeA = n1g.a(hu3VarPlus.plus(n3aVar.a().limitedParallelism(1, str)).plus(new h37(h37VarA)));
        this.u = contextScopeA;
        this.v = n1g.a(hu3VarPlus.plus(n3aVar.b()).plus(new h37(h37VarA)));
        this.w = new ew(new r7e(new c6(9, this)), i3, this);
        this.x = t97Var4;
        grd grdVarA = hrd.a(0L);
        this.y = grdVarA;
        ou ouVar = new ou(this);
        this.z = ouVar;
        grd grdVarA2 = hrd.a(tw8.o);
        this.A = grdVarA2;
        this.B = new t0c(grdVarA2);
        grd grdVarA3 = hrd.a(qu.a);
        this.C = grdVarA3;
        this.D = new mv4(3, this);
        this.E = new ea6(2, this);
        ez3.N(new djc(new cw(grdVarA3, null, this)), contextScopeA);
        ez3.N(new ck5(ez3.z(new v11(ouVar, grdVarA, new qv(this, null), 4)), new rv(this, null), 5), n1g.a(hu3VarPlus));
        s0c s0cVar = ew8Var.e;
        uv uvVar = new uv(s0cVar, i3);
        int i4 = zp4.o;
        eq4 eq4Var = eq4.MILLISECONDS;
        ez3.N(new ck5(ez3.Q(new djc(new yv(new q02(new yj5(mt0.P(15, eq4Var), uvVar, null), bw4.a, -2, 1, 0), null)), vx3.M(new uv(s0cVar, 1), mt0.P(1000, eq4Var)), new uv(s0cVar, 2)), new zv(2, this, fw.class, "handleEvent", "handleEvent(Lone/me/messages/list/loader/events/MessageEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 0), 5), contextScopeA);
        ua3Var.a(ua3.c | ua3.d, this);
        kh6Var.c("initialized @" + System.identityHashCode(this));
    }

    public static void A(ArrayList arrayList, rg6 rg6Var, rg6 rg6Var2) {
        int iNextIndex;
        if (rg6Var == null || rg6Var2 == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            iNextIndex = -1;
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            rg6 rg6Var3 = (rg6) it.next();
            if (!(rg6Var3 instanceof qg6) && rg6Var3.getA() == rg6Var.getA()) {
                break;
            } else {
                i++;
            }
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            rg6 rg6Var4 = (rg6) listIterator.previous();
            if (!(rg6Var4 instanceof qg6) && rg6Var4.getA() == rg6Var2.getA()) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (i < 0 || iNextIndex < 0 || i > iNextIndex) {
            return;
        }
        while (true) {
            if (arrayList.get(iNextIndex) instanceof qg6) {
                arrayList.remove(iNextIndex);
            }
            if (iNextIndex == i) {
                return;
            } else {
                iNextIndex--;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(defpackage.fw r11, defpackage.o8c r12, long r13, kotlin.coroutines.Continuation r15) {
        /*
            boolean r0 = r15 instanceof defpackage.fv
            if (r0 == 0) goto L14
            r0 = r15
            fv r0 = (defpackage.fv) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.Y = r1
        L12:
            r10 = r0
            goto L1a
        L14:
            fv r0 = new fv
            r0.<init>(r11, r15)
            goto L12
        L1a:
            java.lang.Object r15 = r10.o
            pu3 r0 = defpackage.pu3.a
            int r1 = r10.Y
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            defpackage.wx3.H(r15)
            goto Lcb
        L2a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L32:
            defpackage.wx3.H(r15)
            java.util.List r15 = r11.l(r13)
            boolean r1 = r15 instanceof java.util.Collection
            r3 = -1
            if (r1 == 0) goto L46
            boolean r1 = r15.isEmpty()
            if (r1 == 0) goto L46
            goto L8d
        L46:
            java.util.Iterator r1 = r15.iterator()
        L4a:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L8d
            java.lang.Object r5 = r1.next()
            rg6 r5 = (defpackage.rg6) r5
            boolean r5 = r5 instanceof defpackage.qg6
            r5 = r5 ^ r2
            if (r5 == 0) goto L4a
            java.lang.Object r1 = defpackage.o23.V(r15)
            boolean r1 = r1 instanceof defpackage.qg6
            if (r1 == 0) goto L86
            boolean r13 = r11.q(r15, r13, r2)
            if (r13 == 0) goto L86
            java.lang.Object r13 = r15.get(r2)
            rg6 r13 = (defpackage.rg6) r13
            long r13 = r13.getC()
            og6 r15 = r11.k()
            yx2 r15 = r15.f(r13)
            if (r15 == 0) goto L81
            long r3 = r15.b()
        L81:
            int r15 = r11.m
        L83:
            r6 = r3
            r4 = r15
            goto L90
        L86:
            java.lang.Integer r0 = new java.lang.Integer
            r11 = 0
            r0.<init>(r11)
            goto Ld6
        L8d:
            int r15 = r11.n
            goto L83
        L90:
            kh6 r11 = r11.c
            if (r11 == 0) goto Lbd
            java.lang.String r15 = defpackage.kh6.b(r13)
            java.lang.String r1 = defpackage.kh6.b(r6)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "loadDataBackwardRemote time: "
            r3.<init>(r5)
            r3.append(r15)
            java.lang.String r15 = ", count: "
            r3.append(r15)
            r3.append(r4)
            java.lang.String r15 = ", limit: "
            r3.append(r15)
            r3.append(r1)
            java.lang.String r15 = r3.toString()
            r11.c(r15)
        Lbd:
            r10.Y = r2
            r5 = 0
            r8 = -1
            r1 = r12
            r2 = r13
            java.lang.Object r15 = r1.a(r2, r4, r5, r6, r8, r10)
            if (r15 != r0) goto Lcb
            goto Ld6
        Lcb:
            java.lang.Number r15 = (java.lang.Number) r15
            int r11 = r15.intValue()
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r11)
        Ld6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.b(fw, o8c, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.fw r11, defpackage.o8c r12, long r13, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.c(fw, o8c, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(defpackage.fw r9, long r10, kotlin.coroutines.Continuation r12) {
        /*
            r9.getClass()
            boolean r0 = r12 instanceof defpackage.ov
            if (r0 == 0) goto L17
            r0 = r12
            ov r0 = (defpackage.ov) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L17
            int r1 = r1 - r2
            r0.w0 = r1
        L15:
            r6 = r0
            goto L1d
        L17:
            ov r0 = new ov
            r0.<init>(r9, r12)
            goto L15
        L1d:
            java.lang.Object r12 = r6.Y
            pu3 r0 = defpackage.pu3.a
            int r1 = r6.w0
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L45
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L32
            fw r9 = r6.o
            defpackage.wx3.H(r12)
            goto Lac
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            long r9 = r6.X
            fw r11 = r6.o
            defpackage.wx3.H(r12)
            r7 = r9
            r9 = r11
            r10 = r7
            goto L94
        L45:
            defpackage.wx3.H(r12)
            kh6 r12 = r9.c
            if (r12 == 0) goto L61
            java.lang.String r1 = defpackage.kh6.b(r10)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "loadPrev: "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r12.c(r1)
        L61:
            r9.B()
            og6 r12 = r9.k()
            java.util.List r12 = r12.i()
            boolean r12 = r12.isEmpty()
            r12 = r12 ^ r3
            if (r12 == 0) goto La1
            java.util.List r12 = r9.l(r10)
            rg6 r12 = defpackage.mt0.l(r12)
            if (r12 == 0) goto L81
            long r10 = r12.getC()
        L81:
            r6.o = r9
            r6.X = r10
            r6.w0 = r3
            yt r2 = r9.j
            mv4 r5 = r9.D
            r1 = r9
            r3 = r10
            java.lang.Object r12 = r1.t(r2, r3, r5, r6)
            if (r12 != r0) goto L94
            goto Lbb
        L94:
            kotlinx.coroutines.internal.ContextScope r12 = r9.v
            pv r0 = new pv
            r1 = 0
            r0.<init>(r9, r10, r1)
            r10 = 3
            defpackage.xs7.E(r12, r1, r1, r0, r10)
            goto Lac
        La1:
            r6.o = r9
            r6.w0 = r2
            java.lang.Object r10 = r9.v(r10, r6)
            if (r10 != r0) goto Lac
            goto Lbb
        Lac:
            kh6 r10 = r9.c
            if (r10 == 0) goto Lb9
            ou r9 = r9.z
            java.util.List r9 = r9.getValue()
            defpackage.pa2.y(r10, r9)
        Lb9:
            jue r0 = defpackage.jue.a
        Lbb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.d(fw, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void e(fw fwVar, ArrayList arrayList) {
        fwVar.getClass();
        for (int iA = p23.A(arrayList); -1 < iA; iA--) {
            if (iA > 0 && (arrayList.get(iA) instanceof qg6) && (arrayList.get(iA - 1) instanceof qg6)) {
                arrayList.remove(iA);
            }
        }
    }

    public static final void f(fw fwVar, ArrayList arrayList) {
        boolean z;
        long jG = fwVar.k().g();
        fwVar.k().getClass();
        if (jG == -1 || arrayList.isEmpty()) {
            z = false;
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                rg6 rg6Var = (rg6) it.next();
                if (!(rg6Var instanceof qg6) && rg6Var.getA() == jG) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        rg6 rg6Var2 = (rg6) o23.V(arrayList);
        kh6 kh6Var = fwVar.c;
        if (kh6Var != null) {
            kh6Var.c("UpdateFirstGap: firstItemId=" + jG + ", isFirstGap=" + (rg6Var2 instanceof qg6) + ", hasFirstBound=" + z);
        }
        if (z && (rg6Var2 instanceof qg6)) {
            arrayList.remove(0);
        } else {
            if (z || (rg6Var2 instanceof qg6)) {
                return;
            }
            arrayList.add(0, new qg6());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void g(defpackage.fw r7, java.util.ArrayList r8) {
        /*
            og6 r0 = r7.k()
            long r0 = r0.h()
            og6 r2 = r7.k()
            r2.getClass()
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L3c
            int r2 = r8.size()
            java.util.ListIterator r2 = r8.listIterator(r2)
        L1d:
            boolean r3 = r2.hasPrevious()
            if (r3 == 0) goto L37
            java.lang.Object r3 = r2.previous()
            r4 = r3
            rg6 r4 = (defpackage.rg6) r4
            boolean r5 = r4 instanceof defpackage.qg6
            if (r5 != 0) goto L1d
            long r4 = r4.getA()
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L1d
            goto L38
        L37:
            r3 = 0
        L38:
            if (r3 == 0) goto L3c
            r2 = 1
            goto L3d
        L3c:
            r2 = 0
        L3d:
            java.lang.Object r3 = defpackage.o23.e0(r8)
            rg6 r3 = (defpackage.rg6) r3
            kh6 r7 = r7.c
            if (r7 == 0) goto L6a
            boolean r4 = r3 instanceof defpackage.qg6
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "UpdateLastGap: lastItemId="
            r5.<init>(r6)
            r5.append(r0)
            java.lang.String r0 = ", isLastGap="
            r5.append(r0)
            r5.append(r4)
            java.lang.String r0 = ", hasLastBound="
            r5.append(r0)
            r5.append(r2)
            java.lang.String r0 = r5.toString()
            r7.c(r0)
        L6a:
            if (r2 == 0) goto L74
            boolean r7 = r3 instanceof defpackage.qg6
            if (r7 == 0) goto L74
            r8.remove(r3)
            goto L86
        L74:
            if (r2 != 0) goto L86
            boolean r7 = r3 instanceof defpackage.qg6
            if (r7 != 0) goto L86
            int r7 = r8.size()
            qg6 r0 = new qg6
            r0.<init>()
            r8.add(r7, r0)
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.g(fw, java.util.ArrayList):void");
    }

    public static void z(long j, long j2, ArrayList arrayList) {
        Object obj;
        Object next;
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            rg6 rg6Var = (rg6) next;
            if (!(rg6Var instanceof qg6) && rg6Var.getC() >= j) {
                break;
            }
        }
        rg6 rg6Var2 = (rg6) next;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object objPrevious = listIterator.previous();
            rg6 rg6Var3 = (rg6) objPrevious;
            if (!(rg6Var3 instanceof qg6) && rg6Var3.getC() <= j2) {
                obj = objPrevious;
                break;
            }
        }
        A(arrayList, rg6Var2, (rg6) obj);
    }

    public final boolean B() {
        List value;
        ArrayList arrayList;
        og6 og6VarK = k();
        og6 og6VarK2 = this.i.k();
        og6VarK2.getClass();
        og6.a.getClass();
        this.w.o1(this, F[0], new ng6(og6VarK2));
        ou ouVar = this.z;
        fw fwVar = ouVar.b;
        do {
            value = ouVar.getValue();
            arrayList = new ArrayList(value);
            e(fwVar, arrayList);
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!(((rg6) it.next()) instanceof qg6)) {
                        f(fwVar, arrayList);
                        g(fwVar, arrayList);
                        break;
                    }
                }
            }
        } while (!ouVar.b(value, arrayList));
        boolean z = !gt0.s(og6VarK, k());
        kh6 kh6Var = this.c;
        if (kh6Var != null && z) {
            pa2.z(kh6Var, k());
        }
        return z;
    }

    @Override // defpackage.ta3
    public final void a() {
        xs7.E(this.u, null, null, new dw(this, null), 3);
    }

    public final void h() {
        ew8 ew8Var = this.d;
        ew8Var.a.f(ew8Var);
        this.s.cancel((CancellationException) null);
        Set set = (Set) this.l.a.get(Integer.valueOf(ua3.c | ua3.d));
        if (set != null) {
            set.remove(this);
        }
        kh6 kh6Var = this.c;
        if (kh6Var != null) {
            kh6Var.c("cleared @" + System.identityHashCode(this));
        }
    }

    public final long i() {
        return ((Number) this.y.getValue()).longValue();
    }

    public final long j() {
        Long l;
        Iterator it = ((tw8) this.A.getValue()).a.iterator();
        if (it.hasNext()) {
            Long lValueOf = Long.valueOf(((MessageModel) it.next()).c);
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((MessageModel) it.next()).c);
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        if (l != null) {
            return l.longValue();
        }
        return Long.MAX_VALUE;
    }

    public final og6 k() {
        return (og6) this.w.T0(this, F[0]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c4, code lost:
    
        r1 = r1.subList(r12, r3 + 1);
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007c A[PHI: r7
  0x007c: PHI (r7v16 int) = (r7v1 int), (r7v20 int) binds: [B:30:0x0076, B:32:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List l(long r24) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.l(long):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m(defpackage.kp8 r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.m(kp8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0134 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x016e -> B:59:0x0172). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n(defpackage.pp8 r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.n(pp8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void o(long j, List list, boolean z, boolean z2) {
        List value;
        ArrayList arrayList;
        o62 o62Var;
        List value2;
        ArrayList arrayList2;
        List listI = k().i();
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(Long.valueOf(((rg6) obj).getA()))) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (swb.k(((rg6) next).getC(), listI)) {
                arrayList4.add(next);
            }
        }
        List listM0 = o23.m0(arrayList4, k().c());
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        int size = listM0.size();
        for (int i = 0; i < size; i++) {
            rg6 rg6Var = (rg6) listM0.get(i);
            arrayList6.add(rg6Var);
            if (i == p23.A(listM0) || !hhd.f(swb.m(rg6Var.getC(), listI), swb.m(((rg6) listM0.get(i + 1)).getC(), listI))) {
                arrayList5.add(arrayList6);
                arrayList6 = new ArrayList();
            }
        }
        ArrayList arrayList7 = new ArrayList();
        Iterator it2 = arrayList5.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (!((List) next2).isEmpty()) {
                arrayList7.add(next2);
            }
        }
        boolean zIsEmpty = arrayList7.isEmpty();
        ou ouVar = this.z;
        if (zIsEmpty) {
            List value3 = ouVar.getValue();
            if (!(value3 instanceof Collection) || !value3.isEmpty()) {
                Iterator it3 = value3.iterator();
                while (it3.hasNext()) {
                    if (!(((rg6) it3.next()) instanceof qg6)) {
                        return;
                    }
                }
            }
            i22 i22Var = (i22) ((aw2) ((bv2) this.p.getValue())).m(this.a).a.getValue();
            if (i22Var == null || (o62Var = i22Var.b) == null || o62Var.j != 0) {
                return;
            }
            do {
                value2 = ouVar.getValue();
                arrayList2 = new ArrayList(value2);
                arrayList2.clear();
                fw fwVar = ouVar.b;
                e(fwVar, arrayList2);
                if (!arrayList2.isEmpty()) {
                    Iterator it4 = arrayList2.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        if (!(((rg6) it4.next()) instanceof qg6)) {
                            f(fwVar, arrayList2);
                            g(fwVar, arrayList2);
                            break;
                        }
                    }
                }
            } while (!ouVar.b(value2, arrayList2));
            return;
        }
        Iterator it5 = arrayList7.iterator();
        while (it5.hasNext()) {
            List list2 = (List) it5.next();
            list2.add(0, new qg6());
            list2.add(list2.size(), new qg6());
        }
        fw fwVar2 = ouVar.b;
        do {
            value = ouVar.getValue();
            arrayList = new ArrayList(value);
            Iterator it6 = arrayList7.iterator();
            while (it6.hasNext()) {
                List list3 = (List) it6.next();
                p(arrayList, list3);
                A(arrayList, mt0.l(list3), mt0.v(list3));
            }
            List list4 = (List) o23.V(arrayList7);
            if (z && (!arrayList.isEmpty())) {
                rg6 rg6VarV = mt0.v(list4);
                long c = rg6VarV != null ? rg6VarV.getC() : -1L;
                if (c >= 0) {
                    yx2 yx2VarM = swb.m(c, listI);
                    yx2 yx2VarM2 = swb.m(j, listI);
                    if (yx2VarM != null && yx2VarM.equals(yx2VarM2)) {
                        z(j, c, arrayList);
                    }
                }
            }
            List list5 = (List) o23.e0(arrayList7);
            if (z2 && (!arrayList.isEmpty())) {
                rg6 rg6VarL = mt0.l(list5);
                long c2 = rg6VarL != null ? rg6VarL.getC() : -1L;
                if (c2 >= 0) {
                    yx2 yx2VarM3 = swb.m(c2, listI);
                    yx2 yx2VarM4 = swb.m(j, listI);
                    if (yx2VarM3 != null && yx2VarM3.equals(yx2VarM4)) {
                        z(c2, j, arrayList);
                    }
                }
            }
            e(fwVar2, arrayList);
            if (!arrayList.isEmpty()) {
                Iterator it7 = arrayList.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        break;
                    }
                    if (!(((rg6) it7.next()) instanceof qg6)) {
                        f(fwVar2, arrayList);
                        g(fwVar2, arrayList);
                        break;
                    }
                }
            }
        } while (!ouVar.b(value, arrayList));
    }

    public final void p(ArrayList arrayList, List list) {
        int iIndexOf;
        int iIndexOf2;
        boolean z = o23.X(list) instanceof qg6;
        boolean z2 = o23.f0(list) instanceof qg6;
        zb9 zb9VarA = tq7.a();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            rg6 rg6Var = (rg6) it.next();
            if (!(rg6Var instanceof qg6)) {
                zb9VarA.a(rg6Var.getA());
            }
        }
        List listU = myc.U(myc.M(myc.M(new es(2, list), new o8(11)), new nu(zb9VarA, 1)));
        if (listU.isEmpty()) {
            return;
        }
        if (!arrayList.isEmpty()) {
            Comparator comparatorE = k().e();
            int iA = p23.A(arrayList);
            Iterator it2 = new nv7(listU).iterator();
            while (true) {
                ListIterator listIterator = ((zcc) it2).b;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                rg6 rg6Var2 = (rg6) listIterator.previous();
                while (iA > 0) {
                    rg6 rg6Var3 = (rg6) arrayList.get(iA);
                    boolean z3 = rg6Var3 instanceof qg6;
                    boolean z4 = comparatorE.compare(Long.valueOf(rg6Var3.getC()), Long.valueOf(rg6Var2.getC())) > 0;
                    if (!z3 && !z4) {
                        break;
                    } else {
                        iA--;
                    }
                }
                if (iA < p23.A(arrayList)) {
                    int i = iA + 1;
                    if (arrayList.get(i) instanceof qg6) {
                        iA = i;
                    }
                }
                arrayList.add(iA + 1, rg6Var2);
            }
        } else {
            arrayList.addAll(listU);
        }
        if (z && (iIndexOf2 = arrayList.indexOf(o23.V(listU))) > 0) {
            int i2 = iIndexOf2 - 1;
            if (!(arrayList.get(i2) instanceof qg6)) {
                arrayList.add(i2, new qg6());
            }
        }
        if (!z2 || (iIndexOf = arrayList.indexOf(o23.e0(listU))) <= 0) {
            return;
        }
        if (iIndexOf == p23.A(arrayList) ? o23.e0(arrayList) instanceof qg6 : arrayList.get(iIndexOf + 1) instanceof qg6) {
            return;
        }
        arrayList.add(iIndexOf + 1, new qg6());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean q(java.util.List r7, long r8, boolean r10) {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
            if (r10 == 0) goto L45
            boolean r10 = r7.isEmpty()
            if (r10 == 0) goto Ld
        La:
            r10 = r1
            goto L84
        Ld:
            java.util.Iterator r7 = r7.iterator()
            r10 = r1
        L12:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r2 = r7.next()
            rg6 r2 = (defpackage.rg6) r2
            boolean r3 = r2 instanceof defpackage.qg6
            if (r3 != 0) goto L12
            og6 r3 = r6.k()
            java.util.Comparator r3 = r3.e()
            long r4 = r2.getC()
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            java.lang.Long r4 = java.lang.Long.valueOf(r8)
            int r2 = r3.compare(r2, r4)
            if (r2 > 0) goto L12
            int r10 = r10 + 1
            if (r10 < 0) goto L41
            goto L12
        L41:
            defpackage.p23.F()
            throw r0
        L45:
            boolean r10 = r7.isEmpty()
            if (r10 == 0) goto L4c
            goto La
        L4c:
            java.util.Iterator r7 = r7.iterator()
            r10 = r1
        L51:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L84
            java.lang.Object r2 = r7.next()
            rg6 r2 = (defpackage.rg6) r2
            boolean r3 = r2 instanceof defpackage.qg6
            if (r3 != 0) goto L51
            og6 r3 = r6.k()
            java.util.Comparator r3 = r3.e()
            long r4 = r2.getC()
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            java.lang.Long r4 = java.lang.Long.valueOf(r8)
            int r2 = r3.compare(r2, r4)
            if (r2 < 0) goto L51
            int r10 = r10 + 1
            if (r10 < 0) goto L80
            goto L51
        L80:
            defpackage.p23.F()
            throw r0
        L84:
            int r7 = r6.m
            if (r10 >= r7) goto L8d
            int r6 = r6.n
            if (r10 == r6) goto L8d
            r1 = 1
        L8d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.q(java.util.List, long, boolean):boolean");
    }

    public final void r(long j) {
        if (j == i()) {
            return;
        }
        kh6 kh6Var = this.c;
        if (kh6Var != null) {
            kh6Var.c("load around " + j);
        }
        this.C.m(null, new ru(j));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00df A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object s(long r20, kotlin.coroutines.Continuation r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.s(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object t(defpackage.yt r17, long r18, defpackage.pu r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.t(yt, long, pu, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ec A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object u(defpackage.yt r17, long r18, defpackage.pu r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.u(yt, long, pu, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object v(long r13, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.v(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void w() {
        Object value;
        Object obj;
        su suVar = new su(j(), false);
        grd grdVar = this.C;
        do {
            value = grdVar.getValue();
            uu uuVar = (uu) value;
            obj = uuVar instanceof ru ? (ru) uuVar : null;
            if (obj == null) {
                obj = suVar;
            }
        } while (!grdVar.b(value, obj));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object x(long r10, kotlin.coroutines.Continuation r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.mv
            if (r0 == 0) goto L14
            r0 = r12
            mv r0 = (defpackage.mv) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.w0 = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            mv r0 = new mv
            r0.<init>(r9, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.Y
            pu3 r0 = defpackage.pu3.a
            int r1 = r6.w0
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L42
            if (r1 == r3) goto L37
            if (r1 != r2) goto L2f
            fw r9 = r6.o
            defpackage.wx3.H(r12)
            goto Lb0
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            long r9 = r6.X
            fw r11 = r6.o
            defpackage.wx3.H(r12)
            r7 = r9
            r9 = r11
            r10 = r7
            goto L98
        L42:
            defpackage.wx3.H(r12)
            kh6 r12 = r9.c
            if (r12 == 0) goto L5e
            java.lang.String r1 = defpackage.kh6.b(r10)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "loadNext: "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r12.c(r1)
        L5e:
            r9.B()
            og6 r1 = r9.k()
            java.util.List r1 = r1.i()
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r3
            if (r1 == 0) goto La5
            if (r12 == 0) goto L77
            java.lang.String r1 = "loadNext: Chunks not empty, started loading from datasources"
            r12.c(r1)
        L77:
            java.util.List r12 = r9.l(r10)
            rg6 r12 = defpackage.mt0.v(r12)
            if (r12 == 0) goto L85
            long r10 = r12.getC()
        L85:
            r6.o = r9
            r6.X = r10
            r6.w0 = r3
            yt r2 = r9.j
            ea6 r5 = r9.E
            r1 = r9
            r3 = r10
            java.lang.Object r12 = r1.u(r2, r3, r5, r6)
            if (r12 != r0) goto L98
            return r0
        L98:
            kotlinx.coroutines.internal.ContextScope r12 = r9.v
            nv r0 = new nv
            r1 = 0
            r0.<init>(r9, r10, r1)
            r10 = 3
            defpackage.xs7.E(r12, r1, r1, r0, r10)
            goto Lb0
        La5:
            r6.o = r9
            r6.w0 = r2
            java.lang.Object r10 = r9.v(r10, r6)
            if (r10 != r0) goto Lb0
            return r0
        Lb0:
            kh6 r10 = r9.c
            if (r10 == 0) goto Lbd
            ou r9 = r9.z
            java.util.List r9 = r9.getValue()
            defpackage.pa2.y(r10, r9)
        Lbd:
            jue r9 = defpackage.jue.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw.x(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void y() {
        Long lValueOf;
        Object value;
        Object obj;
        Iterator it = ((tw8) this.A.getValue()).a.iterator();
        if (it.hasNext()) {
            lValueOf = Long.valueOf(((MessageModel) it.next()).c);
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((MessageModel) it.next()).c);
                if (lValueOf.compareTo(lValueOf2) > 0) {
                    lValueOf = lValueOf2;
                }
            }
        } else {
            lValueOf = null;
        }
        tu tuVar = new tu(lValueOf != null ? lValueOf.longValue() : Long.MAX_VALUE, false);
        grd grdVar = this.C;
        do {
            value = grdVar.getValue();
            uu uuVar = (uu) value;
            obj = uuVar instanceof ru ? (ru) uuVar : null;
            if (obj == null) {
                obj = tuVar;
            }
        } while (!grdVar.b(value, obj));
    }
}
