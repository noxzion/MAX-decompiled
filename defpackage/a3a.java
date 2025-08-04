package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a3a extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ d3a Y;
    public int Z;
    public wt7 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3a(d3a d3aVar, Continuation continuation) {
        super(continuation);
        this.Y = d3aVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
