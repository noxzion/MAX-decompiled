package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class t2c extends er3 {
    public ArrayList X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ v2c Z;
    public v2c o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2c(v2c v2cVar, Continuation continuation) {
        super(continuation);
        this.Z = v2cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(this);
    }
}
