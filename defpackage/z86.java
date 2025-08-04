package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z86 extends er3 {
    public fj0 X;
    public long Y;
    public /* synthetic */ Object Z;
    public b96 o;
    public final /* synthetic */ b96 w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z86(b96 b96Var, Continuation continuation) {
        super(continuation);
        this.w0 = b96Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.a(0L, null, this);
    }
}
