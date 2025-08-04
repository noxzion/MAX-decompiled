package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ha extends er3 {
    public ia X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ia Z;
    public ia o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(ia iaVar, Continuation continuation) {
        super(continuation);
        this.Z = iaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(0, 0L, 0L, this);
    }
}
