package defpackage;

import android.util.Range;
import android.util.Rational;
import android.util.Size;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class t2f {
    public static final HashMap a;
    public static final kje b;

    static {
        HashMap map = new HashMap();
        a = map;
        b = kje.a;
        HashMap map2 = new HashMap();
        jb0 jb0Var = jb0.d;
        map2.put(1, jb0Var);
        jb0 jb0Var2 = jb0.f;
        map2.put(2, jb0Var2);
        jb0 jb0Var3 = jb0.g;
        map2.put(4096, jb0Var3);
        map2.put(8192, jb0Var3);
        HashMap map3 = new HashMap();
        map3.put(1, jb0Var);
        map3.put(2, jb0Var2);
        map3.put(4096, jb0Var3);
        map3.put(8192, jb0Var3);
        HashMap map4 = new HashMap();
        map4.put(1, jb0Var);
        map4.put(4, jb0Var2);
        map4.put(4096, jb0Var3);
        map4.put(16384, jb0Var3);
        map4.put(2, jb0Var);
        map4.put(8, jb0Var2);
        map4.put(8192, jb0Var3);
        map4.put(32768, jb0Var3);
        HashMap map5 = new HashMap();
        map5.put(256, jb0Var2);
        map5.put(512, jb0.e);
        map.put("video/hevc", map2);
        map.put("video/av01", map3);
        map.put("video/x-vnd.on2.vp9", map4);
        map.put("video/dolby-vision", map5);
    }

    public static jb0 a(int i, String str) {
        jb0 jb0Var;
        Map map = (Map) a.get(str);
        if (map != null && (jb0Var = (jb0) map.get(Integer.valueOf(i))) != null) {
            return jb0Var;
        }
        String.format("Unsupported mime type %s or profile level %d. Data space is unspecified.", str, Integer.valueOf(i));
        return jb0.d;
    }

    public static kb0 b(z90 z90Var, zq4 zq4Var, nb0 nb0Var) {
        e07.p("Dynamic range must be a fully specified dynamic range [provided dynamic range: " + zq4Var + "]", zq4Var.b());
        int i = z90Var.c;
        String str = "video/avc";
        String str2 = i != 1 ? "video/avc" : "video/x-vnd.on2.vp8";
        int i2 = zq4Var.a;
        if (nb0Var == null) {
            g90Var = null;
        } else {
            Set setEmptySet = (Set) cr4.b.get(Integer.valueOf(i2));
            if (setEmptySet == null) {
                setEmptySet = Collections.emptySet();
            }
            Set setEmptySet2 = (Set) cr4.a.get(Integer.valueOf(zq4Var.b));
            if (setEmptySet2 == null) {
                setEmptySet2 = Collections.emptySet();
            }
            for (g90 g90Var : nb0Var.d) {
                if (setEmptySet.contains(Integer.valueOf(g90Var.j)) && setEmptySet2.contains(Integer.valueOf(g90Var.h))) {
                    String str3 = g90Var.b;
                    if (!str2.equals(str3)) {
                        if (i == -1) {
                            zq4Var.toString();
                        }
                    }
                    str2 = str3;
                    break;
                }
            }
            g90Var = null;
        }
        if (g90Var == null) {
            if (i == -1) {
                if (i2 != 1) {
                    if (i2 == 3 || i2 == 4 || i2 == 5) {
                        str = "video/hevc";
                    } else {
                        if (i2 != 6) {
                            throw new UnsupportedOperationException("Unsupported dynamic range: " + zq4Var + "\nNo supported default mime type available.");
                        }
                        str = "video/dolby-vision";
                    }
                }
                str2 = str;
            }
            if (nb0Var == null) {
                zq4Var.toString();
            } else {
                zq4Var.toString();
            }
        }
        if (str2 != null) {
            return new kb0(str2, -1, g90Var != null ? g90Var : null);
        }
        throw new NullPointerException("Null mimeType");
    }

    public static int c(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, Range range) {
        Rational rational = new Rational(i2, i3);
        Rational rational2 = new Rational(i4, i5);
        Rational rational3 = new Rational(i6, i7);
        int iDoubleValue = (int) (new Rational(i8, i9).doubleValue() * rational3.doubleValue() * rational2.doubleValue() * rational.doubleValue() * i);
        if (hwf.l(3, "VideoConfigUtil")) {
            String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) * Frame Rate Ratio(%d / %d) * Width Ratio(%d / %d) * Height Ratio(%d / %d) = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(iDoubleValue));
        }
        if (mb0.f.equals(range)) {
            return iDoubleValue;
        }
        Integer num = (Integer) range.clamp(Integer.valueOf(iDoubleValue));
        int iIntValue = num.intValue();
        if (hwf.l(3, "VideoConfigUtil")) {
            String.format("\nClamped to range %s -> %dbps", range, num);
        }
        return iIntValue;
    }

    public static ib0 d(g90 g90Var) {
        km4 km4VarD = ib0.d();
        String str = g90Var.b;
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        km4VarD.a = str;
        km4VarD.b = Integer.valueOf(g90Var.g);
        km4VarD.o = new Size(g90Var.e, g90Var.f);
        km4VarD.Z = Integer.valueOf(g90Var.d);
        km4VarD.x0 = Integer.valueOf(g90Var.c);
        kje kjeVar = b;
        if (kjeVar == null) {
            throw new NullPointerException("Null inputTimebase");
        }
        km4VarD.c = kjeVar;
        return km4VarD.b();
    }
}
