package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q76 extends er3 {
    public long X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ s76 Z;
    public s76 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q76(s76 s76Var, Continuation continuation) {
        super(continuation);
        this.Z = s76Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(0L, false, this);
    }
}
