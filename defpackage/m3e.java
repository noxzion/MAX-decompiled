package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class m3e {
    public static final m3e g = new m3e(null, 0, 0, hw4.a);
    public final String a;
    public final int b;
    public final int c;
    public final List d;
    public final int e;
    public final boolean f;

    public m3e(String str, int i, int i2, List list) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = list;
        this.e = list.size();
        this.f = list.size() < i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m3e)) {
            return false;
        }
        m3e m3eVar = (m3e) obj;
        return hhd.f(this.a, m3eVar.a) && this.b == m3eVar.b && this.c == m3eVar.c && hhd.f(this.d, m3eVar.d);
    }

    public final int hashCode() {
        String str = this.a;
        return this.d.hashCode() + c3d.d(this.c, c3d.d(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuggestsResult(query=");
        sb.append(this.a);
        sb.append(", cursorPosition=");
        sb.append(this.b);
        sb.append(", totalCount=");
        sb.append(this.c);
        sb.append(", result=");
        return hr1.i(sb, this.d, ")");
    }
}
