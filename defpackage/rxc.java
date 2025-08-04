package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rxc extends er3 {
    public final /* synthetic */ sxc A0;
    public int B0;
    public ryb X;
    public wr8 Y;
    public long Z;
    public sxc o;
    public long w0;
    public long x0;
    public long y0;
    public /* synthetic */ Object z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rxc(sxc sxcVar, Continuation continuation) {
        super(continuation);
        this.A0 = sxcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.z0 = obj;
        this.B0 |= Integer.MIN_VALUE;
        return this.A0.a(0L, 0L, 0L, 0L, null, null, this);
    }
}
