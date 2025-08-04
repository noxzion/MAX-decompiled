package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vke extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ cle Y;
    public int Z;
    public cle o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vke(cle cleVar, Continuation continuation) {
        super(continuation);
        this.Y = cleVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.i(this);
    }
}
