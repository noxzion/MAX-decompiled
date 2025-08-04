package defpackage;

import java.util.List;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class eeb implements i5b {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;

    public eeb(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
    }

    public static void c(List list, tf3 tf3Var, mge mgeVar, String str, boolean z, b7b b7bVar) {
        long jN = tf3Var.n();
        String strD = tf3Var.d();
        if (strD == null) {
            strD = "";
        }
        list.add(new xj3(jN, strD, b7bVar == b7b.c ? mge.a : mgeVar, str, z, tf3Var.m(), b7bVar, 0, true, 128));
    }

    public static void d(List list, z6b z6bVar, boolean z) {
        int i = f8a.I;
        long j = g8a.c;
        hge hgeVar = new hge(i8a.U0);
        y6b y6bVar = z6bVar.m;
        boolean z2 = y6bVar.b;
        list.add(new b7(i, new o7d(j, 0, hgeVar, z2 ? d7d.b : d7d.o, null, null, new z6d(y6bVar.a, z2), null, null, 0, null, 1968)));
        if (z) {
            list.add(new xsc(new hge(i8a.V0), nte.o, 4096, 2));
        }
    }

    public static void e(List list, z6b z6bVar, boolean z) {
        int i = f8a.F;
        long j = g8a.b;
        hge hgeVar = new hge(z ? i8a.y1 : i8a.J1);
        hge hgeVar2 = new hge(i8a.K1);
        y6b y6bVar = z6bVar.k;
        boolean z2 = y6bVar.b;
        list.add(new b7(i, new o7d(j, 0, hgeVar, z2 ? d7d.b : d7d.o, hgeVar2, null, new z6d(y6bVar.a, z2), null, null, 0, null, 1952)));
    }

    public static void g(List list, boolean z, boolean z2, b7b b7bVar) {
        if (z && b7bVar == b7b.o) {
            if (z2) {
                list.add(new b7(f8a.D, new o7d(g8a.a, 0, new hge(i8a.e), null, null, Integer.valueOf(phc.Q0), w6d.a, null, null, 0, null, 1944), LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY));
            }
            list.add(new ge4(new hge(i8a.W0)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    @Override // defpackage.i5b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(defpackage.tf3 r32, defpackage.i22 r33, defpackage.z6b r34, defpackage.b7b r35, java.lang.Long r36, kotlin.coroutines.Continuation r37) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eeb.a(tf3, i22, z6b, b7b, java.lang.Long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    @Override // defpackage.i5b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.tf3 r32, defpackage.i22 r33, defpackage.z6b r34, defpackage.b7b r35, java.lang.Long r36, kotlin.coroutines.Continuation r37) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eeb.b(tf3, i22, z6b, b7b, java.lang.Long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void f(List list, z6b z6bVar, boolean z, boolean z2) {
        int i = f8a.N;
        long j = g8a.f;
        hge hgeVar = new hge(z ? i8a.s1 : i8a.b1);
        y6b y6bVar = z6bVar.l;
        boolean z3 = y6bVar.b;
        d7d d7dVar = d7d.o;
        d7d d7dVar2 = d7d.b;
        o7d o7dVar = new o7d(j, 0, hgeVar, z3 ? d7dVar2 : d7dVar, null, null, new z6d(y6bVar.a, z3), null, null, 0, null, 1968);
        t97 t97Var = this.d;
        list.add(new b7(i, o7dVar, (!((kb5) ((jb5) t97Var.getValue())).o() || z) ? LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY : 536871936));
        if (!((kb5) ((jb5) t97Var.getValue())).o() || z) {
            return;
        }
        list.add(new b7(f8a.M, new o7d(g8a.e, 0, new hge(i8a.a1), y6bVar.b ? d7dVar2 : d7dVar, null, null, new z6d(z6bVar.f, z2), null, null, 0, null, 1936), -2147482624));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(java.lang.Long r5, boolean r6, defpackage.i22 r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof defpackage.beb
            if (r0 == 0) goto L13
            r0 = r8
            beb r0 = (defpackage.beb) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            beb r0 = new beb
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            boolean r6 = r0.o
            java.lang.Long r5 = r0.Y
            i22 r7 = r0.X
            defpackage.wx3.H(r8)
            goto L4f
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            defpackage.wx3.H(r8)
            t97 r4 = r4.c
            java.lang.Object r4 = r4.getValue()
            ap3 r4 = (defpackage.ap3) r4
            r0.X = r7
            r0.Y = r5
            r0.o = r6
            r0.x0 = r3
            java.lang.Object r8 = r4.d(r0)
            if (r8 != r1) goto L4f
            return r1
        L4f:
            tf3 r8 = (defpackage.tf3) r8
            long r0 = r8.n()
            if (r5 != 0) goto L58
            goto L62
        L58:
            long r4 = r5.longValue()
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 != 0) goto L62
            if (r6 != 0) goto L6a
        L62:
            boolean r4 = r7.a0()
            if (r4 == 0) goto L69
            goto L6a
        L69:
            r3 = 0
        L6a:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eeb.h(java.lang.Long, boolean, i22, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(java.lang.Long r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.ceb
            if (r0 == 0) goto L13
            r0 = r12
            ceb r0 = (defpackage.ceb) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            ceb r0 = new ceb
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            defpackage.wx3.H(r12)
            goto L86
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L33:
            long r10 = r0.Y
            long r6 = r0.X
            eeb r2 = r0.o
            defpackage.wx3.H(r12)
            goto L61
        L3d:
            defpackage.wx3.H(r12)
            if (r11 == 0) goto L9f
            long r11 = r11.longValue()
            t97 r2 = r10.c
            java.lang.Object r2 = r2.getValue()
            ap3 r2 = (defpackage.ap3) r2
            r0.o = r10
            r0.X = r11
            r0.Y = r11
            r0.x0 = r4
            java.lang.Object r2 = r2.d(r0)
            if (r2 != r1) goto L5d
            return r1
        L5d:
            r6 = r11
            r12 = r2
            r2 = r10
            r10 = r6
        L61:
            tf3 r12 = (defpackage.tf3) r12
            long r8 = r12.n()
            int r10 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r10 != 0) goto L73
            int r10 = defpackage.i8a.f1
            hge r5 = new hge
            r5.<init>(r10)
            goto L9f
        L73:
            t97 r10 = r2.c
            java.lang.Object r10 = r10.getValue()
            ap3 r10 = (defpackage.ap3) r10
            r0.o = r5
            r0.x0 = r3
            java.lang.Comparable r12 = r10.b(r6, r0)
            if (r12 != r1) goto L86
            return r1
        L86:
            tf3 r12 = (defpackage.tf3) r12
            if (r12 == 0) goto L9f
            java.lang.String r10 = r12.d()
            if (r10 == 0) goto L9f
            int r11 = defpackage.i8a.e1
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            jge r5 = new jge
            java.util.List r10 = defpackage.cs.g0(r10)
            r5.<init>(r11, r10)
        L9f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eeb.i(java.lang.Long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(java.lang.Long r5, defpackage.tf3 r6, defpackage.i22 r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof defpackage.deb
            if (r0 == 0) goto L13
            r0 = r8
            deb r0 = (defpackage.deb) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            deb r0 = new deb
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            i22 r7 = r0.Y
            tf3 r6 = r0.X
            eeb r4 = r0.o
            defpackage.wx3.H(r8)
            goto L47
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            defpackage.wx3.H(r8)
            r0.o = r4
            r0.X = r6
            r0.Y = r7
            r0.x0 = r3
            java.lang.Object r8 = r4.i(r5, r0)
            if (r8 != r1) goto L47
            return r1
        L47:
            mge r8 = (defpackage.mge) r8
            boolean r5 = r6.Y
            if (r5 == 0) goto L55
            int r4 = defpackage.i8a.g1
            hge r8 = new hge
            r8.<init>(r4)
            goto L82
        L55:
            long r0 = r6.n()
            boolean r5 = r7.V(r0)
            if (r5 == 0) goto L67
            int r4 = defpackage.i8a.d1
            hge r8 = new hge
            r8.<init>(r4)
            goto L82
        L67:
            if (r8 != 0) goto L82
            t97 r4 = r4.b
            java.lang.Object r4 = r4.getValue()
            s2b r4 = (defpackage.s2b) r4
            t97 r4 = r4.a
            java.lang.Object r4 = r4.getValue()
            q2b r4 = (defpackage.q2b) r4
            java.lang.CharSequence r4 = r4.b(r6)
            lge r8 = new lge
            r8.<init>(r4)
        L82:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eeb.j(java.lang.Long, tf3, i22, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
