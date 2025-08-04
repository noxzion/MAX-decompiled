package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class wdd extends er3 {
    public i22 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ydd Z;
    public ydd o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wdd(ydd yddVar, Continuation continuation) {
        super(continuation);
        this.Z = yddVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return ydd.b(this.Z, null, this);
    }
}
