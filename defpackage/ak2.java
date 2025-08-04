package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ak2 extends er3 {
    public int X;
    public final /* synthetic */ bk2 Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak2(bk2 bk2Var, Continuation continuation) {
        super(continuation);
        this.Y = bk2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
