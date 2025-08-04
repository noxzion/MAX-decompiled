package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.util.AttributeSet;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public class sea extends WebView {
    public ValueCallback a;

    public sea(Context context, AttributeSet attributeSet, int i, int i2) {
        super(new ar3(context, 0), (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
        b();
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    public final void b() {
        int i;
        int iOrdinal = km4.y0.n(getContext()).g().g().ordinal();
        if (iOrdinal == 0) {
            i = shc.b;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i = shc.b;
        } else {
            i = shc.a;
        }
        getContext().setTheme(i);
    }

    public final ValueCallback<Uri[]> getFilePathCallback() {
        return this.a;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        b();
        super.onConfigurationChanged(configuration);
    }

    public final void setFilePathCallback(ValueCallback<Uri[]> valueCallback) {
        this.a = valueCallback;
    }
}
