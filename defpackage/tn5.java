package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class tn5 extends uj0 {
    public Iterator a;
    public volatile boolean b;
    public boolean c;
    public final b1e o;

    public tn5(b1e b1eVar, Iterator it) {
        this.a = it;
        this.o = b1eVar;
    }

    public final void a() {
        Iterator it = this.a;
        b1e b1eVar = this.o;
        while (!this.b) {
            try {
                Object next = it.next();
                if (this.b) {
                    return;
                }
                if (next == null) {
                    b1eVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                    return;
                }
                b1eVar.c(next);
                if (this.b) {
                    return;
                }
                try {
                    if (!it.hasNext()) {
                        if (this.b) {
                            return;
                        }
                        b1eVar.b();
                        return;
                    }
                } catch (Throwable th) {
                    ek8.a0(th);
                    b1eVar.onError(th);
                    return;
                }
            } catch (Throwable th2) {
                ek8.a0(th2);
                b1eVar.onError(th2);
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0058, code lost:
    
        r9 = addAndGet(-r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(long r9) {
        /*
            r8 = this;
            java.util.Iterator r0 = r8.a
            b1e r1 = r8.o
            r2 = 0
        L6:
            r4 = r2
        L7:
            int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r6 == 0) goto L50
            boolean r6 = r8.b
            if (r6 == 0) goto L10
            return
        L10:
            java.lang.Object r6 = r0.next()     // Catch: java.lang.Throwable -> L48
            boolean r7 = r8.b
            if (r7 == 0) goto L19
            return
        L19:
            if (r6 != 0) goto L26
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = "Iterator.next() returned a null value"
            r8.<init>(r9)
            r1.onError(r8)
            return
        L26:
            r1.c(r6)
            boolean r6 = r8.b
            if (r6 == 0) goto L2e
            return
        L2e:
            boolean r6 = r0.hasNext()     // Catch: java.lang.Throwable -> L40
            if (r6 != 0) goto L3c
            boolean r8 = r8.b
            if (r8 != 0) goto L3b
            r1.b()
        L3b:
            return
        L3c:
            r6 = 1
            long r4 = r4 + r6
            goto L7
        L40:
            r8 = move-exception
            defpackage.ek8.a0(r8)
            r1.onError(r8)
            return
        L48:
            r8 = move-exception
            defpackage.ek8.a0(r8)
            r1.onError(r8)
            return
        L50:
            long r9 = r8.get()
            int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r6 != 0) goto L7
            long r9 = -r4
            long r9 = r8.addAndGet(r9)
            int r4 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r4 != 0) goto L6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn5.b(long):void");
    }

    @Override // defpackage.d1e
    public final void cancel() {
        this.b = true;
    }

    @Override // defpackage.xgd
    public final void clear() {
        this.a = null;
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        if (f1e.d(j) && z3d.b(this, j) == 0) {
            if (j == Long.MAX_VALUE) {
                a();
            } else {
                b(j);
            }
        }
    }

    @Override // defpackage.xgd
    public final boolean isEmpty() {
        Iterator it = this.a;
        if (it == null) {
            return true;
        }
        if (!this.c || it.hasNext()) {
            return false;
        }
        this.a = null;
        return true;
    }

    @Override // defpackage.xgd
    public final Object poll() {
        Iterator it = this.a;
        if (it == null) {
            return null;
        }
        if (!this.c) {
            this.c = true;
        } else if (!it.hasNext()) {
            return null;
        }
        Object next = this.a.next();
        Objects.requireNonNull(next, "Iterator.next() returned a null value");
        return next;
    }

    @Override // defpackage.yjb
    public final int q(int i) {
        return 1;
    }
}
