package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yz6 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ a07 Y;
    public int Z;
    public a07 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yz6(a07 a07Var, Continuation continuation) {
        super(continuation);
        this.Y = a07Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(this);
    }
}
