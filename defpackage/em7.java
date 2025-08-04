package defpackage;

/* loaded from: classes2.dex */
public final class em7 {
    public final dm7 a;
    public final long b;

    public em7(dm7 dm7Var, long j) {
        this.a = dm7Var;
        this.b = j;
    }

    public static em7 a(ws8 ws8Var) {
        int iK = jjd.K(ws8Var);
        Double dValueOf = Double.valueOf(1.401298464324817E-45d);
        Float fValueOf = Float.valueOf(0.0f);
        double dDoubleValue = 1.401298464324817E-45d;
        double dDoubleValue2 = 1.401298464324817E-45d;
        long J = 0;
        double dDoubleValue3 = 0.0d;
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        for (int i = 0; i < iK; i++) {
            String strZ0 = ws8Var.z0();
            strZ0.getClass();
            switch (strZ0) {
                case "alt":
                    dDoubleValue3 = jjd.G(ws8Var, Double.valueOf(0.0d)).doubleValue();
                    break;
                case "epu":
                    fFloatValue = jjd.H(ws8Var, fValueOf).floatValue();
                    break;
                case "hdn":
                    fFloatValue2 = jjd.H(ws8Var, fValueOf).floatValue();
                    break;
                case "lat":
                    dDoubleValue = jjd.G(ws8Var, dValueOf).doubleValue();
                    break;
                case "lng":
                    dDoubleValue2 = jjd.G(ws8Var, dValueOf).doubleValue();
                    break;
                case "spd":
                    fFloatValue3 = jjd.H(ws8Var, fValueOf).floatValue();
                    break;
                case "time":
                    J = jjd.J(ws8Var, 0L);
                    break;
                default:
                    ws8Var.z();
                    break;
            }
        }
        return new em7(new dm7(dDoubleValue, dDoubleValue2, dDoubleValue3, fFloatValue, fFloatValue2, fFloatValue3), J);
    }

    public final String toString() {
        return "LocationInfo{location=" + this.a + ", time=" + this.b + "}";
    }
}
