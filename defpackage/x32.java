package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x32 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ o42 Y;
    public int Z;
    public o42 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x32(o42 o42Var, Continuation continuation) {
        super(continuation);
        this.Y = o42Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.n(this);
    }
}
