package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ul5 extends er3 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ vl5 Z;
    public vl5 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul5(vl5 vl5Var, Continuation continuation) {
        super(continuation);
        this.Z = vl5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
