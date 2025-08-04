package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class mk7 extends er3 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ok7 Z;
    public ok7 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk7(ok7 ok7Var, Continuation continuation) {
        super(continuation);
        this.Z = ok7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.e(0L, this);
    }
}
