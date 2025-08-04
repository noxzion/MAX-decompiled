package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wca extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ dda Y;
    public int Z;
    public Iterator o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wca(dda ddaVar, Continuation continuation) {
        super(continuation);
        this.Y = ddaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.b(null, null, this);
    }
}
