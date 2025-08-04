package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hvd extends er3 {
    public final /* synthetic */ kvd X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hvd(kvd kvdVar, Continuation continuation) {
        super(continuation);
        this.X = kvdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.a(0L, this);
    }
}
