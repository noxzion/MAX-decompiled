package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class i86 extends lbe {
    public final /* synthetic */ int c;
    public ArrayList o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i86(ws8 ws8Var, int i) {
        super(ws8Var);
        this.c = i;
        switch (i) {
            case 1:
                super(ws8Var);
                if (this.o == null) {
                    this.o = new ArrayList();
                    break;
                }
                break;
            default:
                break;
        }
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        switch (this.c) {
            case 0:
                str.getClass();
                if (str.equals("calls")) {
                    this.o = new ArrayList();
                    int iD = jjd.D(ws8Var);
                    for (int i = 0; i < iD; i++) {
                        this.o.add(y1f.a(ws8Var));
                    }
                    break;
                } else {
                    ws8Var.z();
                    break;
                }
            default:
                if (hhd.f(str, "members")) {
                    int iD2 = jjd.D(ws8Var);
                    this.o = new ArrayList();
                    fz6 fz6VarS = gwf.S(0, iD2);
                    ArrayList arrayList = new ArrayList(q23.H(fz6VarS, 10));
                    Iterator it = fz6VarS.iterator();
                    while (((ez6) it).c) {
                        ((ez6) it).a();
                        arrayList.add(bh2.a(ws8Var));
                    }
                    ArrayList arrayList2 = this.o;
                    if (arrayList2 == null) {
                        arrayList2 = null;
                    }
                    arrayList2.addAll(arrayList);
                    break;
                } else {
                    ws8Var.z();
                    break;
                }
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        switch (this.c) {
            case 0:
                return "Response{calls=" + this.o + "}";
            default:
                ArrayList arrayList = this.o;
                if (arrayList == null) {
                    arrayList = null;
                }
                return wn6.i("{members : [", o23.c0(arrayList, null, null, null, new u1c(26), 31), "]}");
        }
    }
}
