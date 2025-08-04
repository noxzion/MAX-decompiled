package defpackage;

import java.util.EnumSet;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class in7 implements pp7 {
    public final t97 X;
    public final t97 Y;
    public final mw Z;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final r7e w0;

    public in7(aq aqVar, pae paeVar, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7) {
        this.a = t97Var2;
        this.b = t97Var3;
        this.c = t97Var4;
        this.o = t97Var;
        this.X = t97Var6;
        this.Y = t97Var7;
        int i = zp4.o;
        n3a n3aVar = (n3a) paeVar;
        this.Z = new mw(n3aVar.b(), n3aVar.a(), mt0.P(1000, eq4.MILLISECONDS), new xz6(6), new gn7(t97Var, null), new dn7(this, t97Var5));
        this.w0 = new r7e(new xq(19, t97Var3));
        ((kdf) aqVar).i.add(new en7(0, this));
    }

    public static void g(in7 in7Var, boolean z, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if (in7Var.c()) {
            return;
        }
        boolean z2 = ((ed3) in7Var.X.getValue()).b() == wd3.c;
        boolean zE = in7Var.e();
        boolean zContains = ((EnumSet) in7Var.w0.getValue()).contains(fn7.b);
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "LogController", "Trying to flush analytics, timeFromLastSend=" + ez3.T(Long.valueOf(((lqc) ((f03) in7Var.a.getValue())).g.getLong("user.lastSentLogTime", 0L))) + ", timeToSend=" + zE + ", wifi=" + z2 + ", force=" + z + ", sendOnAnyNetwork=" + zContains, null);
        }
        if (zContains || z2 || zE || z) {
            ((luf) in7Var.c.getValue()).a(new b1d(false, true));
        }
    }

    @Override // defpackage.pp7
    public final void a() {
    }

    public final zec b() {
        return (zec) this.o.getValue();
    }

    public final boolean c() {
        ((kb5) ((jb5) this.Y.getValue())).getClass();
        return !r2.m(PmsKey.f2analyticsenabled, true);
    }

    public final boolean d() {
        int i = zp4.o;
        vqc vqcVar = (vqc) ((xzc) this.b.getValue());
        vqcVar.getClass();
        long jQ = mt0.Q(vqcVar.o(PmsKey.f104sendlogsintervalsec, 10800L) / 12, eq4.SECONDS);
        long jCurrentTimeMillis = System.currentTimeMillis();
        eq4 eq4Var = eq4.MILLISECONDS;
        return zp4.c(zp4.g(mt0.Q(jCurrentTimeMillis, eq4Var), mt0.Q(((lqc) ((f03) this.a.getValue())).g.getLong("user.lastSentCriticalLogTime", 0L), eq4Var)), jQ) >= 0;
    }

    public final boolean e() {
        int i = zp4.o;
        long jCurrentTimeMillis = System.currentTimeMillis();
        eq4 eq4Var = eq4.MILLISECONDS;
        long jG = zp4.g(mt0.Q(jCurrentTimeMillis, eq4Var), mt0.Q(((lqc) ((f03) this.a.getValue())).g.getLong("user.lastSentLogTime", 0L), eq4Var));
        vqc vqcVar = (vqc) ((xzc) this.b.getValue());
        vqcVar.getClass();
        long jQ = mt0.Q(vqcVar.o(PmsKey.f104sendlogsintervalsec, 10800L), eq4.SECONDS);
        if (zp4.c(jQ, 0L) < 0) {
            jQ = mt0.P(3, eq4.HOURS);
        }
        return zp4.c(jG, jQ) > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.hn7
            if (r0 == 0) goto L13
            r0 = r12
            hn7 r0 = (defpackage.hn7) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            hn7 r0 = new hn7
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            jue r3 = defpackage.jue.a
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            in7 r10 = r0.o
            defpackage.wx3.H(r12)
            goto La1
        L2c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L34:
            defpackage.wx3.H(r12)
            boolean r12 = r10.c()
            if (r12 == 0) goto L3e
            return r3
        L3e:
            boolean r12 = r10.d()
            fn6 r2 = defpackage.udd.e
            if (r2 != 0) goto L47
            goto L90
        L47:
            boolean r5 = r2.c()
            if (r5 == 0) goto L90
            tn7 r5 = defpackage.tn7.X
            t97 r6 = r10.a
            java.lang.Object r6 = r6.getValue()
            f03 r6 = (defpackage.f03) r6
            lqc r6 = (defpackage.lqc) r6
            x97 r6 = r6.g
            java.lang.String r7 = "user.lastSentCriticalLogTime"
            r8 = 0
            long r6 = r6.getLong(r7, r8)
            java.lang.Long r8 = new java.lang.Long
            r8.<init>(r6)
            java.lang.String r6 = defpackage.ez3.T(r8)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Trying to flush critical analytics, awaitFlush="
            r7.<init>(r8)
            r7.append(r11)
            java.lang.String r8 = ", timeFromLastSend="
            r7.append(r8)
            r7.append(r6)
            java.lang.String r6 = ", timeToSend="
            r7.append(r6)
            r7.append(r12)
            java.lang.String r6 = r7.toString()
            r7 = 0
            java.lang.String r8 = "LogController"
            r2.d(r5, r8, r6, r7)
        L90:
            if (r12 == 0) goto Lb2
            if (r11 == 0) goto La1
            mw r11 = r10.Z
            r0.o = r10
            r0.Z = r4
            java.lang.Object r11 = r11.c(r0)
            if (r11 != r1) goto La1
            return r1
        La1:
            t97 r10 = r10.c
            java.lang.Object r10 = r10.getValue()
            luf r10 = (defpackage.luf) r10
            b1d r11 = new b1d
            r12 = 0
            r11.<init>(r12, r12)
            r10.a(r11)
        Lb2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.in7.f(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
