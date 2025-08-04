package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gc5 extends er3 {
    public String X;
    public String Y;
    public long Z;
    public hc5 o;
    public long w0;
    public /* synthetic */ Object x0;
    public final /* synthetic */ hc5 y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc5(hc5 hc5Var, Continuation continuation) {
        super(continuation);
        this.y0 = hc5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.x0 = obj;
        this.z0 |= Integer.MIN_VALUE;
        return this.y0.c(0L, 0L, 0L, null, null, this);
    }
}
