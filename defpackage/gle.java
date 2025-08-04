package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gle extends er3 {
    public Object X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ile Z;
    public Object o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gle(ile ileVar, Continuation continuation) {
        super(continuation);
        this.Z = ileVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
