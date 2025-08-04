package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class ge1 {
    public final long a;
    public final int b;
    public final int c;

    public ge1(int i, int i2, long j) {
        this.a = j;
        this.b = i;
        this.c = i2;
    }

    public static ge1 a(String str) throws NumberFormatException {
        long j = 0;
        int i = 1;
        int i2 = 0;
        for (String str2 : str.split(":")) {
            if (str2.startsWith("d")) {
                i2 = Integer.parseInt(str2.substring(1));
            } else {
                boolean zStartsWith = str2.startsWith("g");
                boolean zStartsWith2 = str2.startsWith("u");
                if (zStartsWith || zStartsWith2) {
                    i = zStartsWith ? 2 : 1;
                    j = Long.parseLong(str2.substring(1));
                } else {
                    char cCharAt = str2.charAt(0);
                    if (Character.isDigit(cCharAt) || cCharAt == '-') {
                        j = Long.parseLong(str2);
                    }
                }
            }
        }
        return new ge1(i, i2, j);
    }

    public static ge1 b(String str) {
        try {
            return a(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String c() {
        return String.valueOf(rf0.a(this.b)) + this.a + ":d" + this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ge1.class != obj.getClass()) {
            return false;
        }
        ge1 ge1Var = (ge1) obj;
        return this.a == ge1Var.a && this.c == ge1Var.c && this.b == ge1Var.b;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.a), hr1.a(this.b), Integer.valueOf(this.c));
    }

    public final String toString() {
        return c();
    }
}
