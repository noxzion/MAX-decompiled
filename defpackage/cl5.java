package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.TimeoutCancellationException;

/* loaded from: classes.dex */
public final class cl5 extends l5e implements u16 {
    public final /* synthetic */ long X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl5(long j, Continuation continuation) {
        super(1, continuation);
        this.X = j;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        new cl5(this.X, (Continuation) obj).o(jue.a);
        throw null;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        throw new TimeoutCancellationException("Timed out waiting for " + ((Object) zp4.j(this.X)), null);
    }
}
