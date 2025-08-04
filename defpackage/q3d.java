package defpackage;

import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class q3d extends lbe {
    public String c;

    public q3d(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals(ApiProtocol.KEY_TOKEN)) {
            this.c = ws8Var.z0();
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return wn6.i("{token='", r1g.v(this.c), "'}");
    }
}
