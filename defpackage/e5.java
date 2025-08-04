package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Collections;
import ru.ok.messages.media.attaches.ActAttachesView;

/* loaded from: classes2.dex */
public final /* synthetic */ class e5 implements of3, uw9 {
    public final /* synthetic */ ActAttachesView a;

    public /* synthetic */ e5(ActAttachesView actAttachesView) {
        this.a = actAttachesView;
    }

    @Override // defpackage.uw9
    public nsf M(View view, nsf nsfVar) {
        ActAttachesView actAttachesView = this.a;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) actAttachesView.b1.getLayoutParams();
        layoutParams.bottomMargin = nsfVar.a();
        actAttachesView.b1.setLayoutParams(layoutParams);
        actAttachesView.b1.setPadding(nsfVar.b(), actAttachesView.b1.getPaddingTop(), nsfVar.c(), actAttachesView.b1.getPaddingBottom());
        FrameLayout frameLayout = actAttachesView.r1;
        int iD = nsfVar.d();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) frameLayout.getLayoutParams();
        if (marginLayoutParams.topMargin != iD) {
            marginLayoutParams.topMargin = iD;
            frameLayout.setLayoutParams(marginLayoutParams);
        }
        at7.C(actAttachesView.r1, nsfVar.c());
        return nsfVar;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        ActAttachesView actAttachesView = this.a;
        v10 v10Var = actAttachesView.a1;
        v10Var.k.clear();
        v10Var.j.clear();
        actAttachesView.a1.j(Collections.singletonList((xm8) obj), true);
        actAttachesView.p0(0);
    }
}
