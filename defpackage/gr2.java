package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class gr2 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ir2 Y;
    public int Z;
    public ir2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr2(ir2 ir2Var, Continuation continuation) {
        super(continuation);
        this.Y = ir2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        this.Y.c(null, this);
        return pu3.a;
    }
}
