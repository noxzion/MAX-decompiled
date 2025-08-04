package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class gz5 implements rm0 {
    public int a;
    public e13 b;

    public gz5(int i, e13 e13Var) {
        this.b = e13Var;
        this.a = i;
    }

    public synchronized void a() {
        e13.S(this.b);
        this.b = null;
        this.a = -1;
    }

    @Override // defpackage.rm0
    public synchronized void clear() {
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    @Override // defpackage.rm0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean p(int r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.a     // Catch: java.lang.Throwable -> Lf
            if (r2 != r0) goto L11
            e13 r2 = r1.b     // Catch: java.lang.Throwable -> Lf
            boolean r2 = defpackage.e13.n0(r2)     // Catch: java.lang.Throwable -> Lf
            if (r2 == 0) goto L11
            r2 = 1
            goto L12
        Lf:
            r2 = move-exception
            goto L14
        L11:
            r2 = 0
        L12:
            monitor-exit(r1)
            return r2
        L14:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gz5.p(int):boolean");
    }

    @Override // defpackage.rm0
    public synchronized e13 q() {
        return e13.o(this.b);
    }

    @Override // defpackage.rm0
    public synchronized void r(int i, e13 e13Var) {
        try {
            if (this.b != null) {
                Object objE0 = e13Var.e0();
                e13 e13Var2 = this.b;
                if (objE0.equals(e13Var2 != null ? (Bitmap) e13Var2.e0() : null)) {
                    return;
                }
            }
            e13.S(this.b);
            this.b = e13.o(e13Var);
            this.a = i;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.rm0
    public void s(int i, e13 e13Var) {
    }

    @Override // defpackage.rm0
    public synchronized e13 u() {
        try {
        } finally {
            a();
        }
        return e13.o(this.b);
    }

    @Override // defpackage.rm0
    public synchronized e13 v(int i) {
        return this.a == i ? e13.o(this.b) : null;
    }
}
