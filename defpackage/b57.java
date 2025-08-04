package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class b57 extends er3 {
    public Object X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ e57 Z;
    public Object o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b57(e57 e57Var, Continuation continuation) {
        super(continuation);
        this.Z = e57Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.d(null, this);
    }
}
