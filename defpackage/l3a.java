package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class l3a {
    public final Context a;
    public final yy b;
    public final wn8 c;
    public final ny d;
    public final t97 e;
    public final t97 f;
    public final t97 g;
    public final t97 h;
    public final t97 i;
    public final t97 j;
    public final t97 k;
    public final t97 l;
    public final t97 m;
    public final ConcurrentHashMap n = new ConcurrentHashMap();

    public l3a(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, Context context, yy yyVar, wn8 wn8Var, ny nyVar, t97 t97Var7, t97 t97Var8, t97 t97Var9) {
        this.a = context;
        this.b = yyVar;
        this.c = wn8Var;
        this.d = nyVar;
        this.e = t97Var;
        this.f = t97Var2;
        this.g = t97Var3;
        this.h = t97Var4;
        this.i = t97Var5;
        this.j = t97Var6;
        this.k = t97Var7;
        this.l = t97Var8;
        this.m = t97Var9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0366  */
    /* JADX WARN: Type inference failed for: r0v34, types: [yt7] */
    /* JADX WARN: Type inference failed for: r12v35, types: [yt7] */
    /* JADX WARN: Type inference failed for: r15v35, types: [yt7] */
    /* JADX WARN: Type inference failed for: r2v13, types: [wn8] */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v9, types: [yt7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.l3a r38, defpackage.wt7 r39, defpackage.wy r40, kotlin.coroutines.Continuation r41) {
        /*
            Method dump skipped, instructions count: 1748
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l3a.a(l3a, wt7, wy, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final dcf b(l3a l3aVar, wt7 wt7Var) {
        boolean z;
        tf3 tf3VarD = wt7Var.d();
        Map map = wt7Var.a.b.e;
        boolean z2 = true;
        if (map.isEmpty()) {
            z = false;
        } else {
            for (Map.Entry entry : map.entrySet()) {
                Long l = (Long) entry.getKey();
                long jLongValue = ((Long) entry.getValue()).longValue();
                vo8 vo8VarA = wt7Var.a();
                nd4 nd4Var = vo8VarA.X0;
                if (jLongValue >= (nd4Var != null ? nd4Var.a : vo8VarA.o)) {
                    long jN = wt7Var.d().n();
                    if (l == null || jN != l.longValue()) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
        }
        if (wt7Var.a().y0 != bp8.Y) {
            if (wt7Var.a().y0 != bp8.Z) {
                z2 = false;
            }
        }
        if (wt7Var.a().y0 == bp8.X) {
            return dcf.c;
        }
        if (!tf3VarD.Y) {
            return dcf.b;
        }
        if (z && z2) {
            return dcf.X;
        }
        if (!z && z2) {
            return dcf.o;
        }
        vo8 vo8VarA2 = wt7Var.a();
        if (vo8VarA2.y0 != bp8.w0) {
            if (vo8VarA2.z0 != ls8.DELAYED_FIRE_ERROR) {
                return dcf.b;
            }
        }
        return dcf.Y;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.vo8 r8, defpackage.wy r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l3a.c(vo8, wy, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(defpackage.vo8 r31, boolean r32, defpackage.wy r33, boolean r34, kotlin.coroutines.Continuation r35) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l3a.d(vo8, boolean, wy, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(defpackage.vo8 r10, defpackage.wy r11, kotlin.coroutines.Continuation r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.h3a
            if (r0 == 0) goto L14
            r0 = r12
            h3a r0 = (defpackage.h3a) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.x0 = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            h3a r0 = new h3a
            r0.<init>(r9, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.Z
            pu3 r0 = defpackage.pu3.a
            int r1 = r6.x0
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            wy r11 = r6.Y
            vo8 r10 = r6.X
            l3a r9 = r6.o
            defpackage.wx3.H(r12)
            goto L51
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            defpackage.wx3.H(r12)
            r6.o = r9
            r6.X = r10
            r6.Y = r11
            r6.x0 = r2
            r5 = 0
            r7 = 14
            ny r1 = r9.d
            r3 = 0
            r4 = 0
            r2 = r10
            java.lang.Object r12 = defpackage.ny.b(r1, r2, r3, r4, r5, r6, r7)
            if (r12 != r0) goto L51
            return r0
        L51:
            iy r12 = (defpackage.iy) r12
            jj7 r10 = r10.D0
            r0 = 0
            if (r10 == 0) goto L6d
            o10 r10 = r10.u(r0)
            if (r10 == 0) goto L6d
            t97 r1 = r9.l
            java.lang.Object r1 = r1.getValue()
            wz r1 = (defpackage.wz) r1
            r10 r1 = (defpackage.r10) r1
            android.net.Uri r10 = r1.c(r10, r0)
            goto L6e
        L6d:
            r10 = 0
        L6e:
            oq8 r1 = new oq8
            java.lang.String r2 = r12.b
            java.lang.Integer r3 = r12.d
            if (r3 == 0) goto L7a
            int r0 = r3.intValue()
        L7a:
            wn8 r9 = r9.c
            r9.e()
            p97 r3 = r9.f()
            java.lang.CharSequence r12 = r12.a
            if (r12 != 0) goto L89
            java.lang.String r12 = ""
        L89:
            r4 = r12
            r7e r12 = r9.j
            java.lang.Object r12 = r12.getValue()
            r5 = r12
            android.text.TextPaint r5 = (android.text.TextPaint) r5
            r12 = 52
            float r12 = (float) r12
            android.content.res.Resources r6 = defpackage.dh4.c()
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            float r6 = r6.density
            float r12 = r12 * r6
            int r12 = defpackage.a24.X(r12)
            int r6 = r9.b(r11, r12)
            r7 = 1
            r8 = 48
            android.text.Layout r9 = defpackage.p97.b(r3, r4, r5, r6, r7, r8)
            r1.<init>(r2, r0, r9, r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l3a.e(vo8, wy, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ap3 f() {
        return (ap3) this.h.getValue();
    }

    public final void g(List list) {
        r59 r59Var = (r59) this.k.getValue();
        r59Var.getClass();
        if (list.isEmpty()) {
            return;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "MissedContactsController", wn6.h(list.size(), "requestForMessages "), null);
        }
        zb9 zb9Var = new zb9((Object) null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r59.f((vo8) it.next(), zb9Var, zb9Var, 5, false);
            r59Var.b(zb9Var);
            r59Var.b(zb9Var);
        }
        r59Var.h().c(zb9Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(defpackage.i22 r10, defpackage.vo8 r11, kotlin.coroutines.Continuation r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.i3a
            if (r0 == 0) goto L13
            r0 = r12
            i3a r0 = (defpackage.i3a) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            i3a r0 = new i3a
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            defpackage.wx3.H(r12)
            goto Lb6
        L2c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L34:
            i22 r10 = r0.Y
            vo8 r11 = r0.X
            l3a r9 = r0.o
            defpackage.wx3.H(r12)
            goto L8d
        L3e:
            defpackage.wx3.H(r12)
            java.util.concurrent.ConcurrentHashMap r12 = r9.n
            long r6 = r10.a
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r6)
            qq9 r6 = new qq9
            r7 = 6
            r6.<init>(r7)
            di r7 = new di
            r8 = 10
            r7.<init>(r8, r6)
            java.lang.Object r12 = r12.computeIfAbsent(r2, r7)
            qc9 r12 = (defpackage.qc9) r12
            k3a r2 = new k3a
            r2.<init>(r9, r11, r10, r5)
            r0.o = r9
            r0.X = r11
            r0.Y = r10
            r0.x0 = r4
            h7c r4 = new h7c
            r4.<init>(r12)
            hu3 r6 = r0.b
            fu3 r6 = r6.get(r4)
            if (r6 == 0) goto L7c
            java.lang.Object r12 = r2.invoke(r0)
            goto L8a
        L7c:
            g7c r6 = new g7c
            r6.<init>(r4)
            rc9 r4 = new rc9
            r4.<init>(r12, r2, r5)
            java.lang.Object r12 = defpackage.xs7.U(r6, r4, r0)
        L8a:
            if (r12 != r1) goto L8d
            return r1
        L8d:
            o1b r12 = (defpackage.o1b) r12
            vt7 r2 = new vt7
            r2.<init>()
            to1 r4 = new to1
            r6 = 8
            r4.<init>(r10, r11, r12, r6)
            wt7 r10 = r2.a(r4)
            r0.o = r5
            r0.X = r5
            r0.Y = r5
            r0.x0 = r3
            r9.getClass()
            j3a r11 = new j3a
            r11.<init>(r10, r9, r5)
            java.lang.Object r12 = defpackage.n1g.f(r11, r0)
            if (r12 != r1) goto Lb6
            return r1
        Lb6:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l3a.h(i22, vo8, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
