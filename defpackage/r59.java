package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r59 implements pp7 {
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final ku3 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final tc9 w0 = uc9.a();
    public final bs x0 = new bs(0);
    public final dn7 y0;

    public r59(t97 t97Var, t97 t97Var2, ku3 ku3Var, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7) {
        this.a = ku3Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.o = t97Var4;
        this.X = t97Var5;
        this.Y = t97Var6;
        this.Z = t97Var7;
        this.y0 = new dn7(t97Var);
        ((yk9) t97Var7.getValue()).c.d = new e59(this, null);
    }

    public static void e(ym8 ym8Var, zb9 zb9Var, zb9 zb9Var2, int i, boolean z) {
        ym8 ym8Var2;
        zb9Var.a(ym8Var.o);
        zy zyVar = ym8Var.w0;
        if (!zyVar.isEmpty()) {
            Iterator<E> it = zyVar.iterator();
            while (it.hasNext()) {
                fy fyVar = (fy) it.next();
                e00 e00Var = fyVar.a;
                int i2 = e00Var == null ? -1 : f59.$EnumSwitchMapping$0[e00Var.ordinal()];
                if (i2 == 1) {
                    gr3 gr3Var = (gr3) fyVar;
                    Long l = gr3Var.X;
                    if (l != null) {
                        zb9Var.a(l.longValue());
                    }
                    List<Long> list = gr3Var.Y;
                    if (list != null) {
                        for (Long l2 : list) {
                            if (l2 != null) {
                                zb9Var.a(l2.longValue());
                            }
                        }
                    }
                } else if (i2 == 2) {
                    List list2 = ((oz0) fyVar).x0;
                    if (list2 != null) {
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            zb9Var.a(((Long) it2.next()).longValue());
                        }
                    }
                } else if (i2 == 3) {
                    zb9Var.a(((yf3) fyVar).X);
                }
            }
        }
        rq8 rq8Var = ym8Var.x0;
        if (rq8Var == null || (ym8Var2 = rq8Var.c) == null || i <= 0) {
            return;
        }
        if (z) {
            e(ym8Var2, zb9Var2, zb9Var2, i - 1, true);
        } else {
            e(ym8Var2, zb9Var, zb9Var2, i - 1, true);
        }
    }

    public static void f(vo8 vo8Var, zb9 zb9Var, zb9 zb9Var2, int i, boolean z) {
        List list;
        q00 q00Var;
        zb9Var.a(vo8Var.Y);
        jj7 jj7Var = vo8Var.D0;
        if (jj7Var != null) {
            int iV = jj7Var.v();
            for (int i2 = 0; i2 < iV; i2++) {
                o10 o10VarU = jj7Var.u(i2);
                if (o10VarU != null) {
                    j10 j10Var = o10VarU.a;
                    int i3 = j10Var == null ? -1 : f59.$EnumSwitchMapping$1[j10Var.ordinal()];
                    if (i3 == 1) {
                        t00 t00Var = o10VarU.c;
                        if (t00Var != null) {
                            zb9Var.a(t00Var.b);
                            Iterator it = t00Var.c.iterator();
                            while (it.hasNext()) {
                                zb9Var.a(((Number) it.next()).longValue());
                            }
                        }
                    } else if (i3 == 2) {
                        o00 o00Var = o10VarU.i;
                        if (o00Var != null && (list = o00Var.f) != null) {
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                zb9Var.a(((Number) it2.next()).longValue());
                            }
                        }
                    } else if (i3 == 3 && (q00Var = o10VarU.k) != null) {
                        zb9Var.a(q00Var.b);
                    }
                }
            }
        }
        vo8 vo8Var2 = vo8Var.G0;
        if (vo8Var2 != null && i > 0) {
            if (z) {
                f(vo8Var2, zb9Var2, zb9Var2, i - 1, true);
            } else {
                f(vo8Var2, zb9Var, zb9Var2, i - 1, true);
            }
        }
    }

    @Override // defpackage.pp7
    public final void a() {
    }

    public final List b(zb9 zb9Var) {
        boolean zI = i();
        hw4 hw4Var = hw4.a;
        if (zI && !zb9Var.i()) {
            zb9 zb9Var2 = new zb9((Object) null);
            long[] jArr = zb9Var.b;
            long[] jArr2 = zb9Var.a;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr2[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8;
                        int i3 = 8 - ((~(i - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j) < 128) {
                                long j2 = jArr[(i << 3) + i4];
                                if (!((Boolean) this.y0.invoke(Long.valueOf(j2))).booleanValue()) {
                                    zb9Var2.a(j2);
                                }
                                i2 = 8;
                            }
                            j >>= i2;
                        }
                        if (i3 != i2) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
            zb9Var.m(zb9Var2);
            if (i() && !zb9Var.i()) {
                return lp.U(zb9Var);
            }
        }
        return hw4Var;
    }

    public final void c(zb9 zb9Var, j22 j22Var, zb9 zb9Var2) {
        boolean z = j22Var.b1 == 2;
        Iterator it = j22Var.o.keySet().iterator();
        while (it.hasNext()) {
            long jLongValue = ((Long) it.next()).longValue();
            if (z) {
                zb9Var.a(jLongValue);
            } else {
                zb9Var2.a(jLongValue);
            }
        }
        Map map = j22Var.Q0;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Long l = (Long) entry.getKey();
                ga gaVar = (ga) entry.getValue();
                zb9Var2.a(l.longValue());
                zb9Var2.a(gaVar.c);
            }
        }
        ym8 ym8Var = j22Var.x0;
        if (ym8Var != null) {
            e(ym8Var, zb9Var, zb9Var2, 5, false);
        }
        ym8 ym8Var2 = j22Var.L0;
        if (ym8Var2 != null) {
            e(ym8Var2, zb9Var, zb9Var2, 5, false);
        }
        zb9Var2.a(j22Var.c);
    }

    public final zb9 d(List list, zb9 zb9Var) {
        zb9 zb9Var2 = new zb9(list.size());
        if (list.isEmpty()) {
            return zb9Var2;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c(zb9Var2, (j22) it.next(), zb9Var);
        }
        return zb9Var2;
    }

    public final void g(List list, zb9 zb9Var, zb9 zb9Var2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e((ym8) it.next(), zb9Var, zb9Var2, 5, false);
        }
    }

    public final yk9 h() {
        return (yk9) this.Z.getValue();
    }

    public final boolean i() {
        return !(((h3d) ((f3d) ((ad3) this.Y.getValue()).d.getValue())).h == 1);
    }

    public final Object j(long j, List list, Continuation continuation) {
        return n1g.f(new j59(list, this, j, null), continuation);
    }

    public final void k(j22 j22Var) throws Throwable {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "MissedContactsController", "requestForChat: chat=" + j22Var, null);
        }
        zb9 zb9Var = new zb9((Object) null);
        zb9 zb9VarD = d(Collections.singletonList(j22Var), zb9Var);
        h().c(zb9Var);
        if (zb9VarD.i()) {
            return;
        }
        List listB = b(zb9VarD);
        if (listB.isEmpty()) {
            return;
        }
        xs7.M(bw4.a, new k59(this, listB, null));
    }

    public final Object l(f92 f92Var, long j, Continuation continuation) {
        Object objJ;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.X;
            j22 j22Var = f92Var.o;
            fn6Var.d(tn7Var, "MissedContactsController", "requestForChatHistory: response=" + (j22Var != null ? new Long(j22Var.a) : null), null);
        }
        zb9 zb9Var = new zb9((Object) null);
        zb9 zb9Var2 = new zb9((Object) null);
        g(f92Var.c, zb9Var, zb9Var2);
        j22 j22Var2 = f92Var.o;
        if (j22Var2 != null) {
            c(zb9Var, j22Var2, zb9Var2);
        }
        h().c(zb9Var2);
        List listB = b(zb9Var);
        boolean zIsEmpty = listB.isEmpty();
        jue jueVar = jue.a;
        return (!zIsEmpty && (objJ = j(j, listB, continuation)) == pu3.a) ? objJ : jueVar;
    }

    public final void m(n92 n92Var) throws Throwable {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "MissedContactsController", "requestForChatInfo: response=" + n92Var, null);
        }
        zb9 zb9Var = new zb9((Object) null);
        zb9 zb9VarD = d(n92Var.c, zb9Var);
        j22 j22Var = n92Var.o;
        if (j22Var != null) {
            c(zb9VarD, j22Var, zb9Var);
        }
        h().c(zb9Var);
        if (zb9VarD.i()) {
            return;
        }
        List listB = b(zb9VarD);
        if (listB.isEmpty()) {
            return;
        }
        xs7.M(bw4.a, new l59(this, listB, null));
    }

    public final void n(List list) throws Throwable {
        if (list == null || list.isEmpty()) {
            return;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "MissedContactsController", "requestForChats: chats=".concat(o23.c0(list, null, null, null, null, 63)), null);
        }
        zb9 zb9Var = new zb9((Object) null);
        zb9 zb9VarD = d(list, zb9Var);
        h().c(zb9Var);
        if (zb9VarD.i()) {
            return;
        }
        List listB = b(zb9VarD);
        if (listB.isEmpty()) {
            return;
        }
        xs7.M(bw4.a, new m59(this, listB, null));
    }

    public final Object o(i22 i22Var, Continuation continuation) {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "MissedContactsController", "requestForChat: chat=" + i22Var, null);
        }
        zb9 zb9Var = new zb9((Object) null);
        zb9 zb9Var2 = new zb9((Object) null);
        boolean zJ = i22Var.J();
        Iterator it = i22Var.b.e.keySet().iterator();
        while (it.hasNext()) {
            long jLongValue = ((Long) it.next()).longValue();
            if (zJ) {
                zb9Var2.a(jLongValue);
            } else {
                zb9Var.a(jLongValue);
            }
        }
        Map map = i22Var.b.R;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Long l = (Long) entry.getKey();
                x52 x52Var = (x52) entry.getValue();
                zb9Var.a(l.longValue());
                zb9Var.a(x52Var.c);
            }
        }
        xm8 xm8Var = i22Var.c;
        if (xm8Var != null) {
            f(xm8Var.a, zb9Var2, zb9Var, 5, false);
        }
        xm8 xm8Var2 = i22Var.X;
        if (xm8Var2 != null) {
            f(xm8Var2.a, zb9Var2, zb9Var, 5, false);
        }
        zb9Var.a(i22Var.b.d);
        h().c(zb9Var);
        boolean zI = zb9Var2.i();
        jue jueVar = jue.a;
        if (zI) {
            return jueVar;
        }
        List listB = b(zb9Var2);
        if (listB.isEmpty()) {
            return jueVar;
        }
        int i = zp4.o;
        Object objJ = j(mt0.P(10, eq4.SECONDS), listB, continuation);
        return objJ == pu3.a ? objJ : jueVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object p(defpackage.jo7 r8, long r9, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof defpackage.n59
            if (r0 == 0) goto L13
            r0 = r11
            n59 r0 = (defpackage.n59) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            n59 r0 = new n59
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            zb9 r7 = r0.X
            r59 r8 = r0.o
            defpackage.wx3.H(r11)
            r2 = r7
            r7 = r8
            goto Lb4
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            defpackage.wx3.H(r11)
            java.lang.String r11 = "requestForLogin"
            java.lang.String r2 = "MissedContactsController"
            defpackage.udd.q(r2, r11)
            java.util.ArrayList r11 = r8.c()
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 10
            int r4 = defpackage.q23.H(r11, r4)
            r2.<init>(r4)
            java.util.Iterator r11 = r11.iterator()
        L53:
            boolean r4 = r11.hasNext()
            if (r4 == 0) goto L6a
            java.lang.Object r4 = r11.next()
            uj3 r4 = (defpackage.uj3) r4
            long r4 = r4.a
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r4)
            r2.add(r6)
            goto L53
        L6a:
            zb9 r11 = defpackage.lp.V(r2)
            zb9 r2 = new zb9
            r4 = 0
            r2.<init>(r4)
            java.util.List r4 = r8.o
            zb9 r4 = r7.d(r4, r2)
            java.util.Map r5 = r8.y0
            java.util.Collection r5 = r5.values()
            java.util.Iterator r5 = r5.iterator()
        L84:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L94
            java.lang.Object r6 = r5.next()
            java.util.List r6 = (java.util.List) r6
            r7.g(r6, r4, r2)
            goto L84
        L94:
            r4.m(r11)
            uj3 r8 = r8.c
            if (r8 == 0) goto La0
            long r5 = r8.a
            r4.l(r5)
        La0:
            r2.m(r11)
            java.util.List r8 = r7.b(r4)
            r0.o = r7
            r0.X = r2
            r0.w0 = r3
            java.lang.Object r8 = r7.j(r9, r8, r0)
            if (r8 != r1) goto Lb4
            return r1
        Lb4:
            yk9 r7 = r7.h()
            r7.c(r2)
            jue r7 = defpackage.jue.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r59.p(jo7, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void q(cm9 cm9Var) throws Throwable {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "MissedContactsController", "requestForNotifMessage: response=" + cm9Var, null);
        }
        zb9 zb9Var = new zb9((Object) null);
        zb9 zb9Var2 = new zb9((Object) null);
        e(cm9Var.X, zb9Var, zb9Var2, 5, false);
        j22 j22Var = cm9Var.o;
        if (j22Var != null) {
            c(zb9Var, j22Var, zb9Var2);
        }
        h().c(zb9Var2);
        if (zb9Var.i()) {
            return;
        }
        List listB = b(zb9Var);
        if (listB.isEmpty()) {
            return;
        }
        xs7.M(bw4.a, new o59(this, listB, null));
    }

    public final void r(tm9 tm9Var) {
        long j = tm9Var.o;
        zb9 zb9Var = tq7.a;
        zb9 zb9Var2 = new zb9(1);
        zb9Var2.b[zb9Var2.e(j)] = j;
        List listB = b(zb9Var2);
        if (listB.isEmpty()) {
            return;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "MissedContactsController", "requestForTyping: id=#" + o23.V(listB), null);
        }
        h().d(listB);
    }

    public final Object s(long j, long j2, Continuation continuation) {
        Object objJ;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "MissedContactsController", us8.i(j, "requestForUser: id=#"), null);
        }
        zb9 zb9Var = tq7.a;
        zb9 zb9Var2 = new zb9(1);
        zb9Var2.b[zb9Var2.e(j)] = j;
        List listB = b(zb9Var2);
        boolean zIsEmpty = listB.isEmpty();
        jue jueVar = jue.a;
        return (!zIsEmpty && (objJ = j(j2, listB, continuation)) == pu3.a) ? objJ : jueVar;
    }

    public final Object t(zb9 zb9Var, long j, Continuation continuation) {
        List listB = b(zb9Var);
        boolean zIsEmpty = listB.isEmpty();
        jue jueVar = jue.a;
        if (zIsEmpty) {
            return jueVar;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "MissedContactsController", wn6.i("requestForUsers: ids=[", o23.c0(listB, null, null, null, null, 63), "]"), null);
        }
        Object objJ = j(j, listB, continuation);
        return objJ == pu3.a ? objJ : jueVar;
    }

    public final void u(s2f s2fVar) {
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "MissedContactsController", "requestForVideoConference: videoConference=" + s2fVar, null);
        }
        uj3 uj3Var = s2fVar.a;
        if (uj3Var != null) {
            h().b(uj3Var.a);
        }
    }
}
