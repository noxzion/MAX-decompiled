package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class t3c extends er3 {
    public z2c X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ y3c Z;
    public y3c o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3c(y3c y3cVar, Continuation continuation) {
        super(continuation);
        this.Z = y3cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return y3c.r(this.Z, null, 0L, null, this);
    }
}
