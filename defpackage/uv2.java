package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class uv2 extends er3 {
    public long X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ aw2 Z;
    public aw2 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv2(aw2 aw2Var, Continuation continuation) {
        super(continuation);
        this.Z = aw2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.k(0L, this);
    }
}
