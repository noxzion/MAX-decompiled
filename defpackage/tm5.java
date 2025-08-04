package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class tm5 extends er3 {
    public l7c X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ a40 Z;
    public a40 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tm5(a40 a40Var, Continuation continuation) {
        super(continuation);
        this.Z = a40Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
