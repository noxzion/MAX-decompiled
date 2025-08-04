package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.internal.ContextScope;
import ru.ok.tamtam.logout.a;

/* loaded from: classes.dex */
public final class kr2 implements fh6 {
    public final String D0;
    public final ContextScope E0;
    public final s30 F0;
    public final rj3 X;
    public final a Y;
    public final t97 Z;
    public final jh6 a;
    public final pae b;
    public final ku3 c;
    public final xg0 o;
    public final t97 w0;
    public final t97 x0;
    public final AtomicBoolean y0 = new AtomicBoolean(true);
    public final AtomicBoolean z0 = new AtomicBoolean(false);
    public final zt3 A0 = new zt3();
    public final grd B0 = hrd.a(hq2.c);
    public final ir2 C0 = new ir2(this);

    public kr2(String str, r7e r7eVar, jh6 jh6Var, r7e r7eVar2, pae paeVar, ku3 ku3Var, ip5 ip5Var, rj3 rj3Var, a aVar, t97 t97Var) {
        this.a = jh6Var;
        this.b = paeVar;
        this.c = ku3Var;
        this.o = ip5Var;
        this.X = rj3Var;
        this.Y = aVar;
        this.Z = r7eVar;
        this.w0 = r7eVar2;
        this.x0 = t97Var;
        String strConcat = kr2.class.getName().concat(str.replace('.', '_'));
        this.D0 = strConcat;
        ContextScope contextScopeA = n1g.a(((n3a) paeVar).a().plus(ku3Var));
        this.E0 = contextScopeA;
        String strConcat2 = "chats-list-job-executor#".concat(str);
        vg0 vg0Var = new vg0(6);
        s30 s30Var = new s30();
        s30Var.a = contextScopeA;
        s30Var.c = strConcat2;
        s30Var.b = vg0Var;
        s30Var.o = icd.a(1, Integer.MAX_VALUE, 2);
        s30Var.X = new ConcurrentHashMap();
        s30Var.Y = new AtomicInteger(0);
        vg0Var.invoke(strConcat2, "init " + s30Var);
        this.F0 = s30Var;
        udd.q(strConcat, "init " + this);
        ez3.N(new ck5((hcd) s30Var.o, new z37(s30Var, new sq2(this, null), null), 5), contextScopeA);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013e A[LOOP:1: B:51:0x0138->B:53:0x013e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0202 A[LOOP:4: B:83:0x01fc->B:85:0x0202, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x021b  */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [bs, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.kr2 r16, defpackage.bq2 r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 814
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr2.a(kr2, bq2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(defpackage.kr2 r16, defpackage.kj3 r17, kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr2.b(kr2, kj3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.yq2
            if (r0 == 0) goto L13
            r0 = r5
            yq2 r0 = (defpackage.yq2) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            yq2 r0 = new yq2
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kr2 r4 = r0.o
            defpackage.wx3.H(r5)
            goto L4a
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.wx3.H(r5)
            java.util.concurrent.atomic.AtomicBoolean r5 = r4.z0
            r5.set(r3)
            jh6 r5 = r4.a
            r5.j = r4
            s30 r5 = r4.F0
            r0.o = r4
            r0.Z = r3
            java.lang.Object r5 = r5.h(r0)
            if (r5 != r1) goto L4a
            return r1
        L4a:
            java.util.concurrent.atomic.AtomicBoolean r5 = r4.z0
            r5.set(r3)
            s30 r5 = r4.F0
            zq2 r0 = new zq2
            r1 = 0
            r0.<init>(r4, r1)
            defpackage.s30.r(r5, r0)
            jue r4 = defpackage.jue.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr2.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.ar2
            if (r0 == 0) goto L13
            r0 = r5
            ar2 r0 = (defpackage.ar2) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            ar2 r0 = new ar2
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kr2 r4 = r0.o
            defpackage.wx3.H(r5)
            goto L50
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.wx3.H(r5)
            java.util.concurrent.atomic.AtomicBoolean r5 = r4.y0
            r2 = 0
            boolean r5 = r5.compareAndSet(r3, r2)
            if (r5 == 0) goto L5f
            t97 r5 = r4.Z
            java.lang.Object r5 = r5.getValue()
            ja5 r5 = (defpackage.ja5) r5
            r0.o = r4
            r0.Z = r3
            java.io.Serializable r5 = r5.a(r0)
            if (r5 != r1) goto L50
            return r1
        L50:
            java.util.List r5 = (java.util.List) r5
            zt3 r0 = r4.A0
            r0.addAll(r5)
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r4.f(r0)
        L5f:
            jue r4 = defpackage.jue.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr2.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e() {
        if (this.z0.compareAndSet(false, true)) {
            s30.r(this.F0, new br2(this, null)).invokeOnCompletion(new l(25, this));
        }
    }

    public final void f(long j) {
        String str = this.D0;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, us8.i(j, "loadNext: "), null);
        }
        jh6 jh6Var = this.a;
        kh6 kh6Var = jh6Var.e;
        if (kh6Var != null) {
            kh6Var.c("loadNext: " + kh6.b(j));
        }
        jh6Var.q();
        if (!jh6Var.d().i().isEmpty()) {
            if (kh6Var != null) {
                kh6Var.c("loadNext: Chunks not empty, started loading from datasources");
            }
            rg6 rg6VarV = mt0.v(jh6Var.f(j));
            if (rg6VarV != null) {
                j = rg6VarV.getC();
            }
            jh6Var.j(jh6Var.b, j, false, true, false);
            jh6Var.k(jh6Var.c, j, false, true);
        } else {
            jh6Var.l(j);
        }
        if (kh6Var != null) {
            pa2.y(kh6Var, jh6Var.e());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof defpackage.jr2
            if (r0 == 0) goto L13
            r0 = r5
            jr2 r0 = (defpackage.jr2) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            jr2 r0 = new jr2
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kr2 r4 = r0.o
            defpackage.wx3.H(r5)
            goto L47
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.wx3.H(r5)
            t97 r5 = r4.Z
            java.lang.Object r5 = r5.getValue()
            ja5 r5 = (defpackage.ja5) r5
            r0.o = r4
            r0.Z = r3
            java.io.Serializable r5 = r5.a(r0)
            if (r5 != r1) goto L47
            return r1
        L47:
            java.util.List r5 = (java.util.List) r5
            zt3 r0 = r4.A0
            r0.clear()
            zt3 r4 = r4.A0
            r4.addAll(r5)
            jue r4 = defpackage.jue.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr2.g(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
