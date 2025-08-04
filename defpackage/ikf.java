package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ikf extends er3 {
    public hkf X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ jkf Z;
    public jkf o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ikf(jkf jkfVar, Continuation continuation) {
        super(continuation);
        this.Z = jkfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(null, null, this);
    }
}
