package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u11 extends er3 {
    public int X;
    public rj5 Y;
    public final /* synthetic */ a40 Z;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u11(a40 a40Var, Continuation continuation) {
        super(continuation);
        this.Z = a40Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
