package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wg9 extends er3 {
    public tc9 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ xg9 Z;
    public xg9 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg9(xg9 xg9Var, Continuation continuation) {
        super(continuation);
        this.Z = xg9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return xg9.a(this.Z, this);
    }
}
