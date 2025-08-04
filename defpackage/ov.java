package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ov extends er3 {
    public long X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ fw Z;
    public fw o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov(fw fwVar, Continuation continuation) {
        super(continuation);
        this.Z = fwVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return fw.d(this.Z, 0L, this);
    }
}
