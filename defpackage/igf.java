package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class igf extends er3 {
    public dm0 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ zgf Z;
    public zgf o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public igf(zgf zgfVar, Continuation continuation) {
        super(continuation);
        this.Z = zgfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return zgf.b(this.Z, null, this);
    }
}
