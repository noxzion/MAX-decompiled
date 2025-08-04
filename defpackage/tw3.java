package defpackage;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class tw3 implements lt0 {
    public static final tw3 G0 = new tw3("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
    public static final no3 H0 = new no3(8);
    public final boolean A0;
    public final int B0;
    public final int C0;
    public final float D0;
    public final int E0;
    public final float F0;
    public final float X;
    public final int Y;
    public final int Z;
    public final CharSequence a;
    public final Layout.Alignment b;
    public final Layout.Alignment c;
    public final Bitmap o;
    public final float w0;
    public final int x0;
    public final float y0;
    public final float z0;

    public tw3(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5, int i6, float f6) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            swb.e(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.a = charSequence.toString();
        } else {
            this.a = null;
        }
        this.b = alignment;
        this.c = alignment2;
        this.o = bitmap;
        this.X = f;
        this.Y = i;
        this.Z = i2;
        this.w0 = f2;
        this.x0 = i3;
        this.y0 = f4;
        this.z0 = f5;
        this.A0 = z;
        this.B0 = i5;
        this.C0 = i4;
        this.D0 = f3;
        this.E0 = i6;
        this.F0 = f6;
    }

    public final rw3 a() {
        rw3 rw3Var = new rw3();
        rw3Var.a = this.a;
        rw3Var.b = this.o;
        rw3Var.c = this.b;
        rw3Var.d = this.c;
        rw3Var.e = this.X;
        rw3Var.f = this.Y;
        rw3Var.g = this.Z;
        rw3Var.h = this.w0;
        rw3Var.i = this.x0;
        rw3Var.j = this.C0;
        rw3Var.k = this.D0;
        rw3Var.l = this.y0;
        rw3Var.m = this.z0;
        rw3Var.n = this.A0;
        rw3Var.o = this.B0;
        rw3Var.p = this.E0;
        rw3Var.q = this.F0;
        return rw3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tw3.class != obj.getClass()) {
            return false;
        }
        tw3 tw3Var = (tw3) obj;
        if (TextUtils.equals(this.a, tw3Var.a) && this.b == tw3Var.b && this.c == tw3Var.c) {
            Bitmap bitmap = tw3Var.o;
            Bitmap bitmap2 = this.o;
            if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                if (this.X == tw3Var.X && this.Y == tw3Var.Y && this.Z == tw3Var.Z && this.w0 == tw3Var.w0 && this.x0 == tw3Var.x0 && this.y0 == tw3Var.y0 && this.z0 == tw3Var.z0 && this.A0 == tw3Var.A0 && this.B0 == tw3Var.B0 && this.C0 == tw3Var.C0 && this.D0 == tw3Var.D0 && this.E0 == tw3Var.E0 && this.F0 == tw3Var.F0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.o, Float.valueOf(this.X), Integer.valueOf(this.Y), Integer.valueOf(this.Z), Float.valueOf(this.w0), Integer.valueOf(this.x0), Float.valueOf(this.y0), Float.valueOf(this.z0), Boolean.valueOf(this.A0), Integer.valueOf(this.B0), Integer.valueOf(this.C0), Float.valueOf(this.D0), Integer.valueOf(this.E0), Float.valueOf(this.F0)});
    }
}
