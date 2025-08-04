package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class sm5 extends er3 {
    public int X;
    public final /* synthetic */ v11 Y;
    public v11 Z;
    public /* synthetic */ Object o;
    public rj5 w0;
    public l7c x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm5(v11 v11Var, Continuation continuation) {
        super(continuation);
        this.Y = v11Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.c(null, this);
    }
}
