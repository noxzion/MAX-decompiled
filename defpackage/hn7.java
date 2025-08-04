package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hn7 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ in7 Y;
    public int Z;
    public in7 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn7(in7 in7Var, Continuation continuation) {
        super(continuation);
        this.Y = in7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.f(false, this);
    }
}
