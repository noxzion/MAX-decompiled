package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class d70 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ e70 Y;
    public int Z;
    public e70 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d70(e70 e70Var, Continuation continuation) {
        super(continuation);
        this.Y = e70Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(null, null, this);
    }
}
