package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qe2 extends er3 {
    public boolean X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ gf2 Z;
    public String o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe2(gf2 gf2Var, Continuation continuation) {
        super(continuation);
        this.Z = gf2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.z(0L, null, 0L, false, this);
    }
}
