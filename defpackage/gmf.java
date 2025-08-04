package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gmf extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ kmf Y;
    public int Z;
    public kmf o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gmf(kmf kmfVar, Continuation continuation) {
        super(continuation);
        this.Y = kmfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return kmf.r(this.Y, null, this);
    }
}
