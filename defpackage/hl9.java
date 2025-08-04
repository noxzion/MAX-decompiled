package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class hl9 extends lbe {
    public int X;
    public bt Y;
    public int Z;
    public long c;
    public ArrayList o;
    public long w0;
    public ArrayList x0;
    public List y0;

    public hl9(ws8 ws8Var) {
        super(ws8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.ArrayList] */
    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        int i;
        ArrayList arrayList;
        int i2;
        ?? EmptyList;
        bt btVar;
        i = 1;
        str.getClass();
        arrayList = null;
        i2 = 0;
        switch (str) {
            case "recentsList":
                if (ws8Var.n().a() == 7) {
                    arrayList = new ArrayList();
                    int iS0 = ws8Var.s0();
                    while (i2 < iS0) {
                        arrayList.add(g2c.a(ws8Var));
                        i2++;
                    }
                } else {
                    ws8Var.z();
                }
                this.x0 = arrayList;
                break;
            case "recentEmojiList":
                if (ws8Var.n().a() == 7) {
                    EmptyList = new ArrayList();
                    int iS02 = ws8Var.s0();
                    while (i2 < iS02) {
                        e2c e2cVarA = e2c.a(ws8Var);
                        if (e2cVarA != null) {
                            EmptyList.add(e2cVarA);
                        }
                        i2++;
                    }
                } else {
                    ws8Var.z();
                    EmptyList = Collections.emptyList();
                }
                this.y0 = EmptyList;
                break;
            case "updateType":
                String strM = jjd.M(ws8Var);
                bt[] btVarArr = bt.o;
                int length = btVarArr.length;
                while (true) {
                    if (i2 < length) {
                        btVar = btVarArr[i2];
                        if (!btVar.a.equalsIgnoreCase(strM)) {
                            i2++;
                        }
                    } else {
                        btVar = bt.UNKNOWN;
                    }
                }
                this.Y = btVar;
                break;
            case "id":
                this.c = jjd.J(ws8Var, 0L);
                break;
            case "ids":
                if (ws8Var.n().a() == 7) {
                    arrayList = new ArrayList();
                    int iS03 = ws8Var.s0();
                    while (i2 < iS03) {
                        arrayList.add(Long.valueOf(jjd.J(ws8Var, 0L)));
                        i2++;
                    }
                } else {
                    ws8Var.z();
                }
                this.o = arrayList;
                break;
            case "sync":
                this.w0 = jjd.J(ws8Var, 0L);
                break;
            case "type":
                String strM2 = jjd.M(ws8Var);
                int[] iArrW = hr1.w(10);
                int length2 = iArrW.length;
                while (true) {
                    if (i2 < length2) {
                        int i3 = iArrW[i2];
                        if (hr1.d(i3).equals(strM2)) {
                            i = i3;
                        } else {
                            i2++;
                        }
                    }
                }
                this.X = i;
                break;
            case "setId":
                jjd.J(ws8Var, 0L);
                break;
            case "position":
                this.Z = jjd.I(ws8Var);
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        long j = this.c;
        int i = this.X;
        bt btVar = this.Y;
        int i2 = this.Z;
        int iP = ete.p(this.y0);
        int iP2 = ete.p(this.x0);
        StringBuilder sbK = hr1.k(j, "Response{id=", ", assetType=");
        sbK.append(hr1.u(i));
        sbK.append(", updateType=");
        sbK.append(btVar);
        sbK.append(", position=");
        th2.l(sbK, i2, ", recentEmojiList=", iP, ", recentsList=");
        return wn6.j(sbK, iP2, "}");
    }
}
