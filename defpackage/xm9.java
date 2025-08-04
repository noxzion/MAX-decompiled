package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xm9 extends er3 {
    public tf3 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ zm9 Z;
    public zm9 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm9(zm9 zm9Var, Continuation continuation) {
        super(continuation);
        this.Z = zm9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.c(null, this);
    }
}
