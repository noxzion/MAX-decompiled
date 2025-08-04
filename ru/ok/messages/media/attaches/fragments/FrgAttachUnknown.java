package ru.ok.messages.media.attaches.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import defpackage.at7;
import defpackage.f5;
import defpackage.mif;
import defpackage.yqb;
import defpackage.zrb;
import java.lang.reflect.InvocationTargetException;
import ru.ok.messages.views.widgets.BlockedAttachView;
import ru.ok.messages.views.widgets.SlideOutLayout;

/* loaded from: classes2.dex */
public class FrgAttachUnknown extends FrgAttachView {
    @Override // androidx.fragment.app.a
    public final boolean H0(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332 || h1() == null) {
            return true;
        }
        c0().finish();
        return true;
    }

    @Override // androidx.fragment.app.a
    public final View y0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        SlideOutLayout slideOutLayout = (SlideOutLayout) layoutInflater.inflate(zrb.frg_unknown_attach_view, viewGroup, false);
        A1();
        BlockedAttachView blockedAttachView = (BlockedAttachView) slideOutLayout.findViewById(yqb.frg_unknown_attach__deleted_view);
        blockedAttachView.a.setText(this.Z.getString("ru.ok.tamtam.extra.TEXT"));
        blockedAttachView.setBackgroundColor(-16777216);
        at7.i(blockedAttachView, new f5(8, this));
        slideOutLayout.setSlideOutListener(this);
        Z0(true);
        mif mifVarW1 = w1();
        if (mifVarW1 != null) {
            mifVarW1.m();
        }
        B1(slideOutLayout, blockedAttachView);
        return slideOutLayout;
    }

    @Override // ru.ok.messages.media.attaches.fragments.FrgAttachView
    public final void z1(boolean z) {
    }
}
