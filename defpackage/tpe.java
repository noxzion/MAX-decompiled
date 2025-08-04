package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class tpe implements lt0 {
    public final toe a;
    public final int[] b;
    public final int c;
    public final boolean[] o;

    public tpe(toe toeVar, int[] iArr, int i, boolean[] zArr) {
        int length = iArr.length;
        int i2 = toeVar.a;
        swb.e(i2 == length && i2 == zArr.length);
        this.a = toeVar;
        this.b = (int[]) iArr.clone();
        this.c = i;
        this.o = (boolean[]) zArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tpe.class != obj.getClass()) {
            return false;
        }
        tpe tpeVar = (tpe) obj;
        return this.c == tpeVar.c && this.a.equals(tpeVar.a) && Arrays.equals(this.b, tpeVar.b) && Arrays.equals(this.o, tpeVar.o);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.o) + ((((Arrays.hashCode(this.b) + (this.a.hashCode() * 31)) * 31) + this.c) * 31);
    }
}
