package ru.ok.messages.media.mediabar;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.a06;
import defpackage.a24;
import defpackage.at7;
import defpackage.eu5;
import defpackage.ql7;
import defpackage.r1g;
import defpackage.tk7;
import defpackage.tr6;
import defpackage.u10;
import defpackage.y66;
import defpackage.yqb;
import defpackage.ywa;
import defpackage.zrb;
import ru.ok.messages.views.widgets.SlideOutLayout;

/* loaded from: classes2.dex */
public class FrgLocalGif extends FrgLocalMedia implements ql7 {
    public SimpleDraweeView M1;

    @Override // androidx.fragment.app.a
    public final boolean H0(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332 || !this.s1) {
            return true;
        }
        f1();
        return true;
    }

    @Override // ru.ok.messages.media.mediabar.FrgLocalMedia, ru.ok.messages.views.fragments.base.FrgBase, androidx.fragment.app.a
    public final void L0() {
        super.L0();
        this.I1.b();
    }

    @Override // defpackage.pl7
    public final void O(tk7 tk7Var, Uri uri, int i, Uri uri2) {
        ywa ywaVar = a06.a.get();
        ywaVar.c(at7.x(uri.toString()));
        ywaVar.l = this.M1.getController();
        ywaVar.j = true;
        if (!r1g.p(tk7Var.o)) {
            ywaVar.f = tr6.a(at7.x(tk7Var.o));
        }
        this.M1.setController(ywaVar.a());
    }

    @Override // defpackage.ql7
    public final void b() {
        if (s1() != null) {
            s1().e();
        }
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        SlideOutLayout slideOutLayout = (SlideOutLayout) layoutInflater.inflate(zrb.frg_local_gif, viewGroup, false);
        slideOutLayout.setSlideOutListener(this);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) slideOutLayout.findViewById(yqb.frg_local_gif__drawee);
        this.M1 = simpleDraweeView;
        ((y66) simpleDraweeView.getHierarchy()).i(new u10(e0(), -1), 3);
        a24.Z(this.M1, 300L, new eu5(2, this));
        SimpleDraweeView simpleDraweeView2 = this.M1;
        if (this.H1) {
            simpleDraweeView2.setTransitionName(this.G1.a());
        }
        return slideOutLayout;
    }
}
