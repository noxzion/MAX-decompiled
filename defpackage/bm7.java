package defpackage;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final class bm7 extends fy {
    public final long X;
    public final long Y;
    public final long Z;
    public final dm7 o;
    public final List w0;
    public final String x0;
    public final float y0;
    public final boolean z0;

    public bm7(dm7 dm7Var, long j, long j2, long j3, List list, String str, float f, boolean z, boolean z2, boolean z3) {
        super(e00.LOCATION, z2, z3);
        this.o = dm7Var;
        this.X = j;
        this.Y = j2;
        this.Z = j3;
        this.w0 = list;
        this.x0 = str;
        this.z0 = z;
        this.y0 = f;
    }

    @Override // defpackage.fy
    public final HashMap a() {
        HashMap mapA = super.a();
        dm7 dm7Var = this.o;
        mapA.put("latitude", Double.valueOf(dm7Var.a));
        mapA.put("longitude", Double.valueOf(dm7Var.b));
        long j = this.X;
        if (j > 0) {
            mapA.put("livePeriod", Long.valueOf(j));
        }
        float f = this.y0;
        if (f > 0.0f) {
            mapA.put("zoom", Float.valueOf(f));
        }
        double d = dm7Var.c;
        if (d != 0.0d) {
            mapA.put("alt", Double.valueOf(d));
        }
        float f2 = dm7Var.o;
        if (f2 != 0.0f) {
            mapA.put("epu", Float.valueOf(f2));
        }
        float f3 = dm7Var.X;
        if (f3 != 0.0f) {
            mapA.put("hdn", Float.valueOf(f3));
        }
        float f4 = dm7Var.Y;
        if (f4 != 0.0f) {
            mapA.put("spd", Float.valueOf(f4));
        }
        return mapA;
    }
}
