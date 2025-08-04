package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class d7a extends er3 {
    public i22 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ h7a Z;
    public h7a o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7a(h7a h7aVar, Continuation continuation) {
        super(continuation);
        this.Z = h7aVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.b(null, this);
    }
}
