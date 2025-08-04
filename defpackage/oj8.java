package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class oj8 extends er3 {
    public final /* synthetic */ uj8 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj8(uj8 uj8Var, Continuation continuation) {
        super(continuation);
        this.X = uj8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.r(null, this);
    }
}
