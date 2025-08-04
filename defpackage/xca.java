package defpackage;

import java.io.File;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xca extends er3 {
    public final /* synthetic */ dda A0;
    public int B0;
    public File X;
    public i5e Y;
    public File Z;
    public Object o;
    public Object w0;
    public vca x0;
    public boolean y0;
    public /* synthetic */ Object z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xca(dda ddaVar, Continuation continuation) {
        super(continuation);
        this.A0 = ddaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.z0 = obj;
        this.B0 |= Integer.MIN_VALUE;
        return this.A0.a(null, null, null, null, false, this);
    }
}
