package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class nk8 extends er3 {
    public Object X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ pk8 Z;
    public pk8 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk8(pk8 pk8Var, Continuation continuation) {
        super(continuation);
        this.Z = pk8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return pk8.b(this.Z, this);
    }
}
