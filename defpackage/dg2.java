package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dg2 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ah2 Y;
    public int Z;
    public ah2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg2(ah2 ah2Var, Continuation continuation) {
        super(continuation);
        this.Y = ah2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return ah2.q(this.Y, null, this);
    }
}
