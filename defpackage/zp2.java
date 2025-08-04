package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zp2 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ aq2 Y;
    public int Z;
    public aq2 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp2(aq2 aq2Var, Continuation continuation) {
        super(continuation);
        this.Y = aq2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
