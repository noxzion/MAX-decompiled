package defpackage;

import java.util.EnumMap;

/* loaded from: classes2.dex */
public final class ac9 {
    public k88 a;
    public k88 b;
    public k88 c;
    public k88 d;

    public ac9(k88 k88Var, k88 k88Var2, k88 k88Var3, k88 k88Var4) {
        this.a = k88Var;
        this.b = k88Var2;
        this.c = k88Var3;
        this.d = k88Var4;
    }

    public final EnumMap a() {
        EnumMap enumMap = new EnumMap(j88.class);
        enumMap.put((EnumMap) j88.a, (j88) this.a);
        enumMap.put((EnumMap) j88.b, (j88) this.b);
        enumMap.put((EnumMap) j88.c, (j88) this.c);
        enumMap.put((EnumMap) j88.o, (j88) this.d);
        return enumMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac9)) {
            return false;
        }
        ac9 ac9Var = (ac9) obj;
        return this.a == ac9Var.a && this.b == ac9Var.b && this.c == ac9Var.c && this.d == ac9Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "MutableMediaOptions(audioState=" + this.a + ", videoState=" + this.b + ", screenshareState=" + this.c + ", movieSharingState=" + this.d + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ac9() {
        k88 k88Var = k88.a;
        this(k88Var, k88Var, k88Var, k88Var);
    }
}
