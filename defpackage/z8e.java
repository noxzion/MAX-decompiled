package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.vendor.SystemServicesManager$PushTokenGeneratedListener;

/* loaded from: classes2.dex */
public final class z8e extends er3 {
    public SystemServicesManager$PushTokenGeneratedListener X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ b9e Z;
    public b9e o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8e(b9e b9eVar, Continuation continuation) {
        super(continuation);
        this.Z = b9eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.e(null, this);
    }
}
