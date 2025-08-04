package defpackage;

import android.graphics.Color;
import android.os.Build;
import android.view.View;

/* loaded from: classes.dex */
public abstract class lr4 {
    public static final int a = Color.argb(230, 255, 255, 255);
    public static final int b = Color.argb(128, 27, 27, 27);

    public static void a(e83 e83Var) {
        x51 x51Var = x51.A0;
        x7e x7eVar = new x7e(0, 0, x51Var);
        x7e x7eVar2 = new x7e(a, b, x51Var);
        View decorView = e83Var.getWindow().getDecorView();
        boolean zBooleanValue = ((Boolean) x51Var.invoke(decorView.getResources())).booleanValue();
        boolean zBooleanValue2 = ((Boolean) x51Var.invoke(decorView.getResources())).booleanValue();
        nr4 pr4Var = Build.VERSION.SDK_INT >= 30 ? new pr4() : new or4();
        pr4Var.a(x7eVar, x7eVar2, e83Var.getWindow(), decorView, zBooleanValue, zBooleanValue2);
        pr4Var.b(e83Var.getWindow());
    }
}
