package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.UUID;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class xu5 {
    public static final xu5 M = new uu5().a();
    public static final String N = Integer.toString(0, 36);
    public static final String O = Integer.toString(1, 36);
    public static final String P = Integer.toString(2, 36);
    public static final String Q = Integer.toString(3, 36);
    public static final String R = Integer.toString(4, 36);
    public static final String S = Integer.toString(5, 36);
    public static final String T = Integer.toString(6, 36);
    public static final String U = Integer.toString(7, 36);
    public static final String V = Integer.toString(8, 36);
    public static final String W = Integer.toString(9, 36);
    public static final String X = Integer.toString(10, 36);
    public static final String Y = Integer.toString(11, 36);
    public static final String Z = Integer.toString(12, 36);
    public static final String a0 = Integer.toString(13, 36);
    public static final String b0 = Integer.toString(14, 36);
    public static final String c0 = Integer.toString(15, 36);
    public static final String d0 = Integer.toString(16, 36);
    public static final String e0 = Integer.toString(17, 36);
    public static final String f0 = Integer.toString(18, 36);
    public static final String g0 = Integer.toString(19, 36);
    public static final String h0 = Integer.toString(20, 36);
    public static final String i0 = Integer.toString(21, 36);
    public static final String j0 = Integer.toString(22, 36);
    public static final String k0 = Integer.toString(23, 36);
    public static final String l0 = Integer.toString(24, 36);
    public static final String m0 = Integer.toString(25, 36);
    public static final String n0 = Integer.toString(26, 36);
    public static final String o0 = Integer.toString(27, 36);
    public static final String p0 = Integer.toString(28, 36);
    public static final String q0 = Integer.toString(29, 36);
    public static final String r0 = Integer.toString(30, 36);
    public static final String s0 = Integer.toString(31, 36);
    public static final String t0 = Integer.toString(32, 36);
    public final z23 A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public int L;
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final String j;
    public final a39 k;
    public final Object l;
    public final String m;
    public final String n;
    public final int o;
    public final int p;
    public final List q;
    public final xn4 r;
    public final long s;
    public final int t;
    public final int u;
    public final float v;
    public final int w;
    public final float x;
    public final byte[] y;
    public final int z;

    public xu5(uu5 uu5Var) throws MissingResourceException {
        boolean z;
        String str;
        this.a = uu5Var.a;
        String strT = oze.T(uu5Var.d);
        this.d = strT;
        if (uu5Var.c.isEmpty() && uu5Var.b != null) {
            this.c = ws6.n(new y87(strT, uu5Var.b));
            this.b = uu5Var.b;
        } else if (!uu5Var.c.isEmpty() && uu5Var.b == null) {
            List list = uu5Var.c;
            this.c = list;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = ((y87) list.get(0)).b;
                    break;
                }
                y87 y87Var = (y87) it.next();
                if (TextUtils.equals(y87Var.a, strT)) {
                    str = y87Var.b;
                    break;
                }
            }
            this.b = str;
        } else if (uu5Var.c.isEmpty() && uu5Var.b == null) {
            z = true;
            oyb.k(z);
            this.c = uu5Var.c;
            this.b = uu5Var.b;
        } else {
            for (int i = 0; i < uu5Var.c.size(); i++) {
                if (((y87) uu5Var.c.get(i)).b.equals(uu5Var.b)) {
                    z = true;
                    break;
                }
            }
            z = false;
            oyb.k(z);
            this.c = uu5Var.c;
            this.b = uu5Var.b;
        }
        this.e = uu5Var.e;
        this.f = uu5Var.f;
        int i2 = uu5Var.g;
        this.g = i2;
        int i3 = uu5Var.h;
        this.h = i3;
        this.i = i3 != -1 ? i3 : i2;
        this.j = uu5Var.i;
        this.k = uu5Var.j;
        this.l = uu5Var.k;
        this.m = uu5Var.l;
        this.n = uu5Var.m;
        this.o = uu5Var.n;
        this.p = uu5Var.o;
        List list2 = uu5Var.p;
        this.q = list2 == null ? Collections.emptyList() : list2;
        xn4 xn4Var = uu5Var.q;
        this.r = xn4Var;
        this.s = uu5Var.r;
        this.t = uu5Var.s;
        this.u = uu5Var.t;
        this.v = uu5Var.u;
        int i4 = uu5Var.v;
        this.w = i4 == -1 ? 0 : i4;
        float f = uu5Var.w;
        this.x = f == -1.0f ? 1.0f : f;
        this.y = uu5Var.x;
        this.z = uu5Var.y;
        this.A = uu5Var.z;
        this.B = uu5Var.A;
        this.C = uu5Var.B;
        this.D = uu5Var.C;
        int i5 = uu5Var.D;
        this.E = i5 == -1 ? 0 : i5;
        int i6 = uu5Var.E;
        this.F = i6 != -1 ? i6 : 0;
        this.G = uu5Var.F;
        this.H = uu5Var.G;
        this.I = uu5Var.H;
        this.J = uu5Var.I;
        int i7 = uu5Var.J;
        if (i7 != 0 || xn4Var == null) {
            this.K = i7;
        } else {
            this.K = 1;
        }
    }

    public static String e(xu5 xu5Var) {
        String str;
        int i;
        if (xu5Var == null) {
            return "null";
        }
        StringBuilder sbL = hr1.l("id=");
        sbL.append(xu5Var.a);
        sbL.append(", mimeType=");
        sbL.append(xu5Var.n);
        String str2 = xu5Var.m;
        if (str2 != null) {
            sbL.append(", container=");
            sbL.append(str2);
        }
        int i2 = xu5Var.i;
        if (i2 != -1) {
            sbL.append(", bitrate=");
            sbL.append(i2);
        }
        String str3 = xu5Var.j;
        if (str3 != null) {
            sbL.append(", codecs=");
            sbL.append(str3);
        }
        xn4 xn4Var = xu5Var.r;
        if (xn4Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i3 = 0; i3 < xn4Var.o; i3++) {
                UUID uuid = xn4Var.a[i3].b;
                if (uuid.equals(yu0.b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(yu0.c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(yu0.e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(yu0.d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(yu0.a)) {
                    linkedHashSet.add("universal");
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
            }
            sbL.append(", drm=[");
            new o15(String.valueOf(','), 1).a(sbL, linkedHashSet.iterator());
            sbL.append(']');
        }
        int i4 = xu5Var.t;
        if (i4 != -1 && (i = xu5Var.u) != -1) {
            sbL.append(", res=");
            sbL.append(i4);
            sbL.append("x");
            sbL.append(i);
        }
        z23 z23Var = xu5Var.A;
        if (z23Var != null) {
            int i5 = z23Var.f;
            int i6 = z23Var.e;
            if ((i6 != -1 && i5 != -1) || z23Var.e()) {
                sbL.append(", color=");
                if (z23Var.e()) {
                    String strC = z23.c(z23Var.a);
                    String strB = z23.b(z23Var.b);
                    String strD = z23.d(z23Var.c);
                    int i7 = oze.a;
                    Locale locale = Locale.US;
                    str = strC + "/" + strB + "/" + strD;
                } else {
                    str = "NA/NA/NA";
                }
                sbL.append(str + "/" + ((i6 == -1 || i5 == -1) ? "NA/NA" : i6 + "/" + i5));
            }
        }
        float f = xu5Var.v;
        if (f != -1.0f) {
            sbL.append(", fps=");
            sbL.append(f);
        }
        int i8 = xu5Var.B;
        if (i8 != -1) {
            sbL.append(", channels=");
            sbL.append(i8);
        }
        int i9 = xu5Var.C;
        if (i9 != -1) {
            sbL.append(", sample_rate=");
            sbL.append(i9);
        }
        String str4 = xu5Var.d;
        if (str4 != null) {
            sbL.append(", language=");
            sbL.append(str4);
        }
        List list = xu5Var.c;
        if (!list.isEmpty()) {
            sbL.append(", labels=[");
            new o15(String.valueOf(','), 1).a(sbL, list.iterator());
            sbL.append("]");
        }
        int i10 = xu5Var.e;
        if (i10 != 0) {
            sbL.append(", selectionFlags=[");
            o15 o15Var = new o15(String.valueOf(','), 1);
            int i11 = oze.a;
            ArrayList arrayList = new ArrayList();
            if ((i10 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i10 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i10 & 2) != 0) {
                arrayList.add("forced");
            }
            o15Var.a(sbL, arrayList.iterator());
            sbL.append("]");
        }
        int i12 = xu5Var.f;
        if (i12 != 0) {
            sbL.append(", roleFlags=[");
            o15 o15Var2 = new o15(String.valueOf(','), 1);
            int i13 = oze.a;
            ArrayList arrayList2 = new ArrayList();
            if ((1 & i12) != 0) {
                arrayList2.add("main");
            }
            if ((i12 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i12 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i12 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i12 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i12 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i12 & 64) != 0) {
                arrayList2.add("caption");
            }
            if ((i12 & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i12 & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i12 & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i12 & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i12 & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i12 & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i12 & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i12 & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            o15Var2.a(sbL, arrayList2.iterator());
            sbL.append("]");
        }
        Object obj = xu5Var.l;
        if (obj != null) {
            sbL.append(", customData=");
            sbL.append(obj);
        }
        return sbL.toString();
    }

    public final uu5 a() {
        uu5 uu5Var = new uu5();
        uu5Var.a = this.a;
        uu5Var.b = this.b;
        uu5Var.c = this.c;
        uu5Var.d = this.d;
        uu5Var.e = this.e;
        uu5Var.f = this.f;
        uu5Var.g = this.g;
        uu5Var.h = this.h;
        uu5Var.i = this.j;
        uu5Var.j = this.k;
        uu5Var.k = this.l;
        uu5Var.l = this.m;
        uu5Var.m = this.n;
        uu5Var.n = this.o;
        uu5Var.o = this.p;
        uu5Var.p = this.q;
        uu5Var.q = this.r;
        uu5Var.r = this.s;
        uu5Var.s = this.t;
        uu5Var.t = this.u;
        uu5Var.u = this.v;
        uu5Var.v = this.w;
        uu5Var.w = this.x;
        uu5Var.x = this.y;
        uu5Var.y = this.z;
        uu5Var.z = this.A;
        uu5Var.A = this.B;
        uu5Var.B = this.C;
        uu5Var.C = this.D;
        uu5Var.D = this.E;
        uu5Var.E = this.F;
        uu5Var.F = this.G;
        uu5Var.G = this.H;
        uu5Var.H = this.I;
        uu5Var.I = this.J;
        uu5Var.J = this.K;
        return uu5Var;
    }

    public final int b() {
        int i;
        int i2 = this.t;
        if (i2 == -1 || (i = this.u) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public final boolean c(xu5 xu5Var) {
        List list = this.q;
        if (list.size() != xu5Var.q.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) xu5Var.q.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final Bundle d(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString(N, this.a);
        bundle.putString(O, this.b);
        List<y87> list = this.c;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
        for (y87 y87Var : list) {
            y87Var.getClass();
            Bundle bundle2 = new Bundle();
            String str = y87Var.a;
            if (str != null) {
                bundle2.putString(y87.c, str);
            }
            bundle2.putString(y87.d, y87Var.b);
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(t0, arrayList);
        bundle.putString(P, this.d);
        bundle.putInt(Q, this.e);
        bundle.putInt(R, this.f);
        bundle.putInt(S, this.g);
        bundle.putInt(T, this.h);
        bundle.putString(U, this.j);
        if (!z) {
            bundle.putParcelable(V, this.k);
        }
        bundle.putString(W, this.m);
        bundle.putString(X, this.n);
        bundle.putInt(Y, this.o);
        int i = 0;
        while (true) {
            List list2 = this.q;
            if (i >= list2.size()) {
                break;
            }
            bundle.putByteArray(Z + "_" + Integer.toString(i, 36), (byte[]) list2.get(i));
            i++;
        }
        bundle.putParcelable(a0, this.r);
        bundle.putLong(b0, this.s);
        bundle.putInt(c0, this.t);
        bundle.putInt(d0, this.u);
        bundle.putFloat(e0, this.v);
        bundle.putInt(f0, this.w);
        bundle.putFloat(g0, this.x);
        bundle.putByteArray(h0, this.y);
        bundle.putInt(i0, this.z);
        z23 z23Var = this.A;
        if (z23Var != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt(z23.j, z23Var.a);
            bundle3.putInt(z23.k, z23Var.b);
            bundle3.putInt(z23.l, z23Var.c);
            bundle3.putByteArray(z23.m, z23Var.d);
            bundle3.putInt(z23.n, z23Var.e);
            bundle3.putInt(z23.o, z23Var.f);
            bundle.putBundle(j0, bundle3);
        }
        bundle.putInt(k0, this.B);
        bundle.putInt(l0, this.C);
        bundle.putInt(m0, this.D);
        bundle.putInt(n0, this.E);
        bundle.putInt(o0, this.F);
        bundle.putInt(p0, this.G);
        bundle.putInt(r0, this.I);
        bundle.putInt(s0, this.J);
        bundle.putInt(q0, this.K);
        return bundle;
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || xu5.class != obj.getClass()) {
            return false;
        }
        xu5 xu5Var = (xu5) obj;
        int i2 = this.L;
        if (i2 == 0 || (i = xu5Var.L) == 0 || i2 == i) {
            return this.e == xu5Var.e && this.f == xu5Var.f && this.g == xu5Var.g && this.h == xu5Var.h && this.o == xu5Var.o && this.s == xu5Var.s && this.t == xu5Var.t && this.u == xu5Var.u && this.w == xu5Var.w && this.z == xu5Var.z && this.B == xu5Var.B && this.C == xu5Var.C && this.D == xu5Var.D && this.E == xu5Var.E && this.F == xu5Var.F && this.G == xu5Var.G && this.I == xu5Var.I && this.J == xu5Var.J && this.K == xu5Var.K && Float.compare(this.v, xu5Var.v) == 0 && Float.compare(this.x, xu5Var.x) == 0 && Objects.equals(this.a, xu5Var.a) && Objects.equals(this.b, xu5Var.b) && this.c.equals(xu5Var.c) && Objects.equals(this.j, xu5Var.j) && Objects.equals(this.m, xu5Var.m) && Objects.equals(this.n, xu5Var.n) && Objects.equals(this.d, xu5Var.d) && Arrays.equals(this.y, xu5Var.y) && Objects.equals(this.k, xu5Var.k) && Objects.equals(this.A, xu5Var.A) && Objects.equals(this.r, xu5Var.r) && c(xu5Var) && Objects.equals(this.l, xu5Var.l);
        }
        return false;
    }

    public final xu5 f(xu5 xu5Var) {
        String str;
        float f;
        String str2;
        int i;
        int i2;
        if (this == xu5Var) {
            return this;
        }
        int iG = c49.g(this.n);
        String str3 = xu5Var.a;
        String str4 = xu5Var.b;
        if (str4 == null) {
            str4 = this.b;
        }
        List list = xu5Var.c;
        if (list.isEmpty()) {
            list = this.c;
        }
        if ((iG != 3 && iG != 1) || (str = xu5Var.d) == null) {
            str = this.d;
        }
        int i3 = this.g;
        if (i3 == -1) {
            i3 = xu5Var.g;
        }
        int i4 = this.h;
        if (i4 == -1) {
            i4 = xu5Var.h;
        }
        String str5 = this.j;
        if (str5 == null) {
            String strV = oze.v(iG, xu5Var.j);
            if (oze.e0(strV).length == 1) {
                str5 = strV;
            }
        }
        a39 a39VarB = xu5Var.k;
        a39 a39Var = this.k;
        if (a39Var != null) {
            a39VarB = a39Var.b(a39VarB);
        }
        float f2 = this.v;
        if (f2 == -1.0f && iG == 2) {
            f2 = xu5Var.v;
        }
        int i5 = this.e | xu5Var.e;
        int i6 = this.f | xu5Var.f;
        ArrayList arrayList = new ArrayList();
        xn4 xn4Var = xu5Var.r;
        if (xn4Var != null) {
            vn4[] vn4VarArr = xn4Var.a;
            int length = vn4VarArr.length;
            f = f2;
            int i7 = 0;
            while (i7 < length) {
                int i8 = length;
                vn4 vn4Var = vn4VarArr[i7];
                vn4[] vn4VarArr2 = vn4VarArr;
                if (vn4Var.X != null) {
                    arrayList.add(vn4Var);
                }
                i7++;
                length = i8;
                vn4VarArr = vn4VarArr2;
            }
            str2 = xn4Var.c;
        } else {
            f = f2;
            str2 = null;
        }
        xn4 xn4Var2 = this.r;
        if (xn4Var2 != null) {
            if (str2 == null) {
                str2 = xn4Var2.c;
            }
            int size = arrayList.size();
            vn4[] vn4VarArr3 = xn4Var2.a;
            int length2 = vn4VarArr3.length;
            int i9 = 0;
            while (true) {
                String str6 = str2;
                if (i9 >= length2) {
                    break;
                }
                vn4 vn4Var2 = vn4VarArr3[i9];
                vn4[] vn4VarArr4 = vn4VarArr3;
                if (vn4Var2.X != null) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size) {
                            i = size;
                            i2 = length2;
                            arrayList.add(vn4Var2);
                            break;
                        }
                        i = size;
                        i2 = length2;
                        if (((vn4) arrayList.get(i10)).b.equals(vn4Var2.b)) {
                            break;
                        }
                        i10++;
                        length2 = i2;
                        size = i;
                    }
                } else {
                    i = size;
                    i2 = length2;
                }
                i9++;
                str2 = str6;
                vn4VarArr3 = vn4VarArr4;
                length2 = i2;
                size = i;
            }
        }
        xn4 xn4Var3 = arrayList.isEmpty() ? null : new xn4(str2, arrayList);
        uu5 uu5VarA = a();
        uu5VarA.a = str3;
        uu5VarA.b = str4;
        uu5VarA.c = ws6.j(list);
        uu5VarA.d = str;
        uu5VarA.e = i5;
        uu5VarA.f = i6;
        uu5VarA.g = i3;
        uu5VarA.h = i4;
        uu5VarA.i = str5;
        uu5VarA.j = a39VarB;
        uu5VarA.q = xn4Var3;
        uu5VarA.u = f;
        uu5VarA.H = xu5Var.I;
        uu5VarA.I = xu5Var.J;
        return new xu5(uu5VarA);
    }

    public final int hashCode() {
        if (this.L == 0) {
            String str = this.a;
            int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.b;
            int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.d;
            int iHashCode3 = (((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31;
            String str4 = this.j;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            a39 a39Var = this.k;
            int iHashCode5 = (iHashCode4 + (a39Var == null ? 0 : a39Var.hashCode())) * 31;
            Object obj = this.l;
            int iHashCode6 = (iHashCode5 + (obj == null ? 0 : obj.hashCode())) * 31;
            String str5 = this.m;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.n;
            this.L = ((((((((((((((((((((Float.floatToIntBits(this.x) + ((((Float.floatToIntBits(this.v) + ((((((((((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.o) * 31) + ((int) this.s)) * 31) + this.t) * 31) + this.u) * 31)) * 31) + this.w) * 31)) * 31) + this.z) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31) + this.F) * 31) + this.G) * 31) + this.I) * 31) + this.J) * 31) + this.K;
        }
        return this.L;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.m);
        sb.append(", ");
        sb.append(this.n);
        sb.append(", ");
        sb.append(this.j);
        sb.append(", ");
        sb.append(this.i);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.t);
        sb.append(", ");
        sb.append(this.u);
        sb.append(", ");
        sb.append(this.v);
        sb.append(", ");
        sb.append(this.A);
        sb.append("], [");
        sb.append(this.B);
        sb.append(", ");
        return wn6.j(sb, this.C, "])");
    }
}
