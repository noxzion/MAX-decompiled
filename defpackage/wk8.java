package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wk8 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ cl8 Y;
    public int Z;
    public cl8 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk8(cl8 cl8Var, Continuation continuation) {
        super(continuation);
        this.Y = cl8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return cl8.s(this.Y, null, this);
    }
}
