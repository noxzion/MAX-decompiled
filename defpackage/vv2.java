package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vv2 extends er3 {
    public final /* synthetic */ aw2 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv2(aw2 aw2Var, Continuation continuation) {
        super(continuation);
        this.X = aw2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.p(null, this);
    }
}
