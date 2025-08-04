package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class ii3 {
    public static final ii3 e = new ii3("", hi3.o, "");
    public final String a;
    public final String b;
    public final hi3 c;
    public String d = null;

    public ii3(String str, hi3 hi3Var, String str2) {
        this.a = str;
        this.c = hi3Var;
        this.b = str2;
    }

    public final String a() {
        if (!equals(e)) {
            if (this.c != hi3.o) {
                String str = this.b;
                boolean zQ = r1g.q(str);
                String str2 = this.a;
                if (!zQ) {
                    return r1g.p(str2) ? "" : str2;
                }
                if (this.d == null) {
                    this.d = str2 + " " + str;
                }
                return this.d;
            }
        }
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ii3)) {
            return false;
        }
        ii3 ii3Var = (ii3) obj;
        return this.c == ii3Var.c && Objects.equals(this.a, ii3Var.a) && this.b.equals(ii3Var.b);
    }

    public final int hashCode() {
        return Objects.hashCode(this.c) + ((Objects.hashCode(this.b) + (Objects.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbN = me4.n(ii3.class.getSimpleName(), "type=");
        sbN.append(this.c);
        sbN.append(",f=");
        sbN.append(r1g.q(this.a));
        sbN.append(",l=");
        sbN.append(r1g.q(this.b));
        return sbN.toString();
    }
}
