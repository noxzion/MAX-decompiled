package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class tof extends er3 {
    public sof X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ uof Z;
    public uof o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tof(uof uofVar, Continuation continuation) {
        super(continuation);
        this.Z = uofVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(null, null, this);
    }
}
