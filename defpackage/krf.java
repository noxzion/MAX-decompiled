package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class krf {
    public static int f;
    public ArrayList a;
    public int b;
    public int c;
    public ArrayList d;
    public int e;

    public final void a(ArrayList arrayList) {
        int size = this.a.size();
        if (this.e != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                krf krfVar = (krf) arrayList.get(i);
                if (this.e == krfVar.b) {
                    c(this.c, krfVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(id7 id7Var, int i) {
        int iN;
        int iN2;
        ArrayList arrayList = this.a;
        if (arrayList.size() == 0) {
            return 0;
        }
        gf3 gf3Var = (gf3) ((ff3) arrayList.get(0)).T;
        id7Var.t();
        gf3Var.b(id7Var, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((ff3) arrayList.get(i2)).b(id7Var, false);
        }
        if (i == 0 && gf3Var.z0 > 0) {
            xy6.b(gf3Var, id7Var, arrayList, 0);
        }
        if (i == 1 && gf3Var.A0 > 0) {
            xy6.b(gf3Var, id7Var, arrayList, 1);
        }
        try {
            id7Var.p();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.d = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ff3 ff3Var = (ff3) arrayList.get(i3);
            s59 s59Var = new s59();
            new WeakReference(ff3Var);
            id7.n(ff3Var.I);
            id7.n(ff3Var.J);
            id7.n(ff3Var.K);
            id7.n(ff3Var.L);
            id7.n(ff3Var.M);
            this.d.add(s59Var);
        }
        if (i == 0) {
            iN = id7.n(gf3Var.I);
            iN2 = id7.n(gf3Var.K);
            id7Var.t();
        } else {
            iN = id7.n(gf3Var.J);
            iN2 = id7.n(gf3Var.L);
            id7Var.t();
        }
        return iN2 - iN;
    }

    public final void c(int i, krf krfVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ff3 ff3Var = (ff3) it.next();
            ArrayList arrayList = krfVar.a;
            if (!arrayList.contains(ff3Var)) {
                arrayList.add(ff3Var);
            }
            int i2 = krfVar.b;
            if (i == 0) {
                ff3Var.n0 = i2;
            } else {
                ff3Var.o0 = i2;
            }
        }
        this.e = krfVar.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i = this.c;
        sb.append(i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown");
        sb.append(" [");
        String strJ = wn6.j(sb, this.b, "] <");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ff3 ff3Var = (ff3) it.next();
            StringBuilder sbN = me4.n(strJ, " ");
            sbN.append(ff3Var.h0);
            strJ = sbN.toString();
        }
        return hr1.g(strJ, " >");
    }
}
