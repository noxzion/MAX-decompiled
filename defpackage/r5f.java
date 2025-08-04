package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r5f extends er3 {
    public b6f X;
    public h5f Y;
    public vo8 Z;
    public u5f o;
    public long w0;
    public /* synthetic */ Object x0;
    public final /* synthetic */ u5f y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5f(u5f u5fVar, Continuation continuation) {
        super(continuation);
        this.y0 = u5fVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.x0 = obj;
        this.z0 |= Integer.MIN_VALUE;
        return this.y0.c(null, 0L, null, this);
    }
}
