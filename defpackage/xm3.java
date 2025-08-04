package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xm3 extends er3 {
    public final /* synthetic */ ym3 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm3(ym3 ym3Var, Continuation continuation) {
        super(continuation);
        this.X = ym3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.t(this);
    }
}
