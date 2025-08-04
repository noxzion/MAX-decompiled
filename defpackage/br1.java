package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final /* synthetic */ class br1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ lr1 b;
    public final /* synthetic */ List c;

    public /* synthetic */ br1(lr1 lr1Var, ArrayList arrayList, int i) {
        this.a = i;
        this.b = lr1Var;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ul7 ul7Var;
        switch (this.a) {
            case 0:
                lr1 lr1Var = this.b;
                List<s80> list = this.c;
                lr1Var.getClass();
                ArrayList arrayList = new ArrayList();
                boolean z = false;
                for (s80 s80Var : list) {
                    if (lr1Var.a.B(s80Var.a)) {
                        ((LinkedHashMap) lr1Var.a.b).remove(s80Var.a);
                        arrayList.add(s80Var.a);
                        if (s80Var.b == b3b.class) {
                            z = true;
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                TextUtils.join(", ", arrayList);
                lr1Var.toString();
                if (z) {
                    lr1Var.Z.h.e = null;
                }
                lr1Var.q();
                if (lr1Var.a.u().isEmpty()) {
                    lr1Var.Z.l.c = false;
                } else {
                    lr1Var.L();
                }
                if (!lr1Var.a.t().isEmpty()) {
                    lr1Var.K();
                    lr1Var.D();
                    if (lr1Var.W0 == 9) {
                        lr1Var.B();
                        return;
                    }
                    return;
                }
                lr1Var.Z.q();
                lr1Var.D();
                lr1Var.Z.y(false);
                lr1Var.A0 = lr1Var.z();
                lr1Var.toString();
                switch (hr1.t(lr1Var.W0)) {
                    case 3:
                        e07.p(null, lr1Var.y0 == null);
                        lr1Var.F(3);
                        return;
                    case 4:
                    default:
                        lr1Var.toString();
                        return;
                    case 5:
                    case 6:
                    case 7:
                        if (lr1Var.w0.a() || ((ul7Var = (ul7) lr1Var.V0.a) != null && !((AtomicBoolean) ul7Var.b).get())) {
                            z = true;
                        }
                        lr1Var.V0.i();
                        lr1Var.F(5);
                        if (z) {
                            e07.p(null, lr1Var.B0.isEmpty());
                            lr1Var.s();
                            return;
                        }
                        return;
                    case 8:
                    case 9:
                        lr1Var.F(5);
                        lr1Var.r();
                        return;
                }
            default:
                List list2 = this.c;
                lr1 lr1Var2 = this.b;
                zq1 zq1Var = lr1Var2.Z;
                try {
                    lr1Var2.H((ArrayList) list2);
                    return;
                } finally {
                    zq1Var.q();
                }
        }
    }
}
