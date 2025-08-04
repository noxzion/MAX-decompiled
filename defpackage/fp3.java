package defpackage;

/* loaded from: classes.dex */
public final class fp3 {
    public static final /* synthetic */ k77[] j;
    public final ou3 a;
    public final zqd b;
    public final ud c;
    public final t97 d;
    public final t97 e;
    public final e3 f = hwf.t();
    public final r7e g = new r7e(new nl1(25, this));
    public final grd h;
    public final t0c i;

    static {
        hc9 hc9Var = new hc9(fp3.class, "searchJob", "getSearchJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        j = new k77[]{hc9Var};
    }

    public fp3(ou3 ou3Var, zqd zqdVar, ud udVar, t97 t97Var, t97 t97Var2) {
        this.a = ou3Var;
        this.b = zqdVar;
        this.c = udVar;
        this.d = t97Var;
        this.e = t97Var2;
        grd grdVarA = hrd.a(bk3.d);
        this.h = grdVarA;
        this.i = new t0c(grdVarA);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006e A[EDGE_INSN: B:33:0x006e->B:23:0x006e BREAK  A[LOOP:1: B:11:0x0029->B:34:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.ArrayList a(defpackage.fp3 r7, java.util.List r8, java.lang.String r9) {
        /*
            r7.getClass()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
        Lc:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L75
            java.lang.Object r1 = r8.next()
            r2 = r1
            lk3 r2 = (defpackage.lk3) r2
            java.util.List r3 = r2.o
            r4 = 0
            if (r3 == 0) goto L44
            boolean r5 = r3.isEmpty()
            if (r5 == 0) goto L25
            goto L44
        L25:
            java.util.Iterator r3 = r3.iterator()
        L29:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L44
            java.lang.Object r5 = r3.next()
            java.lang.Number r5 = (java.lang.Number) r5
            long r5 = r5.longValue()
            java.lang.String r5 = java.lang.String.valueOf(r5)
            boolean r5 = defpackage.p0e.Q(r5, r9, r4)
            if (r5 == 0) goto L29
            goto L6e
        L44:
            t97 r3 = r7.e
            java.lang.Object r5 = r3.getValue()
            gsc r5 = (defpackage.gsc) r5
            java.lang.CharSequence r6 = r2.b
            java.lang.String r6 = r6.toString()
            boolean r5 = r5.h(r6, r9)
            if (r5 != 0) goto L6e
            java.lang.CharSequence r2 = r2.c
            if (r2 == 0) goto L6b
            java.lang.Object r3 = r3.getValue()
            gsc r3 = (defpackage.gsc) r3
            java.lang.String r2 = r2.toString()
            boolean r2 = r3.h(r2, r9)
            goto L6c
        L6b:
            r2 = r4
        L6c:
            if (r2 == 0) goto L6f
        L6e:
            r4 = 1
        L6f:
            if (r4 == 0) goto Lc
            r0.add(r1)
            goto Lc
        L75:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp3.a(fp3, java.util.List, java.lang.String):java.util.ArrayList");
    }

    public final void b() {
        ((mc9) this.g.getValue()).setValue(null);
        g37 g37Var = (g37) this.f.T0(this, j[0]);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        this.h.m(null, bk3.d);
    }
}
