package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public final class ind extends Drawable.ConstantState {
    public final hu4 a;
    public int b;
    public final int c = 0;
    public final int d = 0;
    public final it4 e;

    public ind(hu4 hu4Var, int i, it4 it4Var) {
        this.a = hu4Var;
        this.b = i;
        this.e = it4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ind)) {
            return false;
        }
        ind indVar = (ind) obj;
        return hhd.f(this.a, indVar.a) && this.b == indVar.b && this.c == indVar.c && this.d == indVar.d && hhd.f(this.e, indVar.e);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    public final int hashCode() {
        return this.e.hashCode() + c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new hnd(this);
    }

    public final String toString() {
        return "SpriteEmojiDrawableState(location=" + this.a + ", size=" + this.b + ", paddingHorizontal=" + this.c + ", paddingVertical=" + this.d + ", bitmapResolver=" + this.e + ")";
    }
}
