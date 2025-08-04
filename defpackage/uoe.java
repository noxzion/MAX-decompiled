package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class uoe {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final xu5[] d;
    public int e;

    static {
        int i = oze.a;
        f = Integer.toString(0, 36);
        g = Integer.toString(1, 36);
    }

    public uoe(String str, xu5... xu5VarArr) {
        oyb.d(xu5VarArr.length > 0);
        this.b = str;
        this.d = xu5VarArr;
        this.a = xu5VarArr.length;
        int iG = c49.g(xu5VarArr[0].n);
        this.c = iG == -1 ? c49.g(xu5VarArr[0].m) : iG;
        String str2 = xu5VarArr[0].d;
        str2 = (str2 == null || str2.equals("und")) ? "" : str2;
        int i = xu5VarArr[0].f | 16384;
        for (int i2 = 1; i2 < xu5VarArr.length; i2++) {
            String str3 = xu5VarArr[i2].d;
            if (!str2.equals((str3 == null || str3.equals("und")) ? "" : str3)) {
                e("languages", i2, xu5VarArr[0].d, xu5VarArr[i2].d);
                return;
            } else {
                if (i != (xu5VarArr[i2].f | 16384)) {
                    e("role flags", i2, Integer.toBinaryString(xu5VarArr[0].f), Integer.toBinaryString(xu5VarArr[i2].f));
                    return;
                }
            }
        }
    }

    public static uoe b(Bundle bundle) {
        e8c e8cVarV;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f);
        if (parcelableArrayList == null) {
            po5 po5Var = ws6.b;
            e8cVarV = e8c.X;
        } else {
            e8cVarV = gt0.v(new kce(17), parcelableArrayList);
        }
        return new uoe(bundle.getString(g, ""), (xu5[]) e8cVarV.toArray(new xu5[0]));
    }

    public static void e(String str, int i, String str2, String str3) {
        StringBuilder sbJ = c3d.j("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbJ.append(str3);
        sbJ.append("' (track ");
        sbJ.append(i);
        sbJ.append(")");
        ez3.B("", new IllegalStateException(sbJ.toString()));
    }

    public final uoe a(String str) {
        return new uoe(str, this.d);
    }

    public final xu5 c() {
        return this.d[0];
    }

    public final int d(xu5 xu5Var) {
        int i = 0;
        while (true) {
            xu5[] xu5VarArr = this.d;
            if (i >= xu5VarArr.length) {
                return -1;
            }
            if (xu5Var == xu5VarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uoe.class != obj.getClass()) {
            return false;
        }
        uoe uoeVar = (uoe) obj;
        return this.b.equals(uoeVar.b) && Arrays.equals(this.d, uoeVar.d);
    }

    public final Bundle f() {
        Bundle bundle = new Bundle();
        xu5[] xu5VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(xu5VarArr.length);
        for (xu5 xu5Var : xu5VarArr) {
            arrayList.add(xu5Var.d(true));
        }
        bundle.putParcelableArrayList(f, arrayList);
        bundle.putString(g, this.b);
        return bundle;
    }

    public final int hashCode() {
        if (this.e == 0) {
            this.e = Arrays.hashCode(this.d) + me4.d(527, 31, this.b);
        }
        return this.e;
    }
}
