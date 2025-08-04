package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class dle extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ fle Y;
    public int Z;
    public fle o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dle(fle fleVar, Continuation continuation) {
        super(continuation);
        this.Y = fleVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(this);
    }
}
