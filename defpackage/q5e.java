package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class q5e extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ h6e Y;
    public int Z;
    public wve o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5e(h6e h6eVar, Continuation continuation) {
        super(continuation);
        this.Y = h6eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return h6e.b(this.Y, null, this);
    }
}
