package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yi2 extends er3 {
    public int A0;
    public Object X;
    public Object Y;
    public Object Z;
    public fj2 o;
    public long w0;
    public boolean x0;
    public /* synthetic */ Object y0;
    public final /* synthetic */ fj2 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi2(fj2 fj2Var, Continuation continuation) {
        super(continuation);
        this.z0 = fj2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.y0 = obj;
        this.A0 |= Integer.MIN_VALUE;
        return this.z0.c(null, this);
    }
}
