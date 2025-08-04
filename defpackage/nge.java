package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.widget.TextView;
import java.util.EnumMap;

/* loaded from: classes2.dex */
public final class nge {
    public final boolean a;
    public final EnumMap b;
    public final EnumMap c;
    public final boolean d;
    public final long e;
    public final String f;
    public final int g;

    public nge(boolean z, EnumMap enumMap, EnumMap enumMap2, boolean z2, long j, String str, int i) {
        this.a = z;
        this.b = enumMap;
        this.c = enumMap2;
        this.d = z2;
        this.e = j;
        this.f = str;
        this.g = i;
    }

    public final void a(TextPaint textPaint, DisplayMetrics displayMetrics, yq4 yq4Var) {
        textPaint.setTypeface(Typeface.create(Typeface.create(this.f, 0), me4.b(this.g), false));
        textPaint.setLetterSpacing(ah4.d(this.e, displayMetrics));
        EnumMap enumMap = this.b;
        ah4 ah4Var = (ah4) enumMap.get(yq4Var);
        if (ah4Var == null) {
            ah4Var = (ah4) o23.U(enumMap.values());
        }
        textPaint.setTextSize(ah4.d(ah4Var.a, displayMetrics));
        textPaint.setLinearText(true);
        textPaint.setSubpixelText(true);
        textPaint.setAntiAlias(true);
    }

    public final void b(TextView textView, yq4 yq4Var) {
        textView.setTag(m9a.a, this);
        EnumMap enumMap = this.b;
        ah4 ah4Var = (ah4) enumMap.get(yq4Var);
        if (ah4Var == null) {
            ah4Var = (ah4) o23.U(enumMap.values());
        }
        textView.setAllCaps(this.a);
        long j = ah4Var.a;
        textView.setTextSize((int) (j >> 32), ah4.e(j));
        EnumMap enumMap2 = this.c;
        ah4 ah4Var2 = (ah4) enumMap2.get(yq4Var);
        if (ah4Var2 == null) {
            ah4Var2 = (ah4) o23.U(enumMap2.values());
        }
        textView.setLineHeight((int) ah4.d(ah4Var2.a, textView.getResources().getDisplayMetrics()));
        textView.setIncludeFontPadding(this.d);
        textView.setLetterSpacing(ah4.d(this.e, textView.getResources().getDisplayMetrics()));
        textView.setTypeface(Typeface.create(Typeface.create(this.f, 0), me4.b(this.g), false));
    }

    public final EnumMap e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nge)) {
            return false;
        }
        nge ngeVar = (nge) obj;
        return this.a == ngeVar.a && hhd.f(this.b, ngeVar.b) && hhd.f(this.c, ngeVar.c) && this.d == ngeVar.d && this.e == ngeVar.e && hhd.f(this.f, ngeVar.f) && this.g == ngeVar.g;
    }

    public final EnumMap f() {
        return this.b;
    }

    public final long g(yq4 yq4Var) {
        EnumMap enumMap = this.b;
        ah4 ah4Var = (ah4) enumMap.get(yq4Var);
        return ah4Var != null ? ah4Var.a : ((ah4) o23.U(enumMap.values())).a;
    }

    public final int hashCode() {
        return hr1.t(this.g) + me4.d(sxe.m(th2.f((this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31, 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        String strK = wn6.k(new StringBuilder("Dimension(encodedValue="), this.e, ")");
        StringBuilder sb = new StringBuilder("TextStyle(textAllCaps=");
        sb.append(this.a);
        sb.append(", textSizes=");
        sb.append(this.b);
        sb.append(", lineHeights=");
        sb.append(this.c);
        sb.append(", includeFontPadding=");
        sb.append(this.d);
        sb.append(", letterSpacing=");
        sb.append(strK);
        sb.append(", fontFamily=");
        sb.append(this.f);
        sb.append(", fontWeight=");
        int i = this.g;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "Bold" : "Semibold" : "Medium" : "Regular");
        sb.append(")");
        return sb.toString();
    }

    public nge(boolean z, long j, long j2, boolean z2, long j3, String str, int i) {
        EnumMap enumMap = new EnumMap(yq4.class);
        yq4 yq4Var = yq4.b;
        EnumMap enumMapK = c3d.k(j, enumMap, yq4Var, yq4.class);
        enumMapK.put((EnumMap) yq4Var, (yq4) new ah4(j2));
        this(z, enumMap, enumMapK, z2, j3, str, i);
    }
}
