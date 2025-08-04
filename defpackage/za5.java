package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class za5 extends er3 {
    public final /* synthetic */ ab5 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za5(ab5 ab5Var, Continuation continuation) {
        super(continuation);
        this.X = ab5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return ab5.q(this.X, null, this);
    }
}
