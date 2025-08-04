package defpackage;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class gj {
    public static final /* synthetic */ k77[] p = {new hc9(gj.class, "warmupJob", "getWarmupJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, gj.class, "updateJob", "getUpdateJob()Lkotlinx/coroutines/Job;"), new hc9(gj.class, "animojiSetsUpdateJob", "getAnimojiSetsUpdateJob()Lkotlinx/coroutines/Job;")};
    public final pk a;
    public final bec b;
    public final f03 c;
    public final pae d;
    public final rj e;
    public final r7e g;
    public final r7e h;
    public final r7e i;
    public final ContextScope j;
    public final String f = gj.class.getName();
    public final e3 k = hwf.t();
    public final e3 l = hwf.t();
    public final e3 m = hwf.t();
    public final ConcurrentHashMap n = new ConcurrentHashMap();
    public final CopyOnWriteArrayList o = new CopyOnWriteArrayList();

    public gj(pk pkVar, bec becVar, f03 f03Var, pae paeVar, rj rjVar, g15 g15Var) {
        this.a = pkVar;
        this.b = becVar;
        this.c = f03Var;
        this.d = paeVar;
        this.e = rjVar;
        final int i = 0;
        this.g = new r7e(new s16(this) { // from class: qi
            public final /* synthetic */ gj b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return ((OneMeRoomDatabase) this.b.b.m()).t();
                    case 1:
                        return ((OneMeRoomDatabase) this.b.b.m()).u();
                    default:
                        return ((OneMeRoomDatabase) this.b.b.m()).K();
                }
            }
        });
        final int i2 = 1;
        this.h = new r7e(new s16(this) { // from class: qi
            public final /* synthetic */ gj b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return ((OneMeRoomDatabase) this.b.b.m()).t();
                    case 1:
                        return ((OneMeRoomDatabase) this.b.b.m()).u();
                    default:
                        return ((OneMeRoomDatabase) this.b.b.m()).K();
                }
            }
        });
        final int i3 = 2;
        this.i = new r7e(new s16(this) { // from class: qi
            public final /* synthetic */ gj b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return ((OneMeRoomDatabase) this.b.b.m()).t();
                    case 1:
                        return ((OneMeRoomDatabase) this.b.b.m()).u();
                    default:
                        return ((OneMeRoomDatabase) this.b.b.m()).K();
                }
            }
        });
        this.j = n1g.a(((n3a) paeVar).b().plus(new qj(g15Var)));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.gj r10, java.util.Map r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj.a(gj, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(defpackage.gj r10, defpackage.vt r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj.b(gj, vt, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0294 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x025f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(defpackage.gj r18, java.util.List r19, java.util.Map r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj.c(gj, java.util.List, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static ph l(ii iiVar) {
        return new ph(iiVar.a, iiVar.c, iiVar.d, iiVar.e, iiVar.g);
    }

    public final void d() {
        ((lqc) this.c).k("user.reactionsLastSync", 0L);
        wh whVarH = h();
        aec aecVar = whVarH.a;
        aecVar.b();
        th thVar = whVarH.c;
        yz5 yz5VarF = thVar.f();
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
                thVar.u(yz5VarF);
                oj ojVar = (oj) this.h.getValue();
                aec aecVar2 = ojVar.a;
                aecVar2.b();
                th thVar2 = ojVar.c;
                yz5 yz5VarF2 = thVar2.f();
                try {
                    aecVar2.c();
                    try {
                        yz5VarF2.n();
                        aecVar2.r();
                        thVar2.u(yz5VarF2);
                        xzb xzbVar = (xzb) this.i.getValue();
                        aec aecVar3 = xzbVar.a;
                        aecVar3.b();
                        yv8 yv8Var = xzbVar.c;
                        yz5 yz5VarF3 = yv8Var.f();
                        try {
                            aecVar3.c();
                            try {
                                yz5VarF3.n();
                                aecVar3.r();
                            } finally {
                                aecVar3.l();
                            }
                        } finally {
                            yv8Var.u(yz5VarF3);
                        }
                    } finally {
                        aecVar2.l();
                    }
                } catch (Throwable th) {
                    thVar2.u(yz5VarF2);
                    throw th;
                }
            } finally {
                aecVar.l();
            }
        } catch (Throwable th2) {
            thVar.u(yz5VarF);
            throw th2;
        }
    }

    public final Object e(zb9 zb9Var, Continuation continuation) {
        Object objU;
        boolean zI = zb9Var.i();
        jue jueVar = jue.a;
        return (!zI && (objU = xs7.U(((n3a) this.d).a(), new wi(this, zb9Var, null), continuation)) == pu3.a) ? objU : jueVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(defpackage.wzb r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.xi
            if (r0 == 0) goto L13
            r0 = r12
            xi r0 = (defpackage.xi) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            xi r0 = new xi
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            jue r3 = defpackage.jue.a
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r5) goto L2c
            defpackage.wx3.H(r12)
            goto L78
        L2c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L34:
            wzb r11 = r0.X
            gj r10 = r0.o
            defpackage.wx3.H(r12)
            goto L57
        L3c:
            defpackage.wx3.H(r12)
            java.util.concurrent.CopyOnWriteArrayList r12 = r10.o
            r12.clear()
            wh r12 = r10.h()
            java.util.List r2 = r11.c
            r0.o = r10
            r0.X = r11
            r0.w0 = r4
            java.lang.Object r12 = r12.a(r2, r0)
            if (r12 != r1) goto L57
            return r1
        L57:
            java.util.List r12 = (java.util.List) r12
            boolean r2 = r12.isEmpty()
            r4 = 0
            if (r2 == 0) goto L79
            java.util.List r11 = r11.c
            java.util.concurrent.CopyOnWriteArrayList r12 = r10.o
            r12.addAll(r11)
            zb9 r11 = defpackage.lp.V(r11)
            r0.o = r4
            r0.X = r4
            r0.w0 = r5
            java.lang.Object r10 = r10.e(r11, r0)
            if (r10 != r1) goto L78
            return r1
        L78:
            return r3
        L79:
            java.util.List r0 = r11.c
            int r0 = r0.size()
            r1 = 0
        L80:
            if (r1 >= r0) goto Lbf
            java.util.List r2 = r11.c
            java.lang.Object r2 = r2.get(r1)
            java.lang.Number r2 = (java.lang.Number) r2
            long r5 = r2.longValue()
            java.util.concurrent.CopyOnWriteArrayList r2 = r10.o
            java.lang.Long r7 = new java.lang.Long
            r7.<init>(r5)
            r2.add(r7)
            java.util.Iterator r2 = r12.iterator()
        L9c:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto Lb0
            java.lang.Object r7 = r2.next()
            r8 = r7
            ii r8 = (defpackage.ii) r8
            long r8 = r8.a
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 != 0) goto L9c
            goto Lb1
        Lb0:
            r7 = r4
        Lb1:
            ii r7 = (defpackage.ii) r7
            if (r7 == 0) goto Lbc
            ph r2 = l(r7)
            r10.j(r2)
        Lbc:
            int r1 = r1 + 1
            goto L80
        Lbf:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj.f(wzb, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ph g(String str) {
        Object next;
        if (str.length() == 0) {
            return null;
        }
        Iterator it = this.n.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ph phVar = (ph) ((mc9) next).getValue();
            if (hhd.f(phVar != null ? phVar.b : null, str)) {
                break;
            }
        }
        mc9 mc9Var = (mc9) next;
        if (mc9Var != null) {
            return (ph) mc9Var.getValue();
        }
        return null;
    }

    public final wh h() {
        return (wh) this.g.getValue();
    }

    public final mc9 i(long j) {
        return (mc9) this.n.computeIfAbsent(Long.valueOf(j), new di(1, new o8(9)));
    }

    public final void j(ph phVar) {
        Object value;
        mc9 mc9VarI = i(phVar.a);
        do {
            value = mc9VarI.getValue();
        } while (!mc9VarI.b(value, phVar));
    }

    public final void k() {
        ru3 ru3Var = ru3.b;
        cj cjVar = new cj(this, null);
        ContextScope contextScope = this.j;
        qod qodVarE = xs7.E(contextScope, null, ru3Var, cjVar, 1);
        k77[] k77VarArr = p;
        this.l.o1(this, k77VarArr[1], qodVarE);
        if (this.e.a()) {
            qod qodVarE2 = xs7.E(contextScope, null, ru3Var, new bj(this, null), 1);
            this.m.o1(this, k77VarArr[2], qodVarE2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m(java.util.List r21, defpackage.wzb r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj.m(java.util.List, wzb, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
