package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ml5 extends er3 {
    public int X;
    public final /* synthetic */ bc Y;
    public bc Z;
    public /* synthetic */ Object o;
    public rj5 w0;
    public Throwable x0;
    public long y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml5(bc bcVar, Continuation continuation) {
        super(continuation);
        this.Y = bcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.c(null, this);
    }
}
