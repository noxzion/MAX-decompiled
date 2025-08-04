package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zq extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ dr Y;
    public int Z;
    public dr o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq(dr drVar, Continuation continuation) {
        super(continuation);
        this.Y = drVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.r(this);
    }
}
