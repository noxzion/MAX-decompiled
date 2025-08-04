package ru.ok.android.externcalls.sdk.utils.cancelable;

import defpackage.r34;
import defpackage.xi4;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lxi4;", "Lru/ok/android/externcalls/sdk/utils/cancelable/Cancelable;", "toCancelable", "(Lxi4;)Lru/ok/android/externcalls/sdk/utils/cancelable/Cancelable;", "calls-sdk_release"}, k = 2, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class DisposableCancelableKt {
    public static final Cancelable toCancelable(xi4 xi4Var) {
        return new r34(5, xi4Var);
    }
}
