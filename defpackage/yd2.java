package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class yd2 extends er3 {
    public long X;
    public long Y;
    public int Z;
    public zd2 o;
    public /* synthetic */ Object w0;
    public final /* synthetic */ zd2 x0;
    public int y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd2(zd2 zd2Var, Continuation continuation) {
        super(continuation);
        this.x0 = zd2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.w0 = obj;
        this.y0 |= Integer.MIN_VALUE;
        return this.x0.b(0, 0L, 0L, this);
    }
}
