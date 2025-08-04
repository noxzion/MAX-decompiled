package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class df2 extends er3 {
    public long X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ gf2 Z;
    public gf2 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df2(gf2 gf2Var, Continuation continuation) {
        super(continuation);
        this.Z = gf2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return gf2.r(this.Z, null, this);
    }
}
