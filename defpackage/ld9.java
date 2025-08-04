package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class ld9 implements of3, j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ md9 b;

    public /* synthetic */ ld9(md9 md9Var, int i) {
        this.a = i;
        this.b = md9Var;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        md9 md9Var = this.b;
        switch (this.a) {
            case 0:
                md9Var.Z1();
                break;
            case 1:
            default:
                md9Var.getClass();
                udd.r("md9", "Can't load locations");
                te9 te9Var = (te9) ((ge9) md9Var.b);
                te9Var.A(false);
                te9Var.B(Collections.emptyList());
                break;
            case 2:
                List list = (List) obj;
                md9Var.getClass();
                udd.p("md9", "Loaded %d", Integer.valueOf(list.size()));
                te9 te9Var2 = (te9) ((ge9) md9Var.b);
                te9Var2.A(false);
                te9Var2.B(list);
                if (!md9Var.A0) {
                    md9Var.A0 = true;
                    md9Var.Z.v();
                    break;
                }
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        hr1.r(obj);
        this.b.getClass();
        throw null;
    }
}
