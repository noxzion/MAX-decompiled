package defpackage;

/* loaded from: classes.dex */
public final class stc {
    public final ytc a;
    public final ytc b;

    public stc(ytc ytcVar, ytc ytcVar2) {
        this.a = ytcVar;
        this.b = ytcVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || stc.class != obj.getClass()) {
            return false;
        }
        stc stcVar = (stc) obj;
        return this.a.equals(stcVar.a) && this.b.equals(stcVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String string;
        ytc ytcVar = this.a;
        String strValueOf = String.valueOf(ytcVar);
        ytc ytcVar2 = this.b;
        if (ytcVar.equals(ytcVar2)) {
            string = "";
        } else {
            String strValueOf2 = String.valueOf(ytcVar2);
            StringBuilder sb = new StringBuilder(strValueOf2.length() + 2);
            sb.append(", ");
            sb.append(strValueOf2);
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder(me4.e(strValueOf.length() + 2, string));
        sb2.append("[");
        sb2.append(strValueOf);
        sb2.append(string);
        sb2.append("]");
        return sb2.toString();
    }
}
