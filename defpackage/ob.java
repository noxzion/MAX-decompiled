package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ob extends er3 {
    public Object X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ qb Z;
    public qb o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob(qb qbVar, Continuation continuation) {
        super(continuation);
        this.Z = qbVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return qb.a(this.Z, this);
    }
}
