package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class bv5 extends er3 {
    public cv5 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ cv5 Z;
    public boolean o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv5(cv5 cv5Var, Continuation continuation) {
        super(continuation);
        this.Z = cv5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.b(0, 0L, false, this);
    }
}
