package defpackage;

import java.util.Collection;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class iv extends er3 {
    public Collection X;
    public long Y;
    public /* synthetic */ Object Z;
    public fw o;
    public final /* synthetic */ fw w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv(fw fwVar, Continuation continuation) {
        super(continuation);
        this.w0 = fwVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.v(0L, this);
    }
}
