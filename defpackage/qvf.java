package defpackage;

/* loaded from: classes2.dex */
public final class qvf {
    public final wu5 a;
    public final String b;

    public qvf(wu5 wu5Var, String str) {
        this.a = wu5Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qvf.class != obj.getClass()) {
            return false;
        }
        qvf qvfVar = (qvf) obj;
        wu5 wu5Var = qvfVar.a;
        wu5 wu5Var2 = this.a;
        if (wu5Var2 == null ? wu5Var != null : !wu5Var2.equals(wu5Var)) {
            return false;
        }
        String str = qvfVar.b;
        String str2 = this.b;
        return str2 != null ? str2.equals(str) : str == null;
    }

    public final int hashCode() {
        wu5 wu5Var = this.a;
        int iHashCode = (wu5Var != null ? wu5Var.hashCode() : 0) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("YtFile{format=");
        sb.append(this.a);
        sb.append(", url='");
        return wn6.l(sb, this.b, "'}");
    }
}
