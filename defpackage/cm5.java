package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class cm5 extends er3 {
    public /* synthetic */ Object X;
    public int Y;
    public final /* synthetic */ dm5 Z;
    public dm5 o;
    public Object w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cm5(dm5 dm5Var, Continuation continuation) {
        super(continuation);
        this.Z = dm5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
