package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class oj2 extends er3 {
    public long X;
    public long Y;
    public long Z;
    public pj2 o;
    public boolean w0;
    public /* synthetic */ Object x0;
    public final /* synthetic */ pj2 y0;
    public int z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj2(pj2 pj2Var, Continuation continuation) {
        super(continuation);
        this.y0 = pj2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.x0 = obj;
        this.z0 |= Integer.MIN_VALUE;
        return this.y0.a(0L, 0L, 0L, false, this);
    }
}
