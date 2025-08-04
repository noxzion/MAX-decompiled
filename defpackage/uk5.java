package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class uk5 extends er3 {
    public int X;
    public final /* synthetic */ tj5 Y;
    public tj5 Z;
    public /* synthetic */ Object o;
    public rj5 w0;
    public int x0;
    public int y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk5(tj5 tj5Var, Continuation continuation) {
        super(continuation);
        this.Y = tj5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.c(null, this);
    }
}
