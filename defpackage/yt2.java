package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class yt2 extends er3 {
    public int X;
    public final /* synthetic */ mt2 Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt2(mt2 mt2Var, Continuation continuation) {
        super(continuation);
        this.Y = mt2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
