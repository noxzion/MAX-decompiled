package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zg3 extends er3 {
    public final /* synthetic */ bh3 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg3(bh3 bh3Var, Continuation continuation) {
        super(continuation);
        this.X = bh3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return bh3.q(this.X, 0, this);
    }
}
