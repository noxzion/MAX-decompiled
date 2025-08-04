package defpackage;

/* loaded from: classes2.dex */
public final class k2d extends lbe {
    public int X;
    public zy Y;
    public String c;
    public String o;

    public k2d(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "proxy-domains":
                this.Y = zy.g(ws8Var);
                break;
            case "proxy":
                this.c = jjd.M(ws8Var);
                break;
            case "app-update-type":
                this.X = jjd.I(ws8Var);
                break;
            case "location":
                this.o = jjd.M(ws8Var);
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        String str = this.c;
        String str2 = this.o;
        int i = this.X;
        zy zyVar = this.Y;
        StringBuilder sbJ = c3d.j("{  proxy='", str, "', locationCountryCode='", str2, "', appUpdateType=");
        sbJ.append(i);
        sbJ.append(", proxyDomains=");
        sbJ.append(zyVar);
        sbJ.append("}");
        return sbJ.toString();
    }
}
