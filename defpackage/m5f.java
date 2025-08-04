package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m5f extends er3 {
    public i22 X;
    public Object Y;
    public o10 Z;
    public u5f o;
    public /* synthetic */ Object w0;
    public final /* synthetic */ u5f x0;
    public int y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5f(u5f u5fVar, Continuation continuation) {
        super(continuation);
        this.x0 = u5fVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.w0 = obj;
        this.y0 |= Integer.MIN_VALUE;
        return this.x0.a(null, null, this);
    }
}
