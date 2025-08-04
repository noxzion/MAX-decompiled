package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class g32 implements pg7 {
    public final Boolean a;
    public final ud0 b;
    public final Drawable c;
    public final Drawable o;

    public g32(Boolean bool, ud0 ud0Var, Drawable drawable, Drawable drawable2) {
        this.a = bool;
        this.b = ud0Var;
        this.c = drawable;
        this.o = drawable2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g32)) {
            return false;
        }
        g32 g32Var = (g32) obj;
        return hhd.f(this.a, g32Var.a) && hhd.f(this.b, g32Var.b) && hhd.f(this.c, g32Var.c) && hhd.f(this.o, g32Var.o);
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return getItemId() == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.b.a.hashCode();
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iD = me4.d((bool == null ? 0 : bool.hashCode()) * 31, 31, this.b.a);
        Drawable drawable = this.c;
        int iHashCode = (iD + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Drawable drawable2 = this.o;
        return iHashCode + (drawable2 != null ? drawable2.hashCode() : 0);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 0;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        g32 g32Var = pg7Var instanceof g32 ? (g32) pg7Var : null;
        if (g32Var == null) {
            return null;
        }
        Boolean bool = this.a;
        Boolean bool2 = g32Var.a;
        if (hhd.f(bool, bool2)) {
            return null;
        }
        return new f32(bool2);
    }

    public final String toString() {
        return "ChatBackground(isSelected=" + this.a + ", backgroundId=" + this.b + ", drawable=" + this.c + ", previewDrawable=" + this.o + ")";
    }
}
