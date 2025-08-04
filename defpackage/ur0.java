package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ur0 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ bw Y;
    public int Z;
    public i7e o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ur0(bw bwVar, Continuation continuation) {
        super(continuation);
        this.Y = bwVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
