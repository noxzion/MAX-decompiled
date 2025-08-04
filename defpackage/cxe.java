package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cxe extends er3 {
    public k7c X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ dxe Z;
    public Object o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxe(dxe dxeVar, Continuation continuation) {
        super(continuation);
        this.Z = dxeVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.c(this);
    }
}
