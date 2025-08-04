package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class ec9 {
    public Object[] a;
    public int b;

    public ec9(int i) {
        this.a = i == 0 ? swb.b : new Object[i];
    }

    public final void a(int i, Object obj) {
        int i2;
        if (i < 0 || i > (i2 = this.b)) {
            StringBuilder sbM = me4.m(i, "Index ", " must be in 0..");
            sbM.append(this.b);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        int i3 = i2 + 1;
        Object[] objArr = this.a;
        if (objArr.length < i3) {
            this.a = Arrays.copyOf(objArr, Math.max(i3, (objArr.length * 3) / 2));
        }
        Object[] objArr2 = this.a;
        int i4 = this.b;
        if (i != i4) {
            cs.Q(i + 1, i, i4, objArr2, objArr2);
        }
        objArr2[i] = obj;
        this.b++;
    }

    public final void b(Object obj) {
        int i = this.b + 1;
        Object[] objArr = this.a;
        if (objArr.length < i) {
            this.a = Arrays.copyOf(objArr, Math.max(i, (objArr.length * 3) / 2));
        }
        Object[] objArr2 = this.a;
        int i2 = this.b;
        objArr2[i2] = obj;
        this.b = i2 + 1;
    }

    public final Object c(int i) {
        if (i >= 0 && i < this.b) {
            return this.a[i];
        }
        StringBuilder sbM = me4.m(i, "Index ", " must be in 0..");
        sbM.append(this.b - 1);
        throw new IndexOutOfBoundsException(sbM.toString());
    }

    public final void d(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.b)) {
            StringBuilder sbM = me4.m(i, "Index ", " must be in 0..");
            sbM.append(this.b - 1);
            throw new IndexOutOfBoundsException(sbM.toString());
        }
        Object[] objArr = this.a;
        Object obj = objArr[i];
        if (i != i2 - 1) {
            cs.Q(i, i + 1, i2, objArr, objArr);
        }
        int i3 = this.b - 1;
        this.b = i3;
        objArr[i3] = null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ec9) {
            ec9 ec9Var = (ec9) obj;
            int i = ec9Var.b;
            int i2 = this.b;
            if (i == i2) {
                Object[] objArr = this.a;
                Object[] objArr2 = ec9Var.a;
                fz6 fz6VarS = gwf.S(0, i2);
                int i3 = fz6VarS.a;
                int i4 = fz6VarS.b;
                if (i3 > i4) {
                    return true;
                }
                while (hhd.f(objArr[i3], objArr2[i3])) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object[] objArr = this.a;
        int i = this.b;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        c0 c0Var = new c0(3, this);
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        Object[] objArr = this.a;
        int i = this.b;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                sb.append((CharSequence) "]");
                break;
            }
            Object obj = objArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) c0Var.invoke(obj));
            i2++;
        }
        return sb.toString();
    }

    public /* synthetic */ ec9() {
        this(16);
    }
}
