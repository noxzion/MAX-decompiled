package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class jdc extends er3 {
    public String X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ udc Z;
    public udc o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jdc(udc udcVar, Continuation continuation) {
        super(continuation);
        this.Z = udcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return udc.b(this.Z, null, this);
    }
}
