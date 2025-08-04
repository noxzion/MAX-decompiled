package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t76 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ u76 Y;
    public int Z;
    public Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t76(u76 u76Var, Continuation continuation) {
        super(continuation);
        this.Y = u76Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
