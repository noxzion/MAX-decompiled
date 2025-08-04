package androidx.mediarouter.app;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import defpackage.ia8;
import defpackage.o7;
import defpackage.qb8;
import defpackage.ua8;
import defpackage.yb8;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class MediaRouteActionProvider extends o7 {
    public final yb8 b;
    public final qb8 c;
    public final ua8 d;
    public ia8 e;

    public MediaRouteActionProvider(Context context) {
        super(context);
        this.c = qb8.c;
        this.d = ua8.a;
        this.b = yb8.d(context);
        new WeakReference(this);
    }

    @Override // defpackage.o7
    public final boolean b() {
        qb8 qb8Var = this.c;
        this.b.getClass();
        return yb8.e(qb8Var);
    }

    @Override // defpackage.o7
    public final View c() {
        ia8 ia8Var = new ia8(this.a);
        this.e = ia8Var;
        ia8Var.setCheatSheetEnabled(true);
        this.e.setRouteSelector(this.c);
        this.e.setAlwaysVisible(false);
        this.e.setDialogFactory(this.d);
        this.e.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        return this.e;
    }

    @Override // defpackage.o7
    public final boolean e() {
        ia8 ia8Var = this.e;
        if (ia8Var != null) {
            return ia8Var.d();
        }
        return false;
    }

    @Override // defpackage.o7
    public final boolean g() {
        return true;
    }
}
