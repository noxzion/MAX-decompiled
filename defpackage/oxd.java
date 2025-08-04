package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class oxd extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ sxd Y;
    public int Z;
    public sxd o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oxd(sxd sxdVar, Continuation continuation) {
        super(continuation);
        this.Y = sxdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return sxd.q(this.Y, null, null, this);
    }
}
