package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class s5e extends er3 {
    public final /* synthetic */ h6e X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5e(h6e h6eVar, Continuation continuation) {
        super(continuation);
        this.X = h6eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return h6e.c(this.X, null, this);
    }
}
