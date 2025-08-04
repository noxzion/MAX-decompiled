package defpackage;

import android.graphics.Color;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class aja {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public aja(int i, int i2) {
        this.a = Color.red(i);
        this.b = Color.green(i);
        this.c = Color.blue(i);
        this.d = i;
        this.e = i2;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        int i = this.d;
        int iE = j33.e(-1, 4.5f, i);
        int iE2 = j33.e(-1, 3.0f, i);
        if (iE != -1 && iE2 != -1) {
            this.h = j33.h(-1, iE);
            this.g = j33.h(-1, iE2);
            this.f = true;
            return;
        }
        int iE3 = j33.e(-16777216, 4.5f, i);
        int iE4 = j33.e(-16777216, 3.0f, i);
        if (iE3 == -1 || iE4 == -1) {
            this.h = iE != -1 ? j33.h(-1, iE) : j33.h(-16777216, iE3);
            this.g = iE2 != -1 ? j33.h(-1, iE2) : j33.h(-16777216, iE4);
            this.f = true;
        } else {
            this.h = j33.h(-16777216, iE3);
            this.g = j33.h(-16777216, iE4);
            this.f = true;
        }
    }

    public final float[] b() {
        if (this.i == null) {
            this.i = new float[3];
        }
        j33.a(this.a, this.b, this.c, this.i);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || aja.class != obj.getClass()) {
            return false;
        }
        aja ajaVar = (aja) obj;
        return this.e == ajaVar.e && this.d == ajaVar.d;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(aja.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(b()));
        sb.append("] [Population: ");
        sb.append(this.e);
        sb.append("] [Title Text: #");
        a();
        sb.append(Integer.toHexString(this.g));
        sb.append("] [Body Text: #");
        a();
        sb.append(Integer.toHexString(this.h));
        sb.append(']');
        return sb.toString();
    }
}
