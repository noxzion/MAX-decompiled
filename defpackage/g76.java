package defpackage;

import android.content.Context;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public final class g76 {
    public final float b;
    public long e;
    public float f;
    public float g;
    public f76 a = null;
    public boolean c = false;
    public boolean d = false;

    public g76(Context context) {
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
