package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xl5 extends er3 {
    public int X;
    public rj5 Y;
    public final /* synthetic */ bk5 Z;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl5(bk5 bk5Var, Continuation continuation) {
        super(continuation);
        this.Z = bk5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
