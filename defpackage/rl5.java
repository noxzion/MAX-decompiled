package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class rl5 extends er3 {
    public final /* synthetic */ bk2 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl5(bk2 bk2Var, Continuation continuation) {
        super(continuation);
        this.X = bk2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.a(null, this);
    }
}
