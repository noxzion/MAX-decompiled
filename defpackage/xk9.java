package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public abstract class xk9 {
    public final ou3 a;
    public final t97 b;
    public g37 c;
    public i26 d;

    public xk9(ou3 ou3Var, t97 t97Var) {
        this.a = ou3Var;
        this.b = t97Var;
    }

    public final void a() {
        g37 g37Var = this.c;
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        this.c = null;
        vk9 vk9Var = (vk9) this;
        ReentrantLock reentrantLock = vk9Var.f;
        reentrantLock.lock();
        try {
            vk9Var.e.c();
        } finally {
            reentrantLock.unlock();
        }
    }

    public final long b() {
        int i = zp4.o;
        yzc yzcVar = ((j2b) ((g2b) this.b.getValue())).b;
        yzcVar.getClass();
        return mt0.Q(yzcVar.o(PmsKey.f88noncontactcollectioninterval, TimeUnit.SECONDS.toMillis(10L)), eq4.MILLISECONDS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.zb9 r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.wk9
            if (r0 == 0) goto L13
            r0 = r11
            wk9 r0 = (defpackage.wk9) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            wk9 r0 = new wk9
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            jue r3 = defpackage.jue.a
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L38
            if (r2 != r5) goto L30
            xk9 r9 = r0.o
            defpackage.wx3.H(r11)     // Catch: java.lang.Throwable -> L2c java.lang.Error -> L2e
            goto L90
        L2c:
            r10 = move-exception
            goto L75
        L2e:
            r9 = move-exception
            goto L91
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            defpackage.wx3.H(r11)
            java.lang.Class r11 = r9.getClass()
            java.lang.String r11 = r11.getName()
            fn6 r2 = defpackage.udd.e
            if (r2 != 0) goto L48
            goto L5f
        L48:
            boolean r6 = r2.c()
            if (r6 == 0) goto L5f
            tn7 r6 = defpackage.tn7.X
            r7 = 31
            java.lang.String r7 = defpackage.zb9.k(r10, r4, r4, r7)
            java.lang.String r8 = "request ids "
            java.lang.String r7 = r8.concat(r7)
            r2.d(r6, r11, r7, r4)
        L5f:
            boolean r11 = r10.i()
            if (r11 == 0) goto L66
            return r3
        L66:
            i26 r11 = r9.d     // Catch: java.lang.Throwable -> L2c java.lang.Error -> L2e
            if (r11 == 0) goto L90
            r0.o = r9     // Catch: java.lang.Throwable -> L2c java.lang.Error -> L2e
            r0.Z = r5     // Catch: java.lang.Throwable -> L2c java.lang.Error -> L2e
            java.lang.Object r9 = r11.invoke(r10, r0)     // Catch: java.lang.Throwable -> L2c java.lang.Error -> L2e
            if (r9 != r1) goto L90
            return r1
        L75:
            r9.a()
            boolean r10 = r10 instanceof java.util.concurrent.CancellationException
            if (r10 == 0) goto L7d
            return r3
        L7d:
            vk9 r9 = (defpackage.vk9) r9
            r9.a()
            uk9 r10 = new uk9
            r10.<init>(r9, r4)
            r11 = 3
            ou3 r0 = r9.a
            qod r10 = defpackage.xs7.E(r0, r4, r4, r10, r11)
            r9.c = r10
        L90:
            return r3
        L91:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xk9.c(zb9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
