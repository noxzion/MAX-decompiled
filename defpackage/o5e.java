package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o5e extends er3 {
    public fwe X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ h6e Z;
    public h6e o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5e(h6e h6eVar, Continuation continuation) {
        super(continuation);
        this.Z = h6eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return h6e.a(this.Z, null, this);
    }
}
