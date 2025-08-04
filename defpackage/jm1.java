package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jm1 extends er3 {
    public final /* synthetic */ km1 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm1(km1 km1Var, Continuation continuation) {
        super(continuation);
        this.X = km1Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.a(0L, this);
    }
}
