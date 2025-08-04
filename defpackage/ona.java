package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ona extends er3 {
    public final /* synthetic */ pna X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ona(pna pnaVar, Continuation continuation) {
        super(continuation);
        this.X = pnaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        this.X.c(null, this);
        return pu3.a;
    }
}
