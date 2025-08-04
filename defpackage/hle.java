package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hle extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ile Y;
    public int Z;
    public ile o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hle(ile ileVar, Continuation continuation) {
        super(continuation);
        this.Y = ileVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.b(null, this);
    }
}
