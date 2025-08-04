package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wu extends er3 {
    public int A0;
    public Object X;
    public yb9 Y;
    public Iterator Z;
    public fw o;
    public yb9 w0;
    public long x0;
    public /* synthetic */ Object y0;
    public final /* synthetic */ fw z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu(fw fwVar, Continuation continuation) {
        super(continuation);
        this.z0 = fwVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.y0 = obj;
        this.A0 |= Integer.MIN_VALUE;
        return this.z0.n(null, this);
    }
}
