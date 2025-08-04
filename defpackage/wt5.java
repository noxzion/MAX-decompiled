package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class wt5 {
    public static final kr7 a = new kr7(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final kgd d;

    static {
        pac pacVar = new pac();
        pacVar.a = "fonts-androidx";
        pacVar.b = 10;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), pacVar);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new kgd(0);
    }

    public static vt5 a(String str, Context context, bd4 bd4Var, int i) {
        kr7 kr7Var = a;
        Typeface typeface = (Typeface) kr7Var.c(str);
        if (typeface != null) {
            return new vt5(typeface);
        }
        try {
            og0 og0VarR = js.r(context, bd4Var);
            int i2 = 1;
            cu5[] cu5VarArr = (cu5[]) og0VarR.c;
            int i3 = og0VarR.b;
            if (i3 != 0) {
                i2 = i3 != 1 ? -3 : -2;
            } else if (cu5VarArr != null && cu5VarArr.length != 0) {
                int length = cu5VarArr.length;
                i2 = 0;
                int i4 = 0;
                while (true) {
                    if (i4 >= length) {
                        break;
                    }
                    int i5 = cu5VarArr[i4].e;
                    if (i5 == 0) {
                        i4++;
                    } else if (i5 >= 0) {
                        i2 = i5;
                    }
                }
            }
            if (i2 != 0) {
                return new vt5(i2);
            }
            Typeface typefaceA = gte.a(context, cu5VarArr, i);
            if (typefaceA == null) {
                return new vt5(-3);
            }
            kr7Var.d(str, typefaceA);
            return new vt5(typefaceA);
        } catch (PackageManager.NameNotFoundException unused) {
            return new vt5(-1);
        }
    }
}
