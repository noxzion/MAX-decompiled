package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class mve extends er3 {
    public long X;
    public long Y;
    public /* synthetic */ Object Z;
    public nve o;
    public final /* synthetic */ nve w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mve(nve nveVar, Continuation continuation) {
        super(continuation);
        this.w0 = nveVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.a(0L, 0L, null, null, this);
    }
}
