package defpackage;

/* loaded from: classes2.dex */
public final class iy {
    public final CharSequence a;
    public final String b;
    public final Integer c;
    public final Integer d;

    public iy(CharSequence charSequence, String str, Integer num, Integer num2) {
        this.a = charSequence;
        this.b = str;
        this.c = num;
        this.d = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iy)) {
            return false;
        }
        iy iyVar = (iy) obj;
        return hhd.f(this.a, iyVar.a) && hhd.f(this.b, iyVar.b) && hhd.f(this.c, iyVar.c) && hhd.f(this.d, iyVar.d);
    }

    public final int hashCode() {
        CharSequence charSequence = this.a;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "AttachDescription(description=" + ((Object) this.a) + ", image=" + this.b + ", placeholder=" + this.c + ", count=" + this.d + ")";
    }
}
