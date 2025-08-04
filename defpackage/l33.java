package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l33 extends er3 {
    public final /* synthetic */ m33 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l33(m33 m33Var, Continuation continuation) {
        super(continuation);
        this.X = m33Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.a(null, this);
    }
}
