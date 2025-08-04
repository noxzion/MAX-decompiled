package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class rrc extends er3 {
    public prc X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ src Z;
    public src o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rrc(src srcVar, Continuation continuation) {
        super(continuation);
        this.Z = srcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
