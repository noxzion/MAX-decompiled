package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vq2 extends er3 {
    public i7c X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ kr2 Z;
    public kr2 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq2(kr2 kr2Var, Continuation continuation) {
        super(continuation);
        this.Z = kr2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return kr2.b(this.Z, null, this);
    }
}
