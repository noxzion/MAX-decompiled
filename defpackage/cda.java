package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cda extends er3 {
    public Iterator X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ dda Z;
    public dda o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cda(dda ddaVar, Continuation continuation) {
        super(continuation);
        this.Z = ddaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.k(null, null, this);
    }
}
