package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* loaded from: classes.dex */
public abstract class gt6 extends ns6 implements Set {
    public static final /* synthetic */ int c = 0;
    public transient ws6 b;

    public static int h(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (iHighestOneBit * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    public static gt6 i(int i, Object... objArr) {
        if (i == 0) {
            return k8c.y0;
        }
        if (i == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new ejd(obj);
        }
        int iH = h(i);
        Object[] objArr2 = new Object[iH];
        int i2 = iH - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj2 = objArr[i5];
            if (obj2 == null) {
                throw new NullPointerException(wn6.h(i5, "at index "));
            }
            int iHashCode = obj2.hashCode();
            int iE = gp0.E(iHashCode);
            while (true) {
                int i6 = iE & i2;
                Object obj3 = objArr2[i6];
                if (obj3 == null) {
                    objArr[i4] = obj2;
                    objArr2[i6] = obj2;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                iE++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new ejd(obj4);
        }
        if (h(i4) < iH / 2) {
            return i(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new k8c(i3, i2, i4, objArr, objArr2);
    }

    public static gt6 j(Collection collection) {
        if ((collection instanceof gt6) && !(collection instanceof SortedSet)) {
            gt6 gt6Var = (gt6) collection;
            if (!gt6Var.f()) {
                return gt6Var;
            }
        }
        Object[] array = collection.toArray();
        return i(array.length, array);
    }

    @Override // defpackage.ns6
    public ws6 a() {
        ws6 ws6Var = this.b;
        if (ws6Var != null) {
            return ws6Var;
        }
        ws6 ws6VarK = k();
        this.b = ws6VarK;
        return ws6VarK;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof gt6) && l() && ((gt6) obj).l() && hashCode() != obj.hashCode()) {
            return false;
        }
        return gp0.i(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return gp0.v(this);
    }

    public ws6 k() {
        Object[] array = toArray(ns6.a);
        po5 po5Var = ws6.b;
        return ws6.h(array.length, array);
    }

    public boolean l() {
        return this instanceof k8c;
    }
}
