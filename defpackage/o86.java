package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o86 extends er3 {
    public String X;
    public long Y;
    public /* synthetic */ Object Z;
    public Object o;
    public final /* synthetic */ p86 w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o86(p86 p86Var, Continuation continuation) {
        super(continuation);
        this.w0 = p86Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.a(0L, null, null, this);
    }
}
