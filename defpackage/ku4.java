package defpackage;

import android.graphics.drawable.Drawable;
import java.util.List;

/* loaded from: classes2.dex */
public final class ku4 implements pg7 {
    public final Drawable X;
    public final long Y;
    public final int Z;
    public final int a;
    public final int b;
    public final CharSequence c;
    public final List o;
    public final long w0;

    public ku4(int i, int i2, CharSequence charSequence, List list, Drawable drawable, long j) {
        this.a = i;
        this.b = i2;
        this.c = charSequence;
        this.o = list;
        this.X = drawable;
        this.Y = j;
        this.Z = p9a.a;
        this.w0 = j != 0 ? (Long.MAX_VALUE - Math.abs(j)) - i : i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ku4)) {
            return false;
        }
        ku4 ku4Var = (ku4) obj;
        return this.a == ku4Var.a && this.b == ku4Var.b && hhd.f(this.c, ku4Var.c) && hhd.f(this.o, ku4Var.o) && hhd.f(this.X, ku4Var.X) && this.Y == ku4Var.Y;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.w0;
    }

    public final int hashCode() {
        int iF = c3d.f(this.o, me4.f(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
        Drawable drawable = this.X;
        return Long.hashCode(this.Y) + ((iF + (drawable == null ? 0 : drawable.hashCode())) * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.Z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmojiModel(groupIndex=");
        sb.append(this.a);
        sb.append(", itemIndex=");
        sb.append(this.b);
        sb.append(", defaultValue=");
        sb.append((Object) this.c);
        sb.append(", values=");
        sb.append(this.o);
        sb.append(", drawable=");
        sb.append(this.X);
        sb.append(", animojiId=");
        return wn6.k(sb, this.Y, ")");
    }

    public /* synthetic */ ku4(int i, int i2, CharSequence charSequence, List list, Drawable drawable, long j, int i3) {
        this(i, i2, charSequence, (i3 & 8) != 0 ? hw4.a : list, drawable, (i3 & 32) != 0 ? 0L : j);
    }
}
