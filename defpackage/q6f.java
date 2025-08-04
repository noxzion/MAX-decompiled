package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q6f extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ r6f Y;
    public int Z;
    public r6f o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6f(r6f r6fVar, Continuation continuation) {
        super(continuation);
        this.Y = r6fVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.g(null, this);
    }
}
