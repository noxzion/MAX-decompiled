package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k86 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ l86 Y;
    public int Z;
    public l86 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k86(l86 l86Var, Continuation continuation) {
        super(continuation);
        this.Y = l86Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(0L, 0L, null, null, null, this);
    }
}
