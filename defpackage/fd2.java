package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class fd2 extends er3 {
    public List X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ gd2 Z;
    public gd2 o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd2(gd2 gd2Var, Continuation continuation) {
        super(continuation);
        this.Z = gd2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
