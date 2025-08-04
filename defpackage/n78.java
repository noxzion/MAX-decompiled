package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class n78 extends er3 {
    public final /* synthetic */ r78 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n78(r78 r78Var, Continuation continuation) {
        super(continuation);
        this.X = r78Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.b(null, null, null, this);
    }
}
