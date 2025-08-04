package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ekc extends er3 {
    public final /* synthetic */ ikc X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ekc(ikc ikcVar, Continuation continuation) {
        super(continuation);
        this.X = ikcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.b(null, false, this);
    }
}
