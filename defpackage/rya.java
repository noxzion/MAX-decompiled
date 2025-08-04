package defpackage;

/* loaded from: classes2.dex */
public final class rya {
    public static final /* synthetic */ k77[] h;
    public final v40 a;
    public final va9 b;
    public final ou3 c;
    public final t0c e;
    public final mod g;
    public final grd d = hrd.a(null);
    public final e3 f = hwf.t();

    static {
        hc9 hc9Var = new hc9(rya.class, "updatePlayerJob", "getUpdatePlayerJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        h = new k77[]{hc9Var};
    }

    public rya(pae paeVar, v40 v40Var, va9 va9Var, ou3 ou3Var) {
        this.a = v40Var;
        this.b = va9Var;
        this.c = ou3Var;
        nb9 nb9Var = (nb9) va9Var;
        this.e = nb9Var.H;
        mod modVar = new mod(25, new nya(this, 0, paeVar));
        this.g = modVar;
        nb9Var.e(modVar);
        lp.q(ou3Var.getCoroutineContext()).invokeOnCompletion(new e98(20, this));
        xs7.E(ou3Var, ((n3a) paeVar).a(), null, new oya(this, null), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(defpackage.rya r6) {
        /*
            va9 r0 = r6.b
            r1 = r0
            nb9 r1 = (defpackage.nb9) r1
            ua9 r2 = r1.n()
            l68 r3 = r1.B
            grd r6 = r6.d
            r4 = 0
            if (r3 == 0) goto L23
            z78 r3 = r3.d
            if (r3 == 0) goto L23
            ns7 r5 = defpackage.m68.a
            java.lang.Integer r3 = r3.H
            if (r3 != 0) goto L1b
            goto L23
        L1b:
            int r3 = r3.intValue()
            r5 = 2
            if (r3 != r5) goto L23
            goto L83
        L23:
            l68 r3 = r1.B
            if (r3 == 0) goto L3a
            z78 r3 = r3.d
            if (r3 == 0) goto L3a
            ns7 r5 = defpackage.m68.a
            java.lang.Integer r3 = r3.H
            if (r3 != 0) goto L32
            goto L3a
        L32:
            int r3 = r3.intValue()
            r5 = 3
            if (r3 != r5) goto L3a
            goto L83
        L3a:
            int r1 = r1.v
            r3 = 1
            if (r1 != r3) goto L40
            goto L83
        L40:
            if (r2 == 0) goto L83
            boolean r1 = r0.b()
            if (r1 == 0) goto L49
            goto L83
        L49:
            java.lang.CharSequence r1 = r2.a
            if (r1 != 0) goto L4f
            java.lang.String r1 = ""
        L4f:
            lge r3 = new lge
            r3.<init>(r1)
            lge r1 = new lge
            java.lang.CharSequence r2 = r2.b
            r1.<init>(r2)
            nb9 r0 = (defpackage.nb9) r0
            boolean r2 = r0.x
            zl3 r5 = defpackage.xxa.b
            float r0 = r0.F
            r5.getClass()
            r5 = 1071644672(0x3fe00000, float:1.75)
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 < 0) goto L6f
            xxa r0 = defpackage.xxa.X
            goto L7a
        L6f:
            r5 = 1067450368(0x3fa00000, float:1.25)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 < 0) goto L78
            xxa r0 = defpackage.xxa.o
            goto L7a
        L78:
            xxa r0 = defpackage.xxa.c
        L7a:
            u49 r5 = new u49
            r5.<init>(r3, r1, r0, r2)
            r6.m(r4, r5)
            goto L88
        L83:
            t49 r0 = defpackage.t49.a
            r6.m(r4, r0)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rya.a(rya):void");
    }
}
