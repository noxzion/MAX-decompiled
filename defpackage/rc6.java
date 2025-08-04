package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rc6 extends er3 {
    public final /* synthetic */ tc6 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc6(tc6 tc6Var, Continuation continuation) {
        super(continuation);
        this.X = tc6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.b(null, this);
    }
}
