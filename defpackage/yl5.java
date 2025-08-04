package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class yl5 extends er3 {
    public final /* synthetic */ sc5 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl5(sc5 sc5Var, Continuation continuation) {
        super(continuation);
        this.X = sc5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.c(null, this);
    }
}
