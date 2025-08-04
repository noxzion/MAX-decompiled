package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class cx7 extends AtomicInteger implements wx7, d1e {
    public final ay7[] X;
    public int Y;
    public long Z;
    public final b1e a;
    public final AtomicLong b = new AtomicLong();
    public final bw1 o = new bw1(2);
    public final AtomicReference c = new AtomicReference(ap9.a);

    public cx7(b1e b1eVar, ay7[] ay7VarArr) {
        this.a = b1eVar;
        this.X = ay7VarArr;
    }

    @Override // defpackage.wx7
    public final void a(Object obj) {
        this.c.lazySet(obj);
        c();
    }

    @Override // defpackage.wx7
    public final void b() {
        this.c.lazySet(ap9.a);
        c();
    }

    public final void c() {
        if (getAndIncrement() != 0) {
            return;
        }
        AtomicReference atomicReference = this.c;
        do {
            bw1 bw1Var = this.o;
            if (bw1Var.h()) {
                atomicReference.lazySet(null);
                return;
            }
            Object obj = atomicReference.get();
            if (obj != null) {
                ap9 ap9Var = ap9.a;
                b1e b1eVar = this.a;
                if (obj != ap9Var) {
                    long j = this.Z;
                    if (j != this.b.get()) {
                        this.Z = j + 1;
                        atomicReference.lazySet(null);
                        b1eVar.c(obj);
                    }
                } else {
                    atomicReference.lazySet(null);
                }
                if (!bw1Var.h()) {
                    int i = this.Y;
                    ay7[] ay7VarArr = this.X;
                    if (i == ay7VarArr.length) {
                        b1eVar.b();
                        return;
                    } else {
                        this.Y = i + 1;
                        ay7VarArr[i].a(this);
                    }
                }
            }
        } while (decrementAndGet() != 0);
    }

    @Override // defpackage.d1e
    public final void cancel() {
        bw1 bw1Var = this.o;
        bw1Var.getClass();
        bj4.a(bw1Var);
    }

    @Override // defpackage.wx7
    public final void d(xi4 xi4Var) {
        bw1 bw1Var = this.o;
        bw1Var.getClass();
        bj4.c(bw1Var, xi4Var);
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        if (f1e.d(j)) {
            z3d.b(this.b, j);
            c();
        }
    }

    @Override // defpackage.wx7
    public final void onError(Throwable th) {
        this.a.onError(th);
    }
}
