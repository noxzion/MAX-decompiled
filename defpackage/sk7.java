package defpackage;

import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class sk7 {
    public final t97 a;
    public final t97 b;

    public sk7(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
    }

    public static mv9 a(sk7 sk7Var, long j) {
        sk7Var.getClass();
        return b(sk7Var, j, true, 26);
    }

    public static mv9 b(final sk7 sk7Var, final long j, final boolean z, int i) {
        sk7Var.getClass();
        final long j2 = 0;
        final long j3 = 0;
        final long j4 = 0;
        return new mv9(2, new Callable() { // from class: rk7
            /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object call() throws java.lang.Throwable {
                /*
                    r9 = this;
                    long r0 = r4
                    r2 = 0
                    int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    r5 = 0
                    sk7 r6 = r9.a
                    long r7 = r9
                    if (r4 == 0) goto L1a
                    t97 r2 = r6.a
                    java.lang.Object r2 = r2.getValue()
                    to8 r2 = (defpackage.to8) r2
                    vo8 r0 = r2.j(r7, r0)
                    goto L4d
                L1a:
                    long r0 = r7
                    int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    if (r2 != 0) goto L2f
                    t97 r0 = r6.a
                    java.lang.Object r0 = r0.getValue()
                    to8 r0 = (defpackage.to8) r0
                    long r1 = r2
                    vo8 r0 = r0.q(r1)
                    goto L4d
                L2f:
                    t97 r2 = r6.a
                    java.lang.Object r2 = r2.getValue()
                    to8 r2 = (defpackage.to8) r2
                    a04 r2 = r2.a
                    hz3 r2 = (defpackage.hz3) r2
                    nec r2 = r2.c
                    cw8 r3 = r2.d()
                    jp8 r0 = r3.h(r7, r0)
                    if (r0 == 0) goto L4c
                    vo8 r0 = r2.b(r0)
                    goto L4d
                L4c:
                    r0 = r5
                L4d:
                    if (r0 == 0) goto L65
                    boolean r9 = r6
                    if (r9 != 0) goto L59
                    ls8 r9 = defpackage.ls8.DELETED
                    ls8 r1 = r0.z0
                    if (r1 == r9) goto L65
                L59:
                    t97 r9 = r6.b
                    java.lang.Object r9 = r9.getValue()
                    rp8 r9 = (defpackage.rp8) r9
                    xm8 r5 = defpackage.rp8.a(r9, r0)
                L65:
                    if (r5 == 0) goto L68
                    return r5
                L68:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "message not found or deleted"
                    r9.<init>(r0)
                    throw r9
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.rk7.call():java.lang.Object");
            }
        });
    }
}
