package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o0 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ djc Y;
    public int Z;
    public zic o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(djc djcVar, Continuation continuation) {
        super(continuation);
        this.Y = djcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.c(null, this);
    }
}
