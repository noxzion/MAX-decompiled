package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class br8 extends er3 {
    public vo8 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ cr8 Z;
    public cr8 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br8(cr8 cr8Var, Continuation continuation) {
        super(continuation);
        this.Z = cr8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(0L, this);
    }
}
