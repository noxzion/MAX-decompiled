package defpackage;

import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zn3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn3(long j, Continuation continuation) {
        super(2, continuation);
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zn3) n((lk3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zn3 zn3Var = new zn3(this.Y, continuation);
        zn3Var.X = obj;
        return zn3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        lk3 lk3Var = (lk3) this.X;
        long j = lk3Var.a;
        String string = lk3Var.b.toString();
        Uri uri = lk3Var.Z;
        String string2 = uri != null ? uri.toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        return new kta(this.Y, j, lk3Var.y0, string, string2);
    }
}
