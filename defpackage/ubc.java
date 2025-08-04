package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public abstract class ubc {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static Typeface a(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i, new TypedValue(), 0, null, false, false);
    }

    public static Typeface b(Context context, int i, TypedValue typedValue, int i2, vx3 vx3Var, boolean z, boolean z2) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceB = null;
        if (string.startsWith("res/")) {
            Typeface typeface = (Typeface) gte.b.c(gte.d(resources, i, string, typedValue.assetCookie, i2));
            if (typeface != null) {
                if (vx3Var != null) {
                    new Handler(Looper.getMainLooper()).post(new sbc(vx3Var, 0, typeface));
                }
                typefaceB = typeface;
            } else if (!z2) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        yt5 yt5VarH = xs7.H(resources.getXml(i), resources);
                        if (yt5VarH != null) {
                            typefaceB = gte.b(context, yt5VarH, resources, i, string, typedValue.assetCookie, i2, vx3Var, z);
                        } else if (vx3Var != null) {
                            vx3Var.e(-3);
                        }
                    } else {
                        Typeface typefaceC = gte.c(resources, i, string, typedValue.assetCookie, i2);
                        if (vx3Var != null) {
                            if (typefaceC != null) {
                                new Handler(Looper.getMainLooper()).post(new sbc(vx3Var, 0, typefaceC));
                            } else {
                                vx3Var.e(-3);
                            }
                        }
                        typefaceB = typefaceC;
                    }
                } catch (IOException | XmlPullParserException unused) {
                    if (vx3Var != null) {
                        vx3Var.e(-3);
                    }
                }
            }
        } else if (vx3Var != null) {
            vx3Var.e(-3);
        }
        if (typefaceB != null || vx3Var != null || z2) {
            return typefaceB;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }
}
