package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x5e extends er3 {
    public int X;
    public final /* synthetic */ of9 Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5e(of9 of9Var, Continuation continuation) {
        super(continuation);
        this.Y = of9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
