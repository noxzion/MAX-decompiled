package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class gu extends m4b implements h73 {
    public final h73 b;

    public gu(h73 h73Var) {
        this.b = h73Var;
    }

    @Override // defpackage.h73
    public final void b(x63 x63Var) {
        try {
            this.b.b(x63Var);
        } catch (RuntimeException e) {
            if (!(e.getCause() instanceof InterruptedException)) {
                throw e;
            }
            if (x63Var.h()) {
                Thread.currentThread().interrupt();
                return;
            }
            Throwable cause = e.getCause();
            if (x63Var.a(cause)) {
                return;
            }
            xs7.F(cause);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != null && gu.class == obj.getClass()) {
            return Arrays.equals(new Object[]{this.b}, new Object[]{((gu) obj).b});
        }
        return false;
    }

    public final int hashCode() {
        return gu.class.hashCode() + (Arrays.hashCode(new Object[]{this.b}) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.b};
        String[] strArrSplit = "b".length() == 0 ? new String[0] : "b".split(";");
        StringBuilder sb = new StringBuilder();
        sb.append(gu.class.getSimpleName());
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
