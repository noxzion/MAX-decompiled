package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class ec1 extends chd implements v4c {
    public final w4c J0;

    public ec1(Context context, w4c w4cVar) {
        n7d n7dVar = new n7d(context, null);
        super(n7dVar);
        this.J0 = w4cVar;
        n7dVar.setThemeDepended(j7d.b);
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        this.J0.a.add(this);
        if (pg7Var instanceof jx0) {
            ((n7d) this.a).setModelItem((e7d) pg7Var);
        }
    }
}
