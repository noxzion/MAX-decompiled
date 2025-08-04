package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* loaded from: classes.dex */
public final class g0g extends BasePendingResult {
    public final occ t;

    public g0g(Status status) {
        super(null);
        this.t = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final occ Y(Status status) {
        return this.t;
    }
}
