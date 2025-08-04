package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Size;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class tf4 extends rf4 {
    public static int m = -1;
    public static Size n;
    public final ezd g;
    public final t97 h;
    public final t97 i;
    public final t97 j;
    public uye k;
    public final AtomicReference l;

    public tf4(Context context, g2b g2bVar, ezd ezdVar, t97 t97Var, t97 t97Var2, t97 t97Var3) {
        super(context, g2bVar, t97Var3);
        this.g = ezdVar;
        this.h = t97Var;
        this.i = t97Var2;
        this.j = t97Var3;
        this.l = new AtomicReference(null);
    }

    public static Size i(Context context) {
        Size size = n;
        if (size == null) {
            size = new Size(gwf.w(context).getWidth(), gwf.w(context).getHeight());
        }
        n = size;
        return size;
    }

    @Override // defpackage.rf4
    public final boolean c() {
        kdf kdfVar = (kdf) this.j.getValue();
        return kdfVar != null && kdfVar.h > 0;
    }

    @Override // defpackage.rf4
    public final void e() {
        t97 t97Var = this.h;
        ((q0a) t97Var.getValue()).getClass();
        ((q0a) t97Var.getValue()).getClass();
    }

    @Override // defpackage.rf4
    public final void f(String str) {
        kdf kdfVar = (kdf) this.j.getValue();
        if (kdfVar != null) {
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, "kdf", "onForegroundServiceStarted:".concat(str), null);
            }
            kdfVar.h++;
        }
    }

    @Override // defpackage.rf4
    public final void g(String str) {
        int i;
        kdf kdfVar = (kdf) this.j.getValue();
        if (kdfVar != null) {
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, "kdf", "onForegroundServiceStropped:".concat(str), null);
            }
            int i2 = kdfVar.h;
            if (i2 <= 0) {
                i = 0;
            } else {
                i = i2 - 1;
                kdfVar.h = i;
            }
            kdfVar.h = i;
        }
    }

    @Override // defpackage.rf4
    public final uye h() {
        String str;
        j2b j2bVar = (j2b) this.b;
        j2bVar.a.j.getClass();
        y0f.a.b().getClass();
        ((q0a) this.h.getValue()).getClass();
        uye uyeVar = this.k;
        if (!hhd.f(uyeVar != null ? uyeVar.b : null, "25.7.2")) {
            this.k = null;
        }
        uye uyeVar2 = this.k;
        if (uyeVar2 == null) {
            String str2 = String.format(Locale.ENGLISH, "Android %s", Arrays.copyOf(new Object[]{Build.VERSION.RELEASE}, 1));
            String strQ = j2bVar.a.q();
            if (r1g.p(strQ)) {
                strQ = Resources.getSystem().getConfiguration().getLocales().get(0).getLanguage();
            }
            String language = Resources.getSystem().getConfiguration().getLocales().get(0).getLanguage();
            String strI = me4.i(Build.MANUFACTURER, " ", Build.MODEL);
            DisplayMetrics displayMetrics = this.a.getResources().getDisplayMetrics();
            int i = displayMetrics.densityDpi;
            if (i == 120) {
                str = "ldpi";
            } else if (i == 160) {
                str = "mdpi";
            } else if (i == 240) {
                str = "hdpi";
            } else if (i == 320) {
                str = "xhdpi";
            } else if (i == 480) {
                str = "xxhdpi";
            } else if (i != 640) {
                str = i + "dpi";
            } else {
                str = "xxxhdpi";
            }
            String str3 = str + " " + i + "dpi " + displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
            this.g.getClass();
            uyeVar2 = new uye(str2, strQ, language, strI, str3);
            this.k = uyeVar2;
        }
        return uyeVar2;
    }

    public final int j() throws Resources.NotFoundException {
        int i = m;
        if (i != -1) {
            return i;
        }
        Context context = this.a;
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier <= 0) {
            return 0;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
        m = dimensionPixelSize;
        return dimensionPixelSize;
    }
}
