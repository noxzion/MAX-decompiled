package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kdc extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ udc Y;
    public int Z;
    public udc o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kdc(udc udcVar, Continuation continuation) {
        super(continuation);
        this.Y = udcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return udc.c(this.Y, this);
    }
}
