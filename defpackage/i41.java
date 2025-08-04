package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import java.util.Collections;
import java.util.concurrent.Executor;
import one.me.sdk.uikit.common.button.OneMeButton;
import one.me.sdk.uikit.common.views.EmptySearchView;

/* loaded from: classes.dex */
public final class i41 extends jgd implements py4 {
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i41(Executor executor, int i) {
        super(executor);
        this.X = i;
    }

    @Override // defpackage.jgd
    /* renamed from: H */
    public void r(chd chdVar, int i) {
        switch (this.X) {
            case 5:
                c3d.n((pg7) C(i));
                throw null;
            case 6:
                add addVar = ((ycd) ((cdd) chdVar).a).o;
                addVar.c = true;
                addVar.b.c();
                return;
            default:
                super.r(chdVar, i);
                return;
        }
    }

    @Override // defpackage.py4
    public void d() {
        E(Collections.singletonList(wu2.a));
    }

    @Override // defpackage.py4
    public void g() {
        E(null);
    }

    @Override // defpackage.jgd, defpackage.f6c
    public int l(int i) {
        switch (this.X) {
            case 0:
                return ((e41) ((pg7) C(i))).o;
            case 1:
            case 2:
            default:
                return super.l(i);
            case 3:
                return ow4.b;
            case 4:
                return rj7.b;
        }
    }

    @Override // defpackage.jgd, defpackage.f6c
    public void r(b7c b7cVar, int i) {
        switch (this.X) {
            case 5:
                c3d.n((pg7) C(i));
                throw null;
            case 6:
                add addVar = ((ycd) ((cdd) b7cVar).a).o;
                addVar.c = true;
                addVar.b.c();
                return;
            default:
                super.r(b7cVar, i);
                return;
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        switch (this.X) {
            case 0:
                if (i == uob.call_event_view_item) {
                    return new h41(new f41(viewGroup.getContext()));
                }
                throw new IllegalArgumentException("Not supported viewType for CallEventsAdapter");
            case 1:
                return new rx0(new yu2(viewGroup.getContext()), 6);
            case 2:
                return new rx0(new EmptySearchView(viewGroup.getContext(), null), 7);
            case 3:
                p4a p4aVar = new p4a(viewGroup.getContext(), null);
                rx0 rx0Var = new rx0(p4aVar, 8);
                p4aVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                p4aVar.setIcon(phc.O0);
                p4aVar.setTitle(new hge(rhc.d0));
                p4aVar.setSubtitle(new hge(rhc.b0));
                return rx0Var;
            case 4:
                Context context = viewGroup.getContext();
                zqc zqcVar = new zqc(context);
                zqcVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                ProgressBar progressBar = new ProgressBar(context);
                float f = 48;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                layoutParams.gravity = 17;
                progressBar.setLayoutParams(layoutParams);
                js.E(progressBar, km4.y0.r(progressBar).getIcon().h);
                zqcVar.addView(progressBar);
                return new rx0(zqcVar, 9);
            case 5:
                return new r7d(new OneMeButton(viewGroup.getContext(), null));
            default:
                return new cdd(new ycd(viewGroup.getContext()));
        }
    }
}
