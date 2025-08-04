package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class g62 extends m4b {
    public final long[] b;

    public g62(long[] jArr) {
        this.b = jArr;
    }

    public final boolean equals(Object obj) {
        if (obj != null && g62.class == obj.getClass()) {
            return Arrays.equals(new Object[]{this.b}, new Object[]{((g62) obj).b});
        }
        return false;
    }

    public final int hashCode() {
        return g62.class.hashCode() + (Arrays.hashCode(new Object[]{this.b}) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.b};
        String[] strArrSplit = "b".length() == 0 ? new String[0] : "b".split(";");
        StringBuilder sb = new StringBuilder();
        sb.append(g62.class.getSimpleName());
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
