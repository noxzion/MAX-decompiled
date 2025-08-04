package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hv extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ fw Y;
    public int Z;
    public fw o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv(fw fwVar, Continuation continuation) {
        super(continuation);
        this.Y = fwVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return fw.c(this.Y, null, 0L, this);
    }
}
