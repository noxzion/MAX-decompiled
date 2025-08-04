package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z60 extends er3 {
    public final /* synthetic */ a70 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z60(a70 a70Var, Continuation continuation) {
        super(continuation);
        this.X = a70Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.a(null, this);
    }
}
