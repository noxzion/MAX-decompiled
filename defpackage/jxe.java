package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class jxe extends er3 {
    public tc9 X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ oxe Z;
    public oxe o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jxe(oxe oxeVar, Continuation continuation) {
        super(continuation);
        this.Z = oxeVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(this);
    }
}
