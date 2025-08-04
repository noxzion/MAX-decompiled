package defpackage;

import java.util.Collections;
import java.util.Hashtable;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final /* synthetic */ class vw0 implements lfd {
    public final /* synthetic */ int a;
    public final /* synthetic */ gx0 b;
    public final /* synthetic */ ge1 c;

    public /* synthetic */ vw0(gx0 gx0Var, ge1 ge1Var, int i) {
        this.a = i;
        this.b = gx0Var;
        this.c = ge1Var;
    }

    @Override // defpackage.lfd
    public final void k(JSONObject jSONObject) {
        switch (this.a) {
            case 0:
                gx0 gx0Var = this.b;
                pe1 pe1Var = gx0Var.t1;
                pe1Var.getClass();
                ke1 ke1Var = (ke1) o23.X(pe1Var.m(null, Collections.singletonList(this.c)));
                ox3 ox3Var = gx0Var.n1;
                if (ke1Var == null) {
                    ox3Var.getClass();
                    break;
                } else {
                    ((Hashtable) ox3Var.d).remove(ke1Var);
                    break;
                }
            default:
                gx0 gx0Var2 = this.b;
                if (this.c.equals(gx0Var2.M1)) {
                    gx0Var2.M1 = null;
                    gx0Var2.k(g41.M0, null);
                    break;
                }
                break;
        }
    }
}
