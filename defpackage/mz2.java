package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class mz2 extends er3 {
    public Long X;
    public long Y;
    public /* synthetic */ Object Z;
    public oz2 o;
    public final /* synthetic */ oz2 w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz2(oz2 oz2Var, Continuation continuation) {
        super(continuation);
        this.w0 = oz2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.f(0L, null, this);
    }
}
