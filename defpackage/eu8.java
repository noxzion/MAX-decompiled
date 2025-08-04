package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class eu8 extends er3 {
    public vo8 X;
    public boolean Y;
    public int Z;
    public Object o;
    public /* synthetic */ Object w0;
    public final /* synthetic */ nu8 x0;
    public int y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eu8(nu8 nu8Var, Continuation continuation) {
        super(continuation);
        this.x0 = nu8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.w0 = obj;
        this.y0 |= Integer.MIN_VALUE;
        return this.x0.x(null, false, this);
    }
}
