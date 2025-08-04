package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes.dex */
public final class mi0 extends ne {
    public final /* synthetic */ int b;
    public final /* synthetic */ View c;

    public /* synthetic */ mi0(View view, int i) {
        this.b = i;
        this.c = view;
    }

    @Override // defpackage.ne
    public final void a(Drawable drawable) {
        switch (this.b) {
            case 0:
                ni0 ni0Var = (ni0) this.c;
                ni0Var.setIndeterminate(false);
                ni0Var.b(ni0Var.b);
                break;
            case 1:
                ni0 ni0Var2 = (ni0) this.c;
                if (!ni0Var2.x0) {
                    ni0Var2.setVisibility(ni0Var2.y0);
                    break;
                }
                break;
            default:
                ColorStateList colorStateList = ((gw7) this.c).G0;
                if (colorStateList != null) {
                    um4.h(drawable, colorStateList);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ne
    public void b(Drawable drawable) {
        switch (this.b) {
            case 2:
                gw7 gw7Var = (gw7) this.c;
                ColorStateList colorStateList = gw7Var.G0;
                if (colorStateList != null) {
                    um4.g(drawable, colorStateList.getColorForState(gw7Var.K0, colorStateList.getDefaultColor()));
                    break;
                }
                break;
        }
    }
}
