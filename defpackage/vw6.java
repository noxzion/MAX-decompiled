package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class vw6 implements r77 {
    public static final /* synthetic */ int c = 0;
    public final List a;
    public final String b;

    static {
        new vw6(new uw6());
    }

    public vw6(uw6 uw6Var) {
        this.a = uw6Var.a;
        this.b = uw6Var.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(r77 r77Var) {
        if (r77Var == null) {
            return false;
        }
        vw6 vw6Var = (vw6) r77Var;
        if (!r1g.c(vw6Var.b, this.b)) {
            return false;
        }
        List list = this.a;
        int size = list.size();
        List list2 = vw6Var.a;
        if (size != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            fu0 fu0Var = (fu0) list.get(i);
            if (fu0Var.size() != ((fu0) list2.get(i)).size()) {
                return false;
            }
            for (int i2 = 0; i2 < fu0Var.size(); i2++) {
                if (!((yt0) fu0Var.get(i2)).equals(((fu0) list2.get(i)).get(i2))) {
                    return false;
                }
            }
        }
        return true;
    }
}
