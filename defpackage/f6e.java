package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class f6e extends er3 {
    public int X;
    public rj5 Y;
    public final /* synthetic */ c6e Z;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6e(c6e c6eVar, Continuation continuation) {
        super(continuation);
        this.Z = c6eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
