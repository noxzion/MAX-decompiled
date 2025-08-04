package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class er9 extends er3 {
    public final /* synthetic */ mr9 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er9(mr9 mr9Var, Continuation continuation) {
        super(continuation);
        this.X = mr9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return mr9.a(this.X, null, this);
    }
}
