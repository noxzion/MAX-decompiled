package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class jr9 extends er3 {
    public final /* synthetic */ mr9 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr9(mr9 mr9Var, Continuation continuation) {
        super(continuation);
        this.X = mr9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.h(null, this);
    }
}
