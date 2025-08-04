package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ql5 extends er3 {
    public int X;
    public final /* synthetic */ nl5 Y;
    public Object Z;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql5(nl5 nl5Var, Continuation continuation) {
        super(continuation);
        this.Y = nl5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.c(null, this);
    }
}
