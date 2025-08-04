package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class hv9 extends jv9 {
    public final AtomicInteger w0;

    public hv9(zyc zycVar, long j, TimeUnit timeUnit, qmc qmcVar) {
        super(zycVar, j, timeUnit, qmcVar);
        this.w0 = new AtomicInteger(1);
    }

    @Override // defpackage.jv9
    public final void a() {
        e();
        if (this.w0.decrementAndGet() == 0) {
            this.a.b();
        }
    }

    @Override // defpackage.jv9, java.lang.Runnable
    public final void run() {
        AtomicInteger atomicInteger = this.w0;
        if (atomicInteger.incrementAndGet() == 2) {
            e();
            if (atomicInteger.decrementAndGet() == 0) {
                this.a.b();
            }
        }
    }
}
