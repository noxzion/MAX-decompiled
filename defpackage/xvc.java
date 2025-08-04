package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xvc extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ yvc Y;
    public int Z;
    public yvc o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xvc(yvc yvcVar, Continuation continuation) {
        super(continuation);
        this.Y = yvcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.d(this);
    }
}
