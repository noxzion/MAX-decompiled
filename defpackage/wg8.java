package defpackage;

import android.content.Context;
import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class wg8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ Uri Y;
    public final /* synthetic */ xg8 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg8(Uri uri, xg8 xg8Var, Continuation continuation) {
        super(2, continuation);
        this.Y = uri;
        this.Z = xg8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wg8 wg8Var = (wg8) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        wg8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wg8 wg8Var = new wg8(this.Y, this.Z, continuation);
        wg8Var.X = obj;
        return wg8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        xg8 xg8Var = this.Z;
        Context context = xg8Var.o;
        Uri uri = this.Y;
        if (js.y(uri, context, null)) {
            udd.T(ou3Var.getClass().getName(), "try to share internal file!", new Object[0]);
        } else {
            vg8 vg8Var = xg8Var.b;
            taf.o(vg8Var.b, new sg8(uri));
            taf.o(vg8Var.b, qg8.a);
        }
        return jue.a;
    }
}
