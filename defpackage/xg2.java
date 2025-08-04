package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xg2 extends er3 {
    public int X;
    public final /* synthetic */ ug2 Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg2(ug2 ug2Var, Continuation continuation) {
        super(continuation);
        this.Y = ug2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
