package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class toe implements lt0 {
    public static final kce X = new kce(16);
    public final int a;
    public final String b;
    public final vu5[] c;
    public int o;

    public toe(String str, vu5... vu5VarArr) {
        swb.e(vu5VarArr.length > 0);
        this.b = str;
        this.c = vu5VarArr;
        this.a = vu5VarArr.length;
        String str2 = vu5VarArr[0].c;
        str2 = (str2 == null || str2.equals("und")) ? "" : str2;
        int i = vu5VarArr[0].X | 16384;
        for (int i2 = 1; i2 < vu5VarArr.length; i2++) {
            String str3 = vu5VarArr[i2].c;
            if (!str2.equals((str3 == null || str3.equals("und")) ? "" : str3)) {
                b("languages", i2, vu5VarArr[0].c, vu5VarArr[i2].c);
                return;
            } else {
                if (i != (vu5VarArr[i2].X | 16384)) {
                    b("role flags", i2, Integer.toBinaryString(vu5VarArr[0].X), Integer.toBinaryString(vu5VarArr[i2].X));
                    return;
                }
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder sb = new StringBuilder(me4.e(me4.e(str.length() + 78, str2), str3));
        sb.append("Different ");
        sb.append(str);
        sb.append(" combined in one TrackGroup: '");
        sb.append(str2);
        sb.append("' (track 0) and '");
        sb.append(str3);
        sb.append("' (track ");
        sb.append(i);
        sb.append(")");
        oyb.b("", new IllegalStateException(sb.toString()));
    }

    public final int a(vu5 vu5Var) {
        int i = 0;
        while (true) {
            vu5[] vu5VarArr = this.c;
            if (i >= vu5VarArr.length) {
                return -1;
            }
            if (vu5Var == vu5VarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || toe.class != obj.getClass()) {
            return false;
        }
        toe toeVar = (toe) obj;
        return this.a == toeVar.a && this.b.equals(toeVar.b) && Arrays.equals(this.c, toeVar.c);
    }

    public final int hashCode() {
        if (this.o == 0) {
            this.o = me4.d(527, 31, this.b) + Arrays.hashCode(this.c);
        }
        return this.o;
    }
}
