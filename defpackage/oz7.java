package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.ProgressBar;
import com.facebook.drawee.view.SimpleDraweeView;

/* loaded from: classes2.dex */
public final class oz7 extends b7c implements pl7 {
    public final tg J0;
    public final nz7 K0;
    public final r10 L0;
    public final boolean M0;
    public final hbc N0;
    public final bl7 O0;
    public rwc P0;
    public final SimpleDraweeView Q0;
    public final ProgressBar R0;
    public final View S0;
    public boolean T0;
    public cl7 U0;

    public oz7(View view, tg tgVar, nz7 nz7Var, r10 r10Var, boolean z, hbc hbcVar, bl7 bl7Var) {
        wce wceVarE;
        super(view);
        this.J0 = tgVar;
        this.K0 = nz7Var;
        this.L0 = r10Var;
        this.M0 = z;
        this.N0 = hbcVar;
        this.O0 = bl7Var;
        this.Q0 = (SimpleDraweeView) view.findViewById(yqb.row_media_bar_selected__drawee);
        ProgressBar progressBar = (ProgressBar) view.findViewById(yqb.row_media_bar_selected__progress_bar);
        this.R0 = progressBar;
        this.S0 = view.findViewById(yqb.row_media_bar_selected__progress_background);
        a24.Z(view, 300L, new eu5(10, this));
        if (view.isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context = view.getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context);
        }
        view.setBackgroundColor(wceVarE.m);
        js.E(progressBar, hq3.a(view.getContext(), xhc.f));
    }

    @Override // defpackage.pl7
    public final void C(boolean z) {
        this.R0.setVisibility(z ? 0 : 8);
        this.S0.setVisibility(z ? 0 : 8);
    }

    @Override // defpackage.pl7
    public final void O(tk7 tk7Var, Uri uri, int i, Uri uri2) {
        tk7 tk7Var2;
        rwc rwcVar = this.P0;
        if (rwcVar == null || (tk7Var2 = rwcVar.a) == null || tk7Var.b != tk7Var2.b) {
            return;
        }
        SimpleDraweeView simpleDraweeView = this.Q0;
        if (uri == null) {
            simpleDraweeView.setController(null);
            return;
        }
        ur6 ur6VarD = ur6.d(uri);
        if (uri2 != null) {
            ur6VarD.l = new pha(uri2);
        }
        ur6VarD.d = this.N0;
        if (i != 0) {
            ur6VarD.l = new mpa(i, 0);
        }
        ywa ywaVar = a06.a.get();
        ywaVar.e = ur6VarD.a();
        ywaVar.l = simpleDraweeView.getController();
        simpleDraweeView.setController(ywaVar.a());
    }
}
