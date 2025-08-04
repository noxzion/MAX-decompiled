package defpackage;

import android.webkit.MimeTypeMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class a49 {
    public static final MimeTypeMap a = MimeTypeMap.getSingleton();
    public static final Map b;

    static {
        at6.b("image/heif", "heif", "image/heic", "heic");
        b = at6.b("heif", "image/heif", "heic", "image/heic");
    }
}
