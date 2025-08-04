package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ir4 implements rf3 {
    public final /* synthetic */ int a;
    public Object b;

    @Override // defpackage.rf3
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((rf3) this.b).accept(obj);
                return;
            case 1:
                vt5 vt5Var = (vt5) obj;
                if (vt5Var == null) {
                    vt5Var = new vt5(-3);
                }
                ((mn) this.b).R(vt5Var);
                return;
            default:
                vt5 vt5Var2 = (vt5) obj;
                synchronized (wt5.c) {
                    try {
                        kgd kgdVar = wt5.d;
                        ArrayList arrayList = (ArrayList) kgdVar.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        kgdVar.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((rf3) arrayList.get(i)).accept(vt5Var2);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }

    public /* synthetic */ ir4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
