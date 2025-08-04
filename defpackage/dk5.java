package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dk5 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ek5 Y;
    public int Z;
    public ek5 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk5(ek5 ek5Var, Continuation continuation) {
        super(continuation);
        this.Y = ek5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
