package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class v3c extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ y3c Y;
    public int Z;
    public y3c o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3c(y3c y3cVar, Continuation continuation) {
        super(continuation);
        this.Y = y3cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return y3c.s(this.Y, 0L, this);
    }
}
