package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d5f extends er3 {
    public int X;
    public final /* synthetic */ j4d Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5f(j4d j4dVar, Continuation continuation) {
        super(continuation);
        this.Y = j4dVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Y.a(null, this);
    }
}
