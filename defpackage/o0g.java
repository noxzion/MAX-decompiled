package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class o0g implements ima {
    public final /* synthetic */ lp a;
    public final /* synthetic */ vde b;
    public final /* synthetic */ lk9 c;

    public o0g(BasePendingResult basePendingResult, vde vdeVar, lk9 lk9Var) {
        this.a = basePendingResult;
        this.b = vdeVar;
        this.c = lk9Var;
    }

    @Override // defpackage.ima
    public final void a(Status status) {
        occ occVar;
        if (status.a > 0) {
            this.b.a(e07.s(status));
            return;
        }
        lp lpVar = this.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        BasePendingResult basePendingResult = (BasePendingResult) lpVar;
        a24.q("Result has already been consumed.", !basePendingResult.p);
        try {
            if (!basePendingResult.k.await(0L, timeUnit)) {
                basePendingResult.Z(Status.w0);
            }
        } catch (InterruptedException unused) {
            basePendingResult.Z(Status.Y);
        }
        a24.q("Result is not ready.", basePendingResult.a0());
        synchronized (basePendingResult.j) {
            a24.q("Result has already been consumed.", !basePendingResult.p);
            a24.q("Result is not ready.", basePendingResult.a0());
            occVar = basePendingResult.n;
            basePendingResult.n = null;
            basePendingResult.p = true;
        }
        hr1.r(basePendingResult.m.getAndSet(null));
        a24.o(occVar);
        this.b.b(this.c.c(occVar));
    }
}
