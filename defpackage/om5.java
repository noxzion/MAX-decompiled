package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class om5 extends er3 {
    public int X;
    public final /* synthetic */ nl5 Y;
    public rj5 Z;
    public /* synthetic */ Object o;
    public l7c w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public om5(nl5 nl5Var, Continuation continuation) {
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
