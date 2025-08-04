package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class aw2 implements bv2, tr2, s52, pp7 {
    public static final /* synthetic */ int Y = 0;
    public final t97 X;
    public final pae a;
    public final kv2 b;
    public final t97 c;
    public final t97 o;

    public aw2(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, pae paeVar) {
        this.a = paeVar;
        kv2 kv2Var = new kv2();
        kv2Var.a = kv2.class.getName();
        kv2Var.b = t97Var;
        kv2Var.c = t97Var3;
        kv2Var.o = t97Var4;
        kv2Var.X = new r7e(new dv2(paeVar, 0));
        kv2Var.Y = new ConcurrentHashMap();
        kv2Var.Z = new ConcurrentHashMap();
        this.b = kv2Var;
        this.c = t97Var4;
        this.o = t97Var2;
        this.X = t97Var3;
        xs7.E(n1g.a(((n3a) paeVar).b()), null, null, new pv2(t97Var3, this, null), 3);
    }

    public static dyc i(es esVar, or2 or2Var) {
        if (or2Var instanceof mr2) {
            return myc.M(esVar, new hd1(27));
        }
        if (or2Var instanceof nr2) {
            return esVar;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // defpackage.pp7
    public final void a() {
        kv2 kv2Var = this.b;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) kv2Var.Y;
        Iterator it = concurrentHashMap.values().iterator();
        while (it.hasNext()) {
            ((mc9) it.next()).setValue(null);
        }
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) kv2Var.Z;
        Iterator it2 = concurrentHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((mc9) it2.next()).setValue(null);
        }
        concurrentHashMap.clear();
        concurrentHashMap2.clear();
    }

    @Override // defpackage.s52
    public final void b(List list) {
        this.b.b(list);
    }

    @Override // defpackage.s52
    public final void c(List list) {
        this.b.c(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(long r8, java.util.List r10, boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof defpackage.qv2
            if (r0 == 0) goto L13
            r0 = r12
            qv2 r0 = (defpackage.qv2) r0
            int r1 = r0.y0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y0 = r1
            goto L18
        L13:
            qv2 r0 = new qv2
            r0.<init>(r7, r12)
        L18:
            java.lang.Object r12 = r0.w0
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.y0
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            boolean r11 = r0.Z
            long r8 = r0.Y
            java.util.List r10 = r0.X
            aw2 r7 = r0.o
            defpackage.wx3.H(r12)
        L2e:
            r1 = r8
            r5 = r10
            r6 = r11
            goto L4e
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            defpackage.wx3.H(r12)
            r0.o = r7
            r0.X = r10
            r0.Y = r8
            r0.Z = r11
            r0.y0 = r3
            java.lang.Object r12 = r7.d(r8, r0)
            if (r12 != r1) goto L2e
            return r1
        L4e:
            i22 r12 = (defpackage.i22) r12
            t52 r7 = r7.l()
            o62 r8 = r12.b
            long r3 = r8.a
            r7.getClass()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "addChatUsers, chatId = "
            r8.<init>(r9)
            r8.append(r1)
            java.lang.String r9 = ", ids = "
            r8.append(r9)
            r8.append(r5)
            java.lang.String r8 = r8.toString()
            java.lang.String r9 = "t52"
            defpackage.udd.q(r9, r8)
            r7.d(r1, r5)
            nj4 r7 = r7.p
            java.lang.Object r7 = r7.get()
            pk r7 = (defpackage.pk) r7
            r0 = r7
            gy9 r0 = (defpackage.gy9) r0
            r0.d(r1, r3, r5, r6)
            jue r7 = defpackage.jue.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw2.e(long, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final i22 f(long j, u16 u16Var) {
        return l().h(j, false, new xp(1, u16Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Comparable g(kotlin.coroutines.Continuation r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.rv2
            if (r0 == 0) goto L13
            r0 = r6
            rv2 r0 = (defpackage.rv2) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            rv2 r0 = new rv2
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.wx3.H(r6)
            goto L5e
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            defpackage.wx3.H(r6)
            t52 r6 = r5.l()
            r6.getClass()
            e52 r2 = new e52
            r4 = 1
            r2.<init>(r6, r4)
            r4 = 0
            java.lang.Object r6 = r6.e0(r4, r2)
            i22 r6 = (defpackage.i22) r6
            if (r6 != 0) goto L60
            pae r6 = r5.a
            n3a r6 = (defpackage.n3a) r6
            ju3 r6 = r6.b()
            sv2 r2 = new sv2
            r2.<init>(r5, r4)
            r0.Y = r3
            java.lang.Object r6 = defpackage.xs7.U(r6, r2, r0)
            if (r6 != r1) goto L5e
            return r1
        L5e:
            i22 r6 = (defpackage.i22) r6
        L60:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw2.g(kotlin.coroutines.Continuation):java.lang.Comparable");
    }

    public final dyc h(dyc dycVar, or2 or2Var) {
        if (or2Var instanceof mr2) {
            return dycVar;
        }
        if (!(or2Var instanceof nr2)) {
            throw new NoWhenBranchMatchedException();
        }
        nr2 nr2Var = (nr2) or2Var;
        final Set set = nr2Var.a;
        final Set set2 = nr2Var.b;
        final Map map = nr2Var.e;
        final Set set3 = nr2Var.c;
        final Set set4 = nr2Var.d;
        return myc.L(dycVar, new u16() { // from class: mv2
            /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
            @Override // defpackage.u16
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invoke(java.lang.Object r6) {
                /*
                    r5 = this;
                    i22 r6 = (defpackage.i22) r6
                    o62 r0 = r6.b
                    long r1 = r0.a
                    java.lang.Long r1 = java.lang.Long.valueOf(r1)
                    java.util.Set r2 = r2
                    boolean r1 = r2.contains(r1)
                    aw2 r2 = r5.a
                    java.util.Map r3 = r4
                    if (r1 != 0) goto L26
                    t97 r1 = r2.o
                    java.lang.Object r1 = r1.getValue()
                    eq2 r1 = (defpackage.eq2) r1
                    java.util.Set r4 = r3
                    boolean r1 = r1.a(r4, r3, r6)
                    if (r1 == 0) goto L47
                L26:
                    long r0 = r0.a
                    java.lang.Long r0 = java.lang.Long.valueOf(r0)
                    java.util.Set r1 = r5
                    boolean r0 = r1.contains(r0)
                    if (r0 != 0) goto L47
                    t97 r0 = r2.o
                    java.lang.Object r0 = r0.getValue()
                    eq2 r0 = (defpackage.eq2) r0
                    java.util.Set r5 = r6
                    boolean r5 = r0.a(r5, r3, r6)
                    if (r5 == 0) goto L45
                    goto L47
                L45:
                    r5 = 1
                    goto L48
                L47:
                    r5 = 0
                L48:
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.mv2.invoke(java.lang.Object):java.lang.Object");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Comparable j(long r5, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof defpackage.tv2
            if (r0 == 0) goto L13
            r0 = r7
            tv2 r0 = (defpackage.tv2) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            tv2 r0 = new tv2
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            long r5 = r0.X
            aw2 r4 = r0.o
            defpackage.wx3.H(r7)     // Catch: java.lang.Throwable -> L2b
            goto L4d
        L2b:
            r7 = move-exception
            goto L50
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            defpackage.wx3.H(r7)
            t52 r7 = r4.l()     // Catch: java.lang.Throwable -> L2b
            dhd r7 = r7.x(r5)     // Catch: java.lang.Throwable -> L2b
            r0.o = r4     // Catch: java.lang.Throwable -> L2b
            r0.X = r5     // Catch: java.lang.Throwable -> L2b
            r0.w0 = r3     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r7 = defpackage.e07.d(r7, r0)     // Catch: java.lang.Throwable -> L2b
            if (r7 != r1) goto L4d
            return r1
        L4d:
            i22 r7 = (defpackage.i22) r7     // Catch: java.lang.Throwable -> L2b
            goto L6a
        L50:
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "failed to fetch chat for #"
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            defpackage.udd.s(r4, r5, r7)
            r7 = 0
        L6a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw2.j(long, kotlin.coroutines.Continuation):java.lang.Comparable");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(long r6, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof defpackage.uv2
            if (r0 == 0) goto L13
            r0 = r8
            uv2 r0 = (defpackage.uv2) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            uv2 r0 = new uv2
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.wx3.H(r8)
            goto L64
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            long r6 = r0.X
            aw2 r5 = r0.o
            defpackage.wx3.H(r8)
            goto L52
        L3a:
            defpackage.wx3.H(r8)
            t52 r8 = r5.l()
            v63 r8 = r8.f()
            r0.o = r5
            r0.X = r6
            r0.w0 = r4
            java.lang.Object r8 = defpackage.e07.c(r8, r0)
            if (r8 != r1) goto L52
            return r1
        L52:
            nv2 r8 = new nv2
            r2 = 1
            r8.<init>(r5, r6, r2)
            r5 = 0
            r0.o = r5
            r0.w0 = r3
            java.lang.Object r8 = defpackage.udd.M(r8, r0)
            if (r8 != r1) goto L64
            return r1
        L64:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw2.k(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final t52 l() {
        return (t52) this.X.getValue();
    }

    public final t0c m(long j) {
        kv2 kv2Var = this.b;
        return new t0c((mc9) ((ConcurrentHashMap) kv2Var.Y).computeIfAbsent(Long.valueOf(j), new di(5, new ev2(kv2Var, j, 0))));
    }

    public final t0c n(long j) {
        kv2 kv2Var = this.b;
        return new t0c((mc9) ((ConcurrentHashMap) kv2Var.Z).computeIfAbsent(Long.valueOf(j), new di(6, new ev2(kv2Var, j, 1))));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(defpackage.zb9 r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.wv2
            if (r0 == 0) goto L13
            r0 = r6
            wv2 r0 = (defpackage.wv2) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            wv2 r0 = new wv2
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.wx3.H(r6)
            goto L42
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            defpackage.wx3.H(r6)
            x2 r6 = new x2
            r2 = 26
            r6.<init>(r4, r2, r5)
            r0.Y = r3
            java.lang.Object r6 = defpackage.udd.M(r6, r0)
            if (r6 != r1) goto L42
            return r1
        L42:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw2.o(zb9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object p(java.util.Set r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.vv2
            if (r0 == 0) goto L13
            r0 = r6
            vv2 r0 = (defpackage.vv2) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            vv2 r0 = new vv2
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.wx3.H(r6)
            goto L42
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            defpackage.wx3.H(r6)
            x2 r6 = new x2
            r2 = 25
            r6.<init>(r4, r2, r5)
            r0.Y = r3
            java.lang.Object r6 = defpackage.udd.M(r6, r0)
            if (r6 != r1) goto L42
            return r1
        L42:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw2.p(java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final i22 q(long j) {
        return l().E(j);
    }

    public final Object r(or2 or2Var) {
        if (!(or2Var instanceof mr2)) {
            if (or2Var instanceof nr2) {
                return hw4.a;
            }
            throw new NoWhenBranchMatchedException();
        }
        List listD = l().D(t52.J);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (((i22) obj).K()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List s(or2 or2Var, long j, Long l, int i) {
        dyc dycVarH = h(i(new es(2, l().D(or2Var.a())), or2Var), or2Var);
        Iterator it = dycVarH.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            Object next = it.next();
            if (i2 < 0) {
                p23.G();
                throw null;
            }
            i22 i22Var = (i22) next;
            if (j >= i22Var.n()) {
                if (l == null) {
                    break;
                }
                if (i22Var.a != l.longValue()) {
                    break;
                }
            }
            i2++;
        }
        if (i2 == -1) {
            return hw4.a;
        }
        return myc.U(dycVarH).subList(i2, Math.min(i != Integer.MAX_VALUE ? i + i2 + 1 : Integer.MAX_VALUE, myc.J(dycVarH)));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object t(long r5, java.util.Set r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof defpackage.xv2
            if (r0 == 0) goto L13
            r0 = r8
            xv2 r0 = (defpackage.xv2) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            xv2 r0 = new xv2
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.util.Set r7 = r0.X
            aw2 r4 = r0.o
            defpackage.wx3.H(r8)
            goto L43
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            defpackage.wx3.H(r8)
            r0.o = r4
            r0.X = r7
            r0.w0 = r3
            java.lang.Object r8 = r4.d(r5, r0)
            if (r8 != r1) goto L43
            return r1
        L43:
            i22 r8 = (defpackage.i22) r8
            t52 r4 = r4.l()
            o62 r5 = r8.b
            r4.getClass()
            b62 r4 = defpackage.t52.H(r5, r7)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw2.t(long, java.util.Set, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object u(long r6, kotlin.coroutines.Continuation r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof defpackage.yv2
            if (r0 == 0) goto L13
            r0 = r8
            yv2 r0 = (defpackage.yv2) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            yv2 r0 = new yv2
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.wx3.H(r8)
            goto L4f
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            defpackage.wx3.H(r8)
            pae r8 = r5.a
            n3a r8 = (defpackage.n3a) r8
            ju3 r8 = r8.b()
            nv2 r2 = new nv2
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.Y = r3
            c07 r5 = new c07
            r6 = 0
            r5.<init>(r2, r6)
            java.lang.Object r8 = defpackage.xs7.U(r8, r5, r0)
            if (r8 != r1) goto L4f
            return r1
        L4f:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw2.u(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object v(long r5, java.util.Set r7, int r8, kotlin.coroutines.Continuation r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof defpackage.zv2
            if (r0 == 0) goto L13
            r0 = r9
            zv2 r0 = (defpackage.zv2) r0
            int r1 = r0.y0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y0 = r1
            goto L18
        L13:
            zv2 r0 = new zv2
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r9 = r0.w0
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.y0
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            int r8 = r0.Z
            long r5 = r0.Y
            java.util.Set r7 = r0.X
            aw2 r4 = r0.o
            defpackage.wx3.H(r9)
            goto L4b
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            defpackage.wx3.H(r9)
            r0.o = r4
            r0.X = r7
            r0.Y = r5
            r0.Z = r8
            r0.y0 = r3
            java.lang.Object r9 = r4.t(r5, r7, r0)
            if (r9 != r1) goto L4b
            return r1
        L4b:
            b62 r9 = (defpackage.b62) r9
            t52 r0 = r4.l()
            ph0 r1 = new ph0
            r1.<init>(r9, r8, r4, r7)
            r4 = 0
            r0.h(r5, r4, r1)
            jue r4 = defpackage.jue.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw2.v(long, java.util.Set, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
