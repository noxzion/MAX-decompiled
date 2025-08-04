package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yk8 extends er3 {
    public cl8 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ cl8 Z;
    public cl8 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk8(cl8 cl8Var, Continuation continuation) {
        super(continuation);
        this.Z = cl8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.x(this);
    }
}
