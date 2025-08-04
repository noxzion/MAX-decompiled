package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class gn3 implements Serializable {
    public final List X;
    public final int Y;
    public final boolean Z;
    public final uj3 a;
    public final String b;
    public final String c;
    public final m2b o;

    public gn3(uj3 uj3Var, String str, String str2, m2b m2bVar, ArrayList arrayList, int i, boolean z) {
        this.a = uj3Var;
        this.b = str;
        this.c = str2;
        this.o = m2bVar;
        this.X = arrayList;
        this.Y = i;
        this.Z = z;
    }

    public static gn3 a(ws8 ws8Var) {
        int iK = jjd.K(ws8Var);
        ArrayList arrayList = null;
        int iV0 = 0;
        boolean zU0 = false;
        uj3 uj3VarE = null;
        String strZ0 = null;
        String strZ02 = null;
        m2b m2bVarA = null;
        for (int i = 0; i < iK; i++) {
            String strZ03 = ws8Var.z0();
            strZ03.getClass();
            switch (strZ03) {
                case "summary":
                    strZ0 = ws8Var.z0();
                    break;
                case "restricted":
                    zU0 = ws8Var.u0();
                    break;
                case "presence":
                    m2bVarA = m2b.a(ws8Var);
                    break;
                case "friends":
                    int iD = jjd.D(ws8Var);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < iD; i2++) {
                        arrayList2.add(Long.valueOf(ws8Var.w0()));
                    }
                    arrayList = arrayList2;
                    break;
                case "feedback":
                    strZ02 = ws8Var.z0();
                    break;
                case "friendsCount":
                    iV0 = ws8Var.v0();
                    break;
                case "contact":
                    uj3VarE = uj3.e(ws8Var);
                    break;
                default:
                    ws8Var.z();
                    break;
            }
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        return new gn3(uj3VarE, strZ0, strZ02, m2bVarA, arrayList, iV0, zU0);
    }

    public final String toString() {
        return "{contact=" + this.a + ", summary='" + r1g.v(this.b) + "', feedback='" + r1g.v(this.c) + "', friends=" + ete.p(this.X) + ", friendsCount=" + this.Y + ", restricted=" + this.Z + "}";
    }
}
