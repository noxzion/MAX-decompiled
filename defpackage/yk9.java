package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public final class yk9 implements pp7 {
    public final r7e a;
    public final r7e b;
    public final xk9 c;

    public yk9(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = new r7e(new qo1(t97Var2, t97Var3, 3));
        r7e r7eVar = new r7e(new zu4(this, t97Var, 19));
        this.b = r7eVar;
        this.c = (xk9) r7eVar.getValue();
    }

    @Override // defpackage.pp7
    public final void a() {
        ((xk9) this.b.getValue()).a();
    }

    public final void b(long j) {
        vk9 vk9Var = (vk9) ((xk9) this.b.getValue());
        if (vk9Var.e()) {
            ReentrantLock reentrantLock = vk9Var.f;
            reentrantLock.lock();
            try {
                vk9Var.e.a(j);
                reentrantLock.unlock();
                vk9Var.d();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(defpackage.zb9 r15) {
        /*
            r14 = this;
            r7e r14 = r14.b
            java.lang.Object r14 = r14.getValue()
            xk9 r14 = (defpackage.xk9) r14
            vk9 r14 = (defpackage.vk9) r14
            r14.getClass()
            boolean r0 = r15.i()
            if (r0 != 0) goto L72
            boolean r0 = r14.e()
            if (r0 != 0) goto L1a
            goto L72
        L1a:
            java.util.concurrent.locks.ReentrantLock r0 = r14.f
            r0.lock()
            long[] r1 = r15.b     // Catch: java.lang.Throwable -> L5a
            long[] r15 = r15.a     // Catch: java.lang.Throwable -> L5a
            int r2 = r15.length     // Catch: java.lang.Throwable -> L5a
            int r2 = r2 + (-2)
            if (r2 < 0) goto L67
            r3 = 0
            r4 = r3
        L2a:
            r5 = r15[r4]     // Catch: java.lang.Throwable -> L5a
            long r7 = ~r5     // Catch: java.lang.Throwable -> L5a
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L62
            int r7 = r4 - r2
            int r7 = ~r7     // Catch: java.lang.Throwable -> L5a
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L44:
            if (r9 >= r7) goto L60
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L5c
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]     // Catch: java.lang.Throwable -> L5a
            zb9 r12 = r14.e     // Catch: java.lang.Throwable -> L5a
            r12.a(r10)     // Catch: java.lang.Throwable -> L5a
            goto L5c
        L5a:
            r14 = move-exception
            goto L6e
        L5c:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L44
        L60:
            if (r7 != r8) goto L67
        L62:
            if (r4 == r2) goto L67
            int r4 = r4 + 1
            goto L2a
        L67:
            r0.unlock()
            r14.d()
            goto L72
        L6e:
            r0.unlock()
            throw r14
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk9.c(zb9):void");
    }

    public final void d(Collection collection) {
        vk9 vk9Var = (vk9) ((xk9) this.b.getValue());
        vk9Var.getClass();
        if (collection.isEmpty() || !vk9Var.e()) {
            return;
        }
        ReentrantLock reentrantLock = vk9Var.f;
        reentrantLock.lock();
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                vk9Var.e.a(((Number) it.next()).longValue());
            }
            reentrantLock.unlock();
            vk9Var.d();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
