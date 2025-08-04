package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class bx5 extends xje {
    public xje e;

    public bx5(xje xjeVar) {
        this.e = xjeVar;
    }

    @Override // defpackage.xje
    public final xje a() {
        return this.e.a();
    }

    @Override // defpackage.xje
    public final xje b() {
        return this.e.b();
    }

    @Override // defpackage.xje
    public final long c() {
        return this.e.c();
    }

    @Override // defpackage.xje
    public final xje d(long j) {
        return this.e.d(j);
    }

    @Override // defpackage.xje
    public final boolean e() {
        return this.e.e();
    }

    @Override // defpackage.xje
    public final void f() throws InterruptedIOException {
        this.e.f();
    }

    @Override // defpackage.xje
    public final xje g(long j, TimeUnit timeUnit) {
        return this.e.g(j, timeUnit);
    }

    @Override // defpackage.xje
    public final long h() {
        return this.e.h();
    }
}
