package ru.ok.android.externcalls.sdk.rate.internal;

import defpackage.hhd;
import defpackage.n26;
import defpackage.u26;
import defpackage.x26;
import kotlin.Metadata;
import ru.ok.android.externcalls.sdk.rate.RateHint;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes2.dex */
public /* synthetic */ class RateManagerImpl$rttTrigger$1 implements RateHintCollection, u26 {
    final /* synthetic */ RateManagerImpl $tmp0;

    public RateManagerImpl$rttTrigger$1(RateManagerImpl rateManagerImpl) {
        this.$tmp0 = rateManagerImpl;
    }

    @Override // ru.ok.android.externcalls.sdk.rate.internal.RateHintCollection
    public final void addRateHint(RateHint rateHint) {
        this.$tmp0.addRateHint(rateHint);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof RateHintCollection) && (obj instanceof u26)) {
            return hhd.f(getFunctionDelegate(), ((u26) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.u26
    public final n26 getFunctionDelegate() {
        return new x26(1, 0, RateManagerImpl.class, this.$tmp0, "addRateHint", "addRateHint(Lru/ok/android/externcalls/sdk/rate/RateHint;)V");
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
