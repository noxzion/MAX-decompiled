package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z02 extends er3 {
    public Object X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ t02 Z;
    public t02 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z02(t02 t02Var, Continuation continuation) {
        super(continuation);
        this.Z = t02Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
