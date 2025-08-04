package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class v86 {
    public static final long[] g = new long[0];
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;

    public v86(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var5;
        this.f = t97Var6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r0v0, types: [v86] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(long r17, defpackage.ch2 r19, long r20, java.lang.String r22, kotlin.coroutines.Continuation r23) {
        /*
            r16 = this;
            r0 = r16
            r1 = r23
            boolean r2 = r1 instanceof defpackage.u86
            if (r2 == 0) goto L17
            r2 = r1
            u86 r2 = (defpackage.u86) r2
            int r3 = r2.Z
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.Z = r3
            goto L1c
        L17:
            u86 r2 = new u86
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.X
            pu3 r3 = defpackage.pu3.a
            int r4 = r2.Z
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L3b
            if (r4 != r6) goto L33
            v86 r0 = r2.o
            defpackage.wx3.H(r1)     // Catch: java.lang.Throwable -> L31
        L2d:
            r15 = r1
            r1 = r0
            r0 = r15
            goto L7a
        L31:
            r1 = r0
            goto L82
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3b:
            defpackage.wx3.H(r1)
            dt r1 = new dt
            r4 = r19
            java.lang.String r10 = r4.a
            t97 r4 = r0.b
            java.lang.Object r4 = r4.getValue()
            xzc r4 = (defpackage.xzc) r4
            vqc r4 = (defpackage.vqc) r4
            r4.getClass()
            ru.ok.tamtam.android.prefs.PmsKey r7 = ru.ok.tamtam.android.prefs.PmsKey.f68maxreadmarks
            r8 = 300(0x12c, float:4.2E-43)
            long r8 = (long) r8
            long r7 = r4.o(r7, r8)
            int r13 = (int) r7
            r7 = r1
            r8 = r17
            r11 = r20
            r14 = r22
            r7.<init>(r8, r10, r11, r13, r14)
            t97 r4 = r0.a     // Catch: java.lang.Throwable -> L31
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L31
            pk r4 = (defpackage.pk) r4     // Catch: java.lang.Throwable -> L31
            r2.o = r0     // Catch: java.lang.Throwable -> L31
            r2.Z = r6     // Catch: java.lang.Throwable -> L31
            gy9 r4 = (defpackage.gy9) r4     // Catch: java.lang.Throwable -> L31
            java.lang.Object r1 = r4.K(r1, r2)     // Catch: java.lang.Throwable -> L31
            if (r1 != r3) goto L2d
            return r3
        L7a:
            dh2 r0 = (defpackage.dh2) r0     // Catch: java.lang.Throwable -> L82
            r1.b(r0)     // Catch: java.lang.Throwable -> L80
            return r0
        L80:
            r0 = move-exception
            goto L9d
        L82:
            java.lang.Class r0 = r1.getClass()     // Catch: java.lang.Throwable -> L80
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Throwable -> L80
            fn6 r2 = defpackage.udd.e     // Catch: java.lang.Throwable -> L80
            if (r2 != 0) goto L8f
            goto L9c
        L8f:
            boolean r3 = r2.c()     // Catch: java.lang.Throwable -> L80
            if (r3 == 0) goto L9c
            tn7 r3 = defpackage.tn7.w0     // Catch: java.lang.Throwable -> L80
            java.lang.String r4 = "fail to get chat members"
            r2.d(r3, r0, r4, r5)     // Catch: java.lang.Throwable -> L80
        L9c:
            return r5
        L9d:
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r2 = "fail"
            defpackage.udd.s(r1, r2, r0)
            boolean r1 = r0 instanceof java.util.concurrent.CancellationException
            if (r1 != 0) goto Laf
            return r5
        Laf:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v86.a(long, ch2, long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b(dh2 dh2Var) {
        if (dh2Var.c.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(dh2Var.c.size());
        bs bsVar = new bs(dh2Var.c.size());
        Iterator it = dh2Var.c.iterator();
        while (it.hasNext()) {
            bh2 bh2Var = (bh2) it.next();
            arrayList.add(bh2Var.a);
            uj3 uj3Var = bh2Var.a;
            bsVar.add(Long.valueOf(uj3Var.a));
            ((q2b) this.d.getValue()).d().f(uj3Var.a, fu7.l(bh2Var.b));
        }
        if (!arrayList.isEmpty()) {
            ((di3) this.c.getValue()).s(arrayList, g);
        }
        if (!bsVar.isEmpty()) {
            ((m07) this.e.getValue()).a(bsVar);
        }
        ((tt0) this.f.getValue()).c(new lp3(0L, bsVar));
    }
}
