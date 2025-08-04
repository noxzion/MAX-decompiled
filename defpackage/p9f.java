package defpackage;

import android.text.TextUtils;
import android.view.View;

/* loaded from: classes.dex */
public final class p9f extends gt7 {
    public final /* synthetic */ int X;

    public p9f(int i, Class cls, int i2, int i3, int i4) {
        this.X = i4;
        this.a = i;
        this.o = cls;
        this.c = i2;
        this.b = i3;
    }

    @Override // defpackage.gt7
    public final Object c(View view) {
        switch (this.X) {
            case 0:
                return y9f.b(view);
            case 1:
                return aaf.b(view);
            default:
                return Boolean.valueOf(y9f.c(view));
        }
    }

    @Override // defpackage.gt7
    public final void d(View view, Object obj) {
        switch (this.X) {
            case 0:
                y9f.h(view, (CharSequence) obj);
                break;
            case 1:
                aaf.f(view, (CharSequence) obj);
                break;
            default:
                y9f.g(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    @Override // defpackage.gt7
    public final boolean h(Object obj, Object obj2) {
        switch (this.X) {
            case 0:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            case 1:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            default:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                return true ^ ((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue()));
        }
    }
}
