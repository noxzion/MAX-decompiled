package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hk5 extends er3 {
    public int X;
    public final /* synthetic */ sc5 Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk5(sc5 sc5Var, Continuation continuation) {
        super(continuation);
        this.Y = sc5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
