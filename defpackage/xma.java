package defpackage;

import androidx.work.WorkRequest;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class xma extends WorkRequest.Builder {
    public xma(Class cls, long j, TimeUnit timeUnit) {
        super(cls);
        ztf workSpec = getWorkSpec();
        long millis = timeUnit.toMillis(j);
        workSpec.getClass();
        String str = ztf.u;
        if (millis < 900000) {
            a24.B().k0(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        long jH = gwf.h(millis, 900000L);
        long jH2 = gwf.h(millis, 900000L);
        if (jH < 900000) {
            a24.B().k0(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        workSpec.h = gwf.h(jH, 900000L);
        if (jH2 < 300000) {
            a24.B().k0(str, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (jH2 > workSpec.h) {
            a24.B().k0(str, "Flex duration greater than interval duration; Changed to " + jH);
        }
        workSpec.i = gwf.k(jH2, 300000L, workSpec.h);
    }

    @Override // androidx.work.WorkRequest.Builder
    public final WorkRequest buildInternal$work_runtime_release() {
        if (getBackoffCriteriaSet() && getWorkSpec().j.c) {
            throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job".toString());
        }
        if (!getWorkSpec().q) {
            return new yma(getId(), getWorkSpec(), getTags$work_runtime_release());
        }
        throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited".toString());
    }

    @Override // androidx.work.WorkRequest.Builder
    public final WorkRequest.Builder getThisObject$work_runtime_release() {
        return this;
    }
}
