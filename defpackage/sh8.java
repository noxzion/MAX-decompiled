package defpackage;

import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class sh8 {
    public static final Map a = ju7.T(new wia("mkv", "video/x-matroska"), new wia("glb", "model/gltf-binary"));

    public static final String a(String str) {
        int iE0 = h0e.e0(str, '.', 0, 6);
        String strSubstring = (iE0 < 0 || iE0 == str.length() + (-1)) ? null : str.substring(iE0 + 1);
        if (strSubstring == null) {
            return null;
        }
        String lowerCase = strSubstring.toLowerCase(Locale.US);
        String mimeTypeFromExtension = (String) a49.b.get(lowerCase);
        if (mimeTypeFromExtension == null) {
            mimeTypeFromExtension = a49.a.getMimeTypeFromExtension(lowerCase);
        }
        return mimeTypeFromExtension == null ? (String) a.get(lowerCase) : mimeTypeFromExtension;
    }
}
