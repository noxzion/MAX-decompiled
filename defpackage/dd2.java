package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class dd2 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ gd2 Y;
    public int Z;
    public ArrayList o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd2(gd2 gd2Var, Continuation continuation) {
        super(continuation);
        this.Y = gd2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.b(0, 0L, 0L, this);
    }
}
