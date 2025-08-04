package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class f86 extends er3 {
    public long X;
    public long Y;
    public /* synthetic */ Object Z;
    public xm8 o;
    public final /* synthetic */ g86 w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f86(g86 g86Var, Continuation continuation) {
        super(continuation);
        this.w0 = g86Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return g86.a(this.w0, null, null, this);
    }
}
