package defpackage;

import android.content.Context;
import java.io.File;

/* loaded from: classes2.dex */
public final class cla {
    public static final String b;
    public final Context a;

    static {
        String str = File.separator;
        b = str + "copy" + str + "media";
    }

    public cla(Context context) {
        this.a = context;
    }
}
