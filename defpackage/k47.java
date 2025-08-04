package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k47 extends er3 {
    public String X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ l47 Z;
    public l47 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k47(l47 l47Var, Continuation continuation) {
        super(continuation);
        this.Z = l47Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
