package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fc5 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ hc5 Y;
    public int Z;
    public hc5 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc5(hc5 hc5Var, Continuation continuation) {
        super(continuation);
        this.Y = hc5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(0L, 0L, null, null, null, 0, this);
    }
}
