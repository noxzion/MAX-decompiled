package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ol5 extends er3 {
    public final /* synthetic */ h42 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ol5(h42 h42Var, Continuation continuation) {
        super(continuation);
        this.X = h42Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.a(null, this);
    }
}
