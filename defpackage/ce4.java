package defpackage;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class ce4 extends n3 implements ScheduledFuture {
    public final ScheduledFuture w0;

    public ce4(be4 be4Var) {
        this.w0 = be4Var.b(new c9(9, this));
    }

    @Override // defpackage.n3
    public final void b() {
        ScheduledFuture scheduledFuture = this.w0;
        Object obj = this.a;
        scheduledFuture.cancel((obj instanceof h3) && ((h3) obj).a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.w0.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.w0.getDelay(timeUnit);
    }
}
