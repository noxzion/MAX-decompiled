package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x43 extends er3 {
    public qn2 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ a53 Z;
    public a53 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x43(a53 a53Var, Continuation continuation) {
        super(continuation);
        this.Z = a53Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return a53.b(this.Z, this);
    }
}
