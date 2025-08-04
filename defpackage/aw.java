package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class aw extends er3 {
    public int X;
    public final /* synthetic */ bw Y;
    public bw Z;
    public /* synthetic */ Object o;
    public uu w0;
    public long x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw(bw bwVar, Continuation continuation) {
        super(continuation);
        this.Y = bwVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
