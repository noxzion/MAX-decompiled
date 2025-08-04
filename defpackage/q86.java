package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q86 extends er3 {
    public final /* synthetic */ s86 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q86(s86 s86Var, Continuation continuation) {
        super(continuation);
        this.X = s86Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return s86.e(this.X, 0L, null, this);
    }
}
