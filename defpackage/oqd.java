package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class oqd extends er3 {
    public final /* synthetic */ of9 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oqd(of9 of9Var, Continuation continuation) {
        super(continuation);
        this.X = of9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.c(0, this);
    }
}
