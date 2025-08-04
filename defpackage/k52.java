package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class k52 implements of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ z52 b;

    public /* synthetic */ k52(z52 z52Var, int i) {
        this.a = i;
        this.b = z52Var;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) {
        y52 y52Var = (y52) obj;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(y52Var.c());
                arrayList.remove(this.b);
                List list = y52Var.B;
                if (list != null) {
                    list.clear();
                }
                if (y52Var.B == null) {
                    y52Var.B = new ArrayList();
                }
                y52Var.B.addAll(arrayList);
                break;
            default:
                y52Var.a(this.b);
                break;
        }
    }
}
