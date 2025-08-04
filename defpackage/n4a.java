package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class n4a extends er3 {
    public final /* synthetic */ o4a X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4a(o4a o4aVar, Continuation continuation) {
        super(continuation);
        this.X = o4aVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        this.X.a(null, this);
        return pu3.a;
    }
}
