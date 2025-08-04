package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class n7b extends er3 {
    public int X;
    public final /* synthetic */ l7b Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7b(l7b l7bVar, Continuation continuation) {
        super(continuation);
        this.Y = l7bVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
