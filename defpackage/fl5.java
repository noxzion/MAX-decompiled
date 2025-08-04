package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class fl5 extends er3 {
    public int X;
    public final /* synthetic */ gl5 Y;
    public Object Z;
    public /* synthetic */ Object o;
    public rj5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl5(gl5 gl5Var, Continuation continuation) {
        super(continuation);
        this.Y = gl5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.c(null, this);
    }
}
