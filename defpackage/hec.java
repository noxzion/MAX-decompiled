package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hec extends er3 {
    public Object X;
    public uo8 Y;
    public uo8 Z;
    public Object o;
    public /* synthetic */ Object w0;
    public final /* synthetic */ nec x0;
    public int y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hec(nec necVar, Continuation continuation) {
        super(continuation);
        this.x0 = necVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.w0 = obj;
        this.y0 |= Integer.MIN_VALUE;
        return this.x0.h(null, this);
    }
}
