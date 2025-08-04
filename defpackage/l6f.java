package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l6f extends er3 {
    public final /* synthetic */ r6f X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6f(r6f r6fVar, Continuation continuation) {
        super(continuation);
        this.X = r6fVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.f(0L, this);
    }
}
