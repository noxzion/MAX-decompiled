package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class fj4 extends er3 {
    public final /* synthetic */ a40 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj4(a40 a40Var, Continuation continuation) {
        super(continuation);
        this.X = a40Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.a(null, this);
    }
}
