package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class qt2 extends er3 {
    public int X;
    public final /* synthetic */ t02 Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt2(t02 t02Var, Continuation continuation) {
        super(continuation);
        this.Y = t02Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
