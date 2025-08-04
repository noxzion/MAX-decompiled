package defpackage;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public final class us7 extends m4b {
    public final ts7 b;
    public final List c;

    public us7(ts7 ts7Var, List list) {
        this.b = ts7Var;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == null || us7.class != obj.getClass()) {
            return false;
        }
        us7 us7Var = (us7) obj;
        return Arrays.equals(new Object[]{this.b, this.c}, new Object[]{us7Var.b, us7Var.c});
    }

    public final int hashCode() {
        return us7.class.hashCode() + (Arrays.hashCode(new Object[]{this.b, this.c}) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.b, this.c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb = new StringBuilder();
        sb.append(us7.class.getSimpleName());
        sb.append("[");
        for (int i = 0; i < strArrSplit.length; i++) {
            sb.append(strArrSplit[i]);
            sb.append("=");
            sb.append(objArr[i]);
            if (i != strArrSplit.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
