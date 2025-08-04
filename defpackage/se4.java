package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class se4 implements pe4 {
    public final lrf d;
    public int f;
    public int g;
    public lrf a = null;
    public boolean b = false;
    public boolean c = false;
    public int e = 1;
    public int h = 1;
    public ch4 i = null;
    public boolean j = false;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public se4(lrf lrfVar) {
        this.d = lrfVar;
    }

    @Override // defpackage.pe4
    public final void a(pe4 pe4Var) {
        ArrayList arrayList = this.l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((se4) it.next()).j) {
                return;
            }
        }
        this.c = true;
        lrf lrfVar = this.a;
        if (lrfVar != null) {
            lrfVar.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        Iterator it2 = arrayList.iterator();
        se4 se4Var = null;
        int i = 0;
        while (it2.hasNext()) {
            se4 se4Var2 = (se4) it2.next();
            if (!(se4Var2 instanceof ch4)) {
                i++;
                se4Var = se4Var2;
            }
        }
        if (se4Var != null && i == 1 && se4Var.j) {
            ch4 ch4Var = this.i;
            if (ch4Var != null) {
                if (!ch4Var.j) {
                    return;
                } else {
                    this.f = this.h * ch4Var.g;
                }
            }
            d(se4Var.g + this.f);
        }
        lrf lrfVar2 = this.a;
        if (lrfVar2 != null) {
            lrfVar2.a(this);
        }
    }

    public final void b(pe4 pe4Var) {
        this.k.add(pe4Var);
        if (this.j) {
            pe4Var.a(pe4Var);
        }
    }

    public final void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            pe4 pe4Var = (pe4) it.next();
            pe4Var.a(pe4Var);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.h0);
        sb.append(":");
        switch (this.e) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
