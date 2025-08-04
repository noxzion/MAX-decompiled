package defpackage;

import java.util.Set;

/* loaded from: classes.dex */
public final class u20 {
    public static final u20 d;
    public final int a;
    public final int b;
    public final gt6 c;

    static {
        u20 u20Var;
        if (oze.a >= 33) {
            ft6 ft6Var = new ft6(4);
            for (int i = 1; i <= 10; i++) {
                ft6Var.a(Integer.valueOf(oze.t(i)));
            }
            u20Var = new u20(2, ft6Var.l());
        } else {
            u20Var = new u20(2, 10);
        }
        d = u20Var;
    }

    public u20(int i, Set set) {
        this.a = i;
        gt6 gt6VarJ = gt6.j(set);
        this.c = gt6VarJ;
        rue it = gt6VarJ.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.b = iMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u20)) {
            return false;
        }
        u20 u20Var = (u20) obj;
        return this.a == u20Var.a && this.b == u20Var.b && oze.a(this.c, u20Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        gt6 gt6Var = this.c;
        return i + (gt6Var == null ? 0 : gt6Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public u20(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
