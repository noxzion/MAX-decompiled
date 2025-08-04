package defpackage;

import android.content.Context;
import android.os.Handler;
import java.util.Set;

/* loaded from: classes.dex */
public final class rzf extends lzf implements oa6, pa6 {
    public static final wyf k = vzf.a;
    public final Context d;
    public final Handler e;
    public final wyf f;
    public final Set g;
    public final h2d h;
    public dfd i;
    public pd j;

    public rzf(Context context, Handler handler, h2d h2dVar) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 0);
        this.d = context;
        this.e = handler;
        this.h = h2dVar;
        this.g = (Set) h2dVar.b;
        this.f = k;
    }

    @Override // defpackage.oa6
    public final void R(int i) {
        pd pdVar = this.j;
        dzf dzfVar = (dzf) ((qa6) pdVar.Y).y0.get((zk) pdVar.c);
        if (dzfVar != null) {
            if (dzfVar.k) {
                dzfVar.n(new nd3(17));
            } else {
                dzfVar.R(i);
            }
        }
    }

    @Override // defpackage.pa6
    public final void k(nd3 nd3Var) {
        this.j.i(nd3Var);
    }

    @Override // defpackage.oa6
    public final void onConnected() {
        this.i.x(this);
    }
}
