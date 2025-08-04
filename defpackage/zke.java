package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zke extends er3 {
    public mu0 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ cle Z;
    public cle o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zke(cle cleVar, Continuation continuation) {
        super(continuation);
        this.Z = cleVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.n(null, this);
    }
}
