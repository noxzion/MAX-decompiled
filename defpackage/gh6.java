package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class gh6 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;

    public /* synthetic */ gh6(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(swb.k(((rg6) obj).getC(), this.b));
            default:
                xr8 xr8Var = (xr8) obj;
                List list = this.b;
                boolean z = true;
                if (!list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            xr8 xr8Var2 = (xr8) it.next();
                            if (hhd.f(xr8Var2.a.b, xr8Var.a.b) && xr8Var2.b >= xr8Var.b) {
                                z = false;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
