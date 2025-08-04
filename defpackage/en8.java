package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class en8 extends er3 {
    public long X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ gn8 Z;
    public gn8 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en8(gn8 gn8Var, Continuation continuation) {
        super(continuation);
        this.Z = gn8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.d(0L, this);
    }
}
