package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u19 extends er3 {
    public int X;
    public int Y;
    public /* synthetic */ Object Z;
    public x19 o;
    public final /* synthetic */ x19 w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u19(x19 x19Var, Continuation continuation) {
        super(continuation);
        this.w0 = x19Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.l(null, this);
    }
}
