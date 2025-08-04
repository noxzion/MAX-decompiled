package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class p3f implements s3e {
    public static final Size Z = new Size(1280, 720);
    public static final Range w0 = new Range(1, 60);
    public final zq4 X;
    public final Range Y;
    public final String a;
    public final kje b;
    public final mb0 c;
    public final Size o;

    public p3f(String str, kje kjeVar, mb0 mb0Var, Size size, zq4 zq4Var, Range range) {
        this.a = str;
        this.b = kjeVar;
        this.c = mb0Var;
        this.o = size;
        this.X = zq4Var;
        this.Y = range;
    }

    @Override // defpackage.s3e
    public final Object get() {
        Integer num;
        Range range = y4e.p;
        Range range2 = this.Y;
        int iIntValue = !Objects.equals(range2, range) ? ((Integer) w0.clamp((Integer) range2.getUpper())).intValue() : 30;
        Integer numValueOf = Integer.valueOf(iIntValue);
        boolean zEquals = Objects.equals(range2, range);
        Object obj = range2;
        if (!zEquals) {
            obj = "<UNSPECIFIED>";
        }
        String.format("Default resolved frame rate: %dfps. [Expected operating range: %s]", numValueOf, obj);
        Range range3 = this.c.c;
        zq4 zq4Var = this.X;
        int i = zq4Var.b;
        Size size = this.o;
        int width = size.getWidth();
        Size size2 = Z;
        int iC = t2f.c(14000000, i, 8, iIntValue, 30, width, size2.getWidth(), size.getHeight(), size2.getHeight(), range3);
        HashMap map = cr4.e;
        String str = this.a;
        Map map2 = (Map) map.get(str);
        int iIntValue2 = (map2 == null || (num = (Integer) map2.get(zq4Var)) == null) ? -1 : num.intValue();
        jb0 jb0VarA = t2f.a(iIntValue2, str);
        km4 km4VarD = ib0.d();
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        km4VarD.a = str;
        kje kjeVar = this.b;
        if (kjeVar == null) {
            throw new NullPointerException("Null inputTimebase");
        }
        km4VarD.c = kjeVar;
        km4VarD.o = size;
        km4VarD.x0 = Integer.valueOf(iC);
        km4VarD.Z = Integer.valueOf(iIntValue);
        km4VarD.b = Integer.valueOf(iIntValue2);
        km4VarD.Y = jb0VarA;
        return km4VarD.b();
    }
}
