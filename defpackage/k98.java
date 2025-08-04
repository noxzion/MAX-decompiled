package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k98 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ n98 Y;
    public int Z;
    public n98 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k98(n98 n98Var, Continuation continuation) {
        super(continuation);
        this.Y = n98Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return n98.q(this.Y, null, null, this);
    }
}
