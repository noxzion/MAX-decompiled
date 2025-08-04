package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ts0 extends er3 {
    public final /* synthetic */ us0 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts0(us0 us0Var, Continuation continuation) {
        super(continuation);
        this.X = us0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        Object objD = this.X.D(null, 0, 0L, this);
        return objD == pu3.a ? objD : new m12(objD);
    }
}
