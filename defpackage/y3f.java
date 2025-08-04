package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class y3f extends er3 {
    public n10 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ c4f Z;
    public c4f o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3f(c4f c4fVar, Continuation continuation) {
        super(continuation);
        this.Z = c4fVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(null, 0L, 0L, this);
    }
}
