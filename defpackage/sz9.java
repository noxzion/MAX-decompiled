package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class sz9 {
    public static final r7e g = new r7e(new my9(19));
    public final String a;
    public final CharSequence b;
    public final int c;
    public final fja d;
    public final Drawable e;
    public final Drawable f;

    public sz9(String str, CharSequence charSequence, int i, fja fjaVar, Drawable drawable, Drawable drawable2) {
        this.a = str;
        this.b = charSequence;
        this.c = i;
        this.d = fjaVar;
        this.e = drawable;
        this.f = drawable2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [fja] */
    public static sz9 a(sz9 sz9Var, CharSequence charSequence, int i, pz9 pz9Var, int i2) {
        String str = sz9Var.a;
        if ((i2 & 2) != 0) {
            charSequence = sz9Var.b;
        }
        CharSequence charSequence2 = charSequence;
        pz9 pz9Var2 = pz9Var;
        if ((i2 & 8) != 0) {
            pz9Var2 = sz9Var.d;
        }
        Drawable drawable = sz9Var.e;
        Drawable drawable2 = sz9Var.f;
        sz9Var.getClass();
        return new sz9(str, charSequence2, i, pz9Var2, drawable, drawable2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sz9)) {
            return false;
        }
        sz9 sz9Var = (sz9) obj;
        return hhd.f(this.a, sz9Var.a) && hhd.f(this.b, sz9Var.b) && this.c == sz9Var.c && hhd.f(this.d, sz9Var.d) && hhd.f(this.e, sz9Var.e) && hhd.f(this.f, sz9Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + us8.h(this.c, me4.f(this.b, this.a.hashCode() * 31, 31), 31)) * 31;
        Drawable drawable = this.e;
        int iHashCode2 = (iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.f;
        return iHashCode2 + (drawable2 != null ? drawable2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OneMeBaseTabItemModel(id=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append((Object) this.b);
        sb.append(", state=");
        int i = this.c;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "Disabled" : "Inactive" : "Active");
        sb.append(", indicator=");
        sb.append(this.d);
        sb.append(", startIcon=");
        sb.append(this.e);
        sb.append(", endIcon=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ sz9(String str, int i, int i2, String str2) {
        this(str, str2, i, rz9.e, null, null);
    }
}
