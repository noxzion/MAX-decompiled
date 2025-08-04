package defpackage;

import com.facebook.animated.gif.GifImage;

/* loaded from: classes.dex */
public final class df {
    public static final GifImage a;
    public static final GifImage b;

    static {
        GifImage gifImage;
        GifImage gifImage2 = null;
        try {
            gifImage = (GifImage) GifImage.class.newInstance();
        } catch (Throwable unused) {
            gifImage = null;
        }
        a = gifImage;
        try {
            gifImage2 = (GifImage) Class.forName("com.facebook.animated.webp.WebPImage").newInstance();
        } catch (Throwable unused2) {
        }
        b = gifImage2;
    }

    public static z03 a(String str, gq6 gq6Var, GifImage gifImage) {
        gq6Var.getClass();
        nxc nxcVar = new nxc(gifImage);
        nxcVar.c = null;
        nxcVar.o = null;
        nxcVar.a = str;
        stf stfVarO = nxcVar.o();
        z03 z03Var = new z03();
        z03Var.o = stfVarO;
        z03Var.X = true;
        return z03Var;
    }
}
