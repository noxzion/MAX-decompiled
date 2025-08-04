package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class hie extends er3 {
    public rj5 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ iie Z;
    public iie o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hie(iie iieVar, Continuation continuation) {
        super(continuation);
        this.Z = iieVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        this.Z.c(null, this);
        return pu3.a;
    }
}
