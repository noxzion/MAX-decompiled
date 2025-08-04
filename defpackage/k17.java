package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k17 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ r17 Y;
    public int Z;
    public Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k17(r17 r17Var, Continuation continuation) {
        super(continuation);
        this.Y = r17Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return r17.q(this.Y, null, null, this);
    }
}
