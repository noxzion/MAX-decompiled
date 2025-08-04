package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class rrf extends ccf {
    public final /* synthetic */ int a;
    public final /* synthetic */ trf b;

    public /* synthetic */ rrf(trf trfVar, int i) {
        this.a = i;
        this.b = trfVar;
    }

    @Override // defpackage.bcf
    public final void c() {
        View view;
        trf trfVar = this.b;
        switch (this.a) {
            case 0:
                if (trfVar.t && (view = trfVar.l) != null) {
                    view.setTranslationY(0.0f);
                    trfVar.i.setTranslationY(0.0f);
                }
                trfVar.i.setVisibility(8);
                trfVar.i.setTransitioning(false);
                trfVar.x = null;
                m7 m7Var = trfVar.p;
                if (m7Var != null) {
                    m7Var.i(trfVar.o);
                    trfVar.o = null;
                    trfVar.p = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = trfVar.h;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = eaf.a;
                    r9f.c(actionBarOverlayLayout);
                    break;
                }
                break;
            default:
                trfVar.x = null;
                trfVar.i.requestLayout();
                break;
        }
    }
}
