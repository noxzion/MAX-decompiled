package defpackage;

import android.util.SparseBooleanArray;

/* loaded from: classes.dex */
public final class dya implements lt0 {
    public final vi5 a;

    static {
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        swb.h(!false);
        new vi5(sparseBooleanArray);
    }

    public dya(vi5 vi5Var) {
        this.a = vi5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof dya) {
            return this.a.equals(((dya) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
