package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class vj7 extends er3 {
    public int A0;
    public List X;
    public LinkedHashMap Y;
    public Iterator Z;
    public yj7 o;
    public i22 w0;
    public boolean x0;
    public /* synthetic */ Object y0;
    public final /* synthetic */ yj7 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj7(yj7 yj7Var, Continuation continuation) {
        super(continuation);
        this.z0 = yj7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.y0 = obj;
        this.A0 |= Integer.MIN_VALUE;
        return this.z0.q(null, this);
    }
}
