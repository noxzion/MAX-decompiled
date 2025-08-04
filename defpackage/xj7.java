package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xj7 extends er3 {
    public final /* synthetic */ yj7 A0;
    public int B0;
    public List X;
    public LinkedHashMap Y;
    public long Z;
    public yj7 o;
    public int w0;
    public int x0;
    public int y0;
    public /* synthetic */ Object z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj7(yj7 yj7Var, Continuation continuation) {
        super(continuation);
        this.A0 = yj7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.z0 = obj;
        this.B0 |= Integer.MIN_VALUE;
        return this.A0.t(null, this);
    }
}
