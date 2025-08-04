package defpackage;

/* loaded from: classes2.dex */
public final class g2c {
    public final int a;
    public final long b;
    public final long c;
    public final fpa d;

    public g2c(w52 w52Var) {
        this.a = w52Var.a;
        this.b = w52Var.b;
        this.c = w52Var.c;
        this.d = (fpa) w52Var.d;
    }

    public static g2c a(ws8 ws8Var) {
        int i;
        String str;
        int iK = jjd.K(ws8Var);
        if (iK == 0) {
            return null;
        }
        w52 w52Var = new w52();
        for (int i2 = 0; i2 < iK; i2++) {
            String strZ0 = ws8Var.z0();
            strZ0.getClass();
            switch (strZ0) {
                case "id":
                    w52Var.b = ws8Var.w0();
                    break;
                case "gif":
                    w52Var.d = (fpa) fy.b(ws8Var);
                    break;
                case "type":
                    String strM = jjd.M(ws8Var);
                    int[] iArrW = hr1.w(3);
                    int length = iArrW.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            i = 1;
                        } else {
                            i = iArrW[i3];
                            if (i == 1) {
                                str = "UNKNOWN";
                            } else if (i == 2) {
                                str = "STICKER";
                            } else {
                                if (i != 3) {
                                    throw null;
                                }
                                str = "GIF";
                            }
                            if (!str.equals(strM)) {
                                i3++;
                            }
                        }
                    }
                    w52Var.a = i;
                    break;
                case "stickerId":
                    w52Var.c = jjd.J(ws8Var, 0L);
                    break;
                default:
                    ws8Var.z();
                    break;
            }
        }
        return new g2c(w52Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecentItem{type=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "GIF" : "STICKER" : "UNKNOWN");
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", stickerId=");
        sb.append(this.c);
        sb.append(", gif=");
        sb.append(this.d);
        sb.append("}");
        return sb.toString();
    }
}
