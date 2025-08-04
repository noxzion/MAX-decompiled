package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.ProgressBar;
import androidx.fragment.app.c;
import java.io.File;
import java.util.ArrayList;
import ru.ok.messages.media.attaches.fragments.FrgAttachVideo;
import ru.ok.messages.views.dialogs.ProgressDialog;

/* loaded from: classes2.dex */
public final /* synthetic */ class xc5 implements of3, v1b {
    public final /* synthetic */ int a;
    public final /* synthetic */ ad5 b;

    public /* synthetic */ xc5(ad5 ad5Var, int i) {
        this.a = i;
        this.b = ad5Var;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        ProgressDialog progressDialog;
        ad5 ad5Var = this.b;
        switch (this.a) {
            case 0:
                o10 o10Var = (o10) obj;
                if (ad5Var.a()) {
                    FrgAttachVideo frgAttachVideo = (FrgAttachVideo) ad5Var.d;
                    int i = (int) o10Var.p;
                    c cVar = frgAttachVideo.J0;
                    if (cVar != null && (progressDialog = (ProgressDialog) cVar.E("ru.ok.messages.views.dialogs.ProgressDialog")) != null) {
                        ((ProgressBar) progressDialog.j1().findViewById(yqb.dialog_progress__progress)).setProgress(i);
                        break;
                    }
                }
                break;
            case 1:
                sna snaVar = (sna) obj;
                if (!r1g.p(ad5Var.j) && urd.Q(snaVar.b, snaVar.c, urd.v())) {
                    ad5Var.d(ad5Var.j, ad5Var.k);
                    break;
                } else {
                    ad5Var.j = null;
                    ad5Var.k = false;
                    ad5Var.m = false;
                    ad5Var.l = 0;
                    break;
                }
                break;
            default:
                o10 o10Var2 = (o10) obj;
                if (ad5Var.a()) {
                    ((FrgAttachVideo) ad5Var.d).k1();
                    if (wce.b(o10Var2.j.c, false)) {
                        ad5Var.e.f("ACTION_THEME_SHARE_EXTERNAL");
                    }
                    mg5 mg5Var = ad5Var.g;
                    File fileH = mg5Var.h(o10Var2);
                    Context contextE0 = ad5Var.c.e0();
                    if (contextE0 != null) {
                        ArrayList arrayList = swb.d;
                        try {
                            Uri uriF = mg5Var.f(contextE0, fileH);
                            stf stfVar = new stf(contextE0);
                            ((Intent) stfVar.b).setType("*/*");
                            stfVar.K(uriF);
                            stfVar.L(null);
                            stfVar.M();
                            break;
                        } catch (Exception e) {
                            udd.s("swb", "shareFile error", e);
                        }
                    }
                }
                break;
        }
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        xm8 xm8Var = (xm8) obj;
        ad5 ad5Var = this.b;
        ad5Var.getClass();
        vo8 vo8Var = xm8Var.a;
        return vo8Var.b == ad5Var.i && vo8Var.m() && xm8Var.a.g() != null;
    }
}
