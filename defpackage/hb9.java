package defpackage;

import android.os.Bundle;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hb9 extends l5e implements i26 {
    public Bundle X;
    public int Y;
    public final /* synthetic */ vx3 Z;
    public final /* synthetic */ nb9 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb9(vx3 vx3Var, nb9 nb9Var, Continuation continuation) {
        super(2, continuation);
        this.Z = vx3Var;
        this.w0 = nb9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((hb9) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new hb9(this.Z, this.w0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01b6  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r35) throws androidx.media3.database.DatabaseIOException {
        /*
            Method dump skipped, instructions count: 793
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb9.o(java.lang.Object):java.lang.Object");
    }
}
