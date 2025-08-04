package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.TamAlertDialogLayout;
import com.google.android.material.chip.Chip;

/* loaded from: classes.dex */
public final class i32 extends ViewOutlineProvider {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ i32(View view, int i) {
        this.a = i;
        this.b = view;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.a) {
            case 0:
                if (outline != null) {
                    j32 j32Var = (j32) this.b;
                    outline.setRoundRect(0, 0, j32Var.getWidth(), j32Var.getHeight(), dh4.c().getDisplayMetrics().density * 12.0f);
                    break;
                }
                break;
            case 1:
                ex2 ex2Var = ((Chip) this.b).w0;
                if (ex2Var == null) {
                    outline.setAlpha(0.0f);
                    break;
                } else {
                    ex2Var.getOutline(outline);
                    break;
                }
            case 2:
                e33 e33Var = (e33) this.b;
                outline.setOval(0, 0, e33Var.getWidth(), e33Var.getHeight());
                break;
            case 3:
                if (outline != null) {
                    vq3 vq3Var = (vq3) this.b;
                    outline.setRoundRect(vq3Var.getLeft(), vq3Var.getTop(), vq3Var.getRight(), vq3Var.getBottom(), vq3Var.a);
                    break;
                }
                break;
            case 4:
                if (outline != null) {
                    ImageView imageView = (ImageView) this.b;
                    outline.setOval(0, 0, imageView.getWidth(), imageView.getHeight());
                    break;
                }
                break;
            case 5:
                if (outline != null) {
                    TamAlertDialogLayout tamAlertDialogLayout = (TamAlertDialogLayout) this.b;
                    outline.setRoundRect(tamAlertDialogLayout.getLeft(), tamAlertDialogLayout.getTop(), tamAlertDialogLayout.getRight(), tamAlertDialogLayout.getBottom(), dh4.c().getDisplayMetrics().density * 16.0f);
                    break;
                }
                break;
            case 6:
                xp6 xp6Var = (xp6) this.b;
                outline.setOval(new Rect(0, 0, xp6Var.getMeasuredWidth(), xp6Var.getMeasuredHeight()));
                break;
            default:
                if (outline != null) {
                    k3b k3bVar = (k3b) this.b;
                    outline.setOval(0, 0, k3bVar.getMeasuredWidth(), k3bVar.getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
