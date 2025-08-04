package defpackage;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class oge {
    public final float a;
    public final CharSequence b;
    public final boolean c;
    public final boolean d;
    public final int e;
    public final TextUtils.TruncateAt f;
    public final xm8 g;
    public final int h;
    public final int i;
    public final boolean j;

    public /* synthetic */ oge(float f, CharSequence charSequence, boolean z, boolean z2, int i) {
        this(f, charSequence, z, (i & 8) != 0 ? false : z2, Integer.MAX_VALUE, null, null, 0, 0);
    }

    public static oge a(oge ogeVar, CharSequence charSequence, int i, int i2) {
        if ((i2 & 2) != 0) {
            charSequence = ogeVar.b;
        }
        CharSequence charSequence2 = charSequence;
        boolean z = (i2 & 8) != 0 ? ogeVar.d : false;
        if ((i2 & 16) != 0) {
            i = ogeVar.e;
        }
        return new oge(ogeVar.a, charSequence2, ogeVar.c, z, i, ogeVar.f, ogeVar.g, ogeVar.h, ogeVar.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oge)) {
            return false;
        }
        oge ogeVar = (oge) obj;
        return Float.compare(this.a, ogeVar.a) == 0 && hhd.f(this.b, ogeVar.b) && this.c == ogeVar.c && this.d == ogeVar.d && this.e == ogeVar.e && this.f == ogeVar.f && hhd.f(this.g, ogeVar.g) && this.h == ogeVar.h && this.i == ogeVar.i;
    }

    public final int hashCode() {
        int iD = c3d.d(this.e, th2.f(th2.f(me4.f(this.b, Float.hashCode(this.a) * 31, 31), 31, this.c), 31, this.d), 31);
        TextUtils.TruncateAt truncateAt = this.f;
        int iHashCode = (iD + (truncateAt == null ? 0 : truncateAt.hashCode())) * 31;
        xm8 xm8Var = this.g;
        return Integer.hashCode(this.i) + c3d.d(this.h, (iHashCode + (xm8Var != null ? xm8Var.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PreprocessTextResult(textSize=");
        sb.append(this.a);
        sb.append(", text=");
        sb.append((Object) this.b);
        sb.append(", includeFontPadding=");
        sb.append(this.c);
        sb.append(", postProcessing=");
        sb.append(this.d);
        sb.append(", maxLines=");
        sb.append(this.e);
        sb.append(", truncateAt=");
        sb.append(this.f);
        sb.append(", replied=");
        sb.append(this.g);
        sb.append(", startPadding=");
        sb.append(this.h);
        sb.append(", endPadding=");
        return wn6.j(sb, this.i, ")");
    }

    public oge(float f, CharSequence charSequence, boolean z, boolean z2, int i, TextUtils.TruncateAt truncateAt, xm8 xm8Var, int i2, int i3) {
        this.a = f;
        this.b = charSequence;
        this.c = z;
        this.d = z2;
        this.e = i;
        this.f = truncateAt;
        this.g = xm8Var;
        this.h = i2;
        this.i = i3;
        this.j = i != Integer.MAX_VALUE;
    }
}
