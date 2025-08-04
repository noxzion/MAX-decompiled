package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class aua extends er3 {
    public vo8 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ bua Z;
    public Object o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aua(bua buaVar, Continuation continuation) {
        super(continuation);
        this.Z = buaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
