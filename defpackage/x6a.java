package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x6a extends er3 {
    public final /* synthetic */ y6a X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6a(y6a y6aVar, Continuation continuation) {
        super(continuation);
        this.X = y6aVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.a(0L, null, this);
    }
}
