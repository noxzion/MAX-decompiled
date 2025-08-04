package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fv extends er3 {
    public final /* synthetic */ fw X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv(fw fwVar, Continuation continuation) {
        super(continuation);
        this.X = fwVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return fw.b(this.X, null, 0L, this);
    }
}
