package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xb0 extends er3 {
    public pi2 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ zb0 Z;
    public zb0 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb0(zb0 zb0Var, Continuation continuation) {
        super(continuation);
        this.Z = zb0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
