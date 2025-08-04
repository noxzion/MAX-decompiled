package defpackage;

import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class bo5 extends AtomicInteger implements ko5, d1e {
    public long A0;
    public volatile boolean Z;
    public d1e a;
    public long b;
    public boolean w0;
    public final b1e x0;
    public final zn5 y0;
    public final d1e z0;
    public final boolean Y = false;
    public final AtomicReference c = new AtomicReference();
    public final AtomicLong o = new AtomicLong();
    public final AtomicLong X = new AtomicLong();

    public bo5(dzc dzcVar, azc azcVar, ao5 ao5Var) {
        this.x0 = dzcVar;
        this.y0 = azcVar;
        this.z0 = ao5Var;
    }

    public final void a() {
        if (getAndIncrement() != 0) {
            return;
        }
        d();
    }

    @Override // defpackage.b1e
    public final void b() {
        this.z0.cancel();
        this.x0.b();
    }

    @Override // defpackage.b1e
    public final void c(Object obj) {
        this.A0++;
        this.x0.c(obj);
    }

    @Override // defpackage.d1e
    public final void cancel() {
        if (!this.Z) {
            this.Z = true;
            a();
        }
        this.z0.cancel();
    }

    public final void d() {
        int iAddAndGet = 1;
        long jC = 0;
        d1e d1eVar = null;
        do {
            d1e d1eVar2 = (d1e) this.c.get();
            if (d1eVar2 != null) {
                d1eVar2 = (d1e) this.c.getAndSet(null);
            }
            long andSet = this.o.get();
            if (andSet != 0) {
                andSet = this.o.getAndSet(0L);
            }
            long andSet2 = this.X.get();
            if (andSet2 != 0) {
                andSet2 = this.X.getAndSet(0L);
            }
            d1e d1eVar3 = this.a;
            if (this.Z) {
                if (d1eVar3 != null) {
                    d1eVar3.cancel();
                    this.a = null;
                }
                if (d1eVar2 != null) {
                    d1eVar2.cancel();
                }
            } else {
                long jC2 = this.b;
                if (jC2 != Long.MAX_VALUE) {
                    jC2 = z3d.c(jC2, andSet);
                    if (jC2 != Long.MAX_VALUE) {
                        jC2 -= andSet2;
                        if (jC2 < 0) {
                            xs7.F(new ProtocolViolationException(us8.i(jC2, "More produced than requested: ")));
                            jC2 = 0;
                        }
                    }
                    this.b = jC2;
                }
                if (d1eVar2 != null) {
                    if (d1eVar3 != null && this.Y) {
                        d1eVar3.cancel();
                    }
                    this.a = d1eVar2;
                    if (jC2 != 0) {
                        jC = z3d.c(jC, jC2);
                        d1eVar = d1eVar2;
                    }
                } else if (d1eVar3 != null && andSet != 0) {
                    jC = z3d.c(jC, andSet);
                    d1eVar = d1eVar3;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jC != 0) {
            d1eVar.i(jC);
        }
    }

    @Override // defpackage.b1e
    public void e(d1e d1eVar) {
        f(d1eVar);
    }

    public final void f(d1e d1eVar) {
        if (this.Z) {
            d1eVar.cancel();
            return;
        }
        Objects.requireNonNull(d1eVar, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            d1e d1eVar2 = (d1e) this.c.getAndSet(d1eVar);
            if (d1eVar2 != null && this.Y) {
                d1eVar2.cancel();
            }
            a();
            return;
        }
        d1e d1eVar3 = this.a;
        if (d1eVar3 != null && this.Y) {
            d1eVar3.cancel();
        }
        this.a = d1eVar;
        long j = this.b;
        if (decrementAndGet() != 0) {
            d();
        }
        if (j != 0) {
            d1eVar.i(j);
        }
    }

    @Override // defpackage.d1e
    public final void i(long j) {
        if (!f1e.d(j) || this.w0) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            z3d.b(this.o, j);
            a();
            return;
        }
        long j2 = this.b;
        if (j2 != Long.MAX_VALUE) {
            long jC = z3d.c(j2, j);
            this.b = jC;
            if (jC == Long.MAX_VALUE) {
                this.w0 = true;
            }
        }
        d1e d1eVar = this.a;
        if (decrementAndGet() != 0) {
            d();
        }
        if (d1eVar != null) {
            d1eVar.i(j);
        }
    }

    @Override // defpackage.b1e
    public final void onError(Throwable th) {
        f(vw4.a);
        long j = this.A0;
        long j2 = 0;
        if (j != 0) {
            this.A0 = 0L;
            if (!this.w0) {
                if (get() == 0 && compareAndSet(0, 1)) {
                    long j3 = this.b;
                    if (j3 != Long.MAX_VALUE) {
                        long j4 = j3 - j;
                        if (j4 < 0) {
                            xs7.F(new ProtocolViolationException(us8.i(j4, "More produced than requested: ")));
                        } else {
                            j2 = j4;
                        }
                        this.b = j2;
                    }
                    if (decrementAndGet() != 0) {
                        d();
                    }
                } else {
                    z3d.b(this.X, j);
                    a();
                }
            }
        }
        this.z0.i(1L);
        this.y0.c(th);
    }
}
