package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zra extends er3 {
    public int X;
    public final /* synthetic */ of9 Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zra(of9 of9Var, Continuation continuation) {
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
