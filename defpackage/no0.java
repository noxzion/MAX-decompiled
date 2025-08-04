package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;

/* loaded from: classes2.dex */
public final class no0 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;
    public boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public no0(oo0 oo0Var, Context context, boolean z) {
        this.a = 0;
        this.c = oo0Var;
        this.o = context;
        this.b = z;
    }

    private final void a(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.a) {
            case 0:
                oo0 oo0Var = (oo0) this.c;
                if (oo0Var.c == null) {
                    oo0Var.c = (this.b || Build.VERSION.SDK_INT < 31) ? new gce((Context) this.o) : new n7a();
                }
                oo0Var.b(oo0Var.b);
                break;
            default:
                if (!this.b) {
                    l9f l9fVar = (l9f) this.o;
                    if (l9fVar.Y != null) {
                        this.b = true;
                        l9f l9fVar2 = (l9f) ((bae) this.c).b;
                        l9fVar2.b = true;
                        l9fVar2.b();
                        view.removeOnAttachStateChangeListener(this);
                        l9fVar.Y = null;
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.a) {
            case 0:
                oo0 oo0Var = (oo0) this.c;
                oo0Var.b(false);
                oo0Var.f = false;
                Bitmap bitmap = oo0Var.g;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                oo0Var.g = null;
                oo0Var.h = null;
                ko0 ko0Var = oo0Var.c;
                if (ko0Var != null) {
                    ko0Var.b();
                }
                oo0Var.c = null;
                break;
        }
    }

    public no0(l9f l9fVar, bae baeVar) {
        this.a = 1;
        this.o = l9fVar;
        this.c = baeVar;
        this.b = false;
    }
}
