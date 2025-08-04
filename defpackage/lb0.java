package defpackage;

import android.util.Range;

/* loaded from: classes.dex */
public final class lb0 {
    public v2b a;
    public Range b;
    public Range c;
    public Integer d;

    public final mb0 a() {
        String strG = this.a == null ? " qualitySelector" : "";
        if (this.b == null) {
            strG = strG.concat(" frameRate");
        }
        if (this.c == null) {
            strG = hr1.g(strG, " bitrate");
        }
        if (this.d == null) {
            strG = hr1.g(strG, " aspectRatio");
        }
        if (strG.isEmpty()) {
            return new mb0(this.a, this.b, this.c, this.d.intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(strG));
    }

    public final void b(v2b v2bVar) {
        if (v2bVar == null) {
            throw new NullPointerException("Null qualitySelector");
        }
        this.a = v2bVar;
    }
}
