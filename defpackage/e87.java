package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes2.dex */
public final class e87 {
    public static final int a = a24.X(100 * dh4.c().getDisplayMetrics().density);
    public static final dc9 b = new dc9(6);
    public static int c;
    public static SharedPreferences d;
    public static final grd e;
    public static final grd f;

    static {
        grd grdVarA = hrd.a(Boolean.FALSE);
        e = grdVarA;
        f = grdVarA;
    }

    public static int a(Context context) {
        dc9 dc9Var = b;
        if (dc9Var.e == 0) {
            SharedPreferences sharedPreferences = d;
            if (sharedPreferences == null) {
                sharedPreferences = context.getApplicationContext().getSharedPreferences("keyboard_prefs", 0);
            }
            if (d == null) {
                d = sharedPreferences;
            }
            int iMax = Math.max(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels) / 3;
            dc9Var.d(sharedPreferences.getInt("pref_keyboard_height_portrait", iMax), "pref_keyboard_height_portrait");
            dc9Var.d(sharedPreferences.getInt("pref_keyboard_height_portrait", iMax), "pref_keyboard_height_landscape");
        }
        int iB = dc9Var.b(1 == context.getResources().getConfiguration().orientation ? "pref_keyboard_height_portrait" : "pref_keyboard_height_landscape");
        return iB >= 0 ? dc9Var.c[iB] : Math.max(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels) / 3;
    }

    public static boolean b(int i) {
        return i > a;
    }
}
