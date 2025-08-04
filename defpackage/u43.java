package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u43 extends er3 {
    public m43 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ a53 Z;
    public a53 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u43(a53 a53Var, Continuation continuation) {
        super(continuation);
        this.Z = a53Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return a53.a(this.Z, null, this);
    }
}
