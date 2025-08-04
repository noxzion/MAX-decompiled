package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gm9 extends er3 {
    public long X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ km9 Z;
    public km9 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm9(km9 km9Var, Continuation continuation) {
        super(continuation);
        this.Z = km9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.c(0L, this);
    }
}
