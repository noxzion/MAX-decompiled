package defpackage;

import android.os.Bundle;
import android.util.SparseBooleanArray;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class eya {
    public static final eya b;
    public static final String c;
    public final wi5 a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        oyb.k(!false);
        b = new eya(new wi5(sparseBooleanArray));
        int i = oze.a;
        c = Integer.toString(0, 36);
    }

    public eya(wi5 wi5Var) {
        this.a = wi5Var;
    }

    public static eya c(Bundle bundle) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(c);
        if (integerArrayList == null) {
            return b;
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        for (int i = 0; i < integerArrayList.size(); i++) {
            int iIntValue = integerArrayList.get(i).intValue();
            oyb.k(!false);
            sparseBooleanArray.append(iIntValue, true);
        }
        oyb.k(!false);
        return new eya(new wi5(sparseBooleanArray));
    }

    public final boolean a(int i) {
        return this.a.a.get(i);
    }

    public final boolean b(int... iArr) {
        return this.a.a(iArr);
    }

    public final int d(int i) {
        return this.a.b(i);
    }

    public final int e() {
        return this.a.a.size();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof eya) {
            return this.a.equals(((eya) obj).a);
        }
        return false;
    }

    public final Bundle f() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            wi5 wi5Var = this.a;
            if (i >= wi5Var.a.size()) {
                bundle.putIntegerArrayList(c, arrayList);
                return bundle;
            }
            arrayList.add(Integer.valueOf(wi5Var.b(i)));
            i++;
        }
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
