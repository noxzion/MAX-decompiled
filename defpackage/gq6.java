package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class gq6 {
    public static final gq6 c;
    public final Bitmap.Config a;
    public final Bitmap.Config b;

    static {
        nu7 nu7Var = new nu7();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        nu7Var.a = config;
        nu7Var.b = config;
        c = new gq6(nu7Var);
    }

    public gq6(nu7 nu7Var) {
        this.a = (Bitmap.Config) nu7Var.a;
        this.b = (Bitmap.Config) nu7Var.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gq6.class != obj.getClass()) {
            return false;
        }
        gq6 gq6Var = (gq6) obj;
        return this.a == gq6Var.a && this.b == gq6Var.b;
    }

    public final int hashCode() {
        int iOrdinal = (this.a.ordinal() - 552645669) * 31;
        Bitmap.Config config = this.b;
        return (iOrdinal + (config != null ? config.ordinal() : 0)) * 29791;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageDecodeOptions{");
        jg8 jg8VarX = at7.X(this);
        jg8VarX.f(100, "minDecodeIntervalMs");
        jg8VarX.f(Integer.MAX_VALUE, "maxDimensionPx");
        jg8VarX.g("decodePreviewFrame", false);
        jg8VarX.g("useLastFrameForPreview", false);
        jg8VarX.g("useEncodedImageForPreview", false);
        jg8VarX.g("decodeAllFrames", false);
        jg8VarX.g("forceStaticImage", false);
        jg8VarX.h(this.a.name(), "bitmapConfigName");
        jg8VarX.h(this.b.name(), "animatedBitmapConfigName");
        jg8VarX.h(null, "customImageDecoder");
        jg8VarX.h(null, "bitmapTransformation");
        jg8VarX.h(null, "colorSpace");
        return wn6.l(sb, jg8VarX.toString(), "}");
    }
}
