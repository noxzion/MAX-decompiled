package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class f5e extends er3 {
    public long X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ g5e Z;
    public g5e o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5e(g5e g5eVar, Continuation continuation) {
        super(continuation);
        this.Z = g5eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(0L, this);
    }
}
