package defpackage;

import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class yb0 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ zb0 Y;
    public int Z;
    public Uri o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb0(zb0 zb0Var, Continuation continuation) {
        super(continuation);
        this.Y = zb0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.b(null, this);
    }
}
