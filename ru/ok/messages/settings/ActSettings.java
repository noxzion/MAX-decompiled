package ru.ok.messages.settings;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.a;
import androidx.fragment.app.c;
import defpackage.c8d;
import defpackage.ci9;
import defpackage.d5;
import defpackage.dy5;
import defpackage.hd0;
import defpackage.im;
import defpackage.js;
import defpackage.mif;
import defpackage.mn;
import defpackage.ojd;
import defpackage.r5;
import defpackage.rf0;
import defpackage.vx5;
import defpackage.wce;
import defpackage.yle;
import defpackage.yqb;
import defpackage.zhc;
import defpackage.zrb;
import ru.ok.messages.settings.caching.FrgCachingSettings;
import ru.ok.messages.settings.locations.FrgLiveLocationSettings;
import ru.ok.messages.views.widgets.SlideOutLayout;

/* loaded from: classes2.dex */
public class ActSettings extends r5 implements c8d, yle, ojd {
    public static final /* synthetic */ int Z0 = 0;
    public mif Y0;

    @Override // defpackage.ojd
    public final boolean D() {
        return true;
    }

    @Override // defpackage.ojd
    public final void N(int i) {
        finish();
        overridePendingTransition(0, 0);
    }

    @Override // defpackage.ojd
    public final void Q() {
    }

    @Override // defpackage.r5
    public final String Z() {
        return null;
    }

    @Override // defpackage.yle
    public final mif a() {
        return this.Y0;
    }

    @Override // defpackage.r5
    public final void a0() {
        f0(this.R0.L);
    }

    @Override // defpackage.r5, androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onCreate(Bundle bundle) {
        a frgCachingSettings;
        super.onCreate(bundle);
        setContentView(zrb.act_settings);
        wce wceVar = this.R0;
        f0(wceVar.L);
        ci9 ci9Var = new ci9(new mn((im) this), (Toolbar) findViewById(yqb.toolbar));
        ci9Var.c = wceVar;
        mif mifVar = new mif(ci9Var);
        this.Y0 = mifVar;
        int i = zhc.j;
        int i2 = ((wce) mifVar.c).w;
        Toolbar toolbar = (Toolbar) mifVar.b;
        if (toolbar != null) {
            toolbar.setNavigationIcon(i);
            Drawable navigationIcon = toolbar.getNavigationIcon();
            if (navigationIcon != null) {
                js.D(navigationIcon, i2);
            }
        }
        mif mifVar2 = this.Y0;
        d5 d5Var = new d5(4, this);
        Toolbar toolbar2 = (Toolbar) mifVar2.b;
        if (toolbar2 != null) {
            toolbar2.setNavigationOnClickListener(d5Var);
        }
        ((SlideOutLayout) findViewById(yqb.act_settings__slideout)).setSlideOutListener(this);
        if (bundle == null) {
            int intExtra = getIntent().getIntExtra("ru.ok.tamtam.extra.SETTING_ID", 0);
            if (intExtra == yqb.setting_media) {
                frgCachingSettings = new FrgMediaSettings();
            } else if (intExtra == yqb.setting_messages) {
                frgCachingSettings = new FrgMessagesSettings();
            } else if (intExtra == yqb.setting_privacy_live_location) {
                frgCachingSettings = new FrgLiveLocationSettings();
            } else {
                if (intExtra != 0 && intExtra != yqb.setting_media_caching) {
                    throw new IllegalArgumentException(rf0.f(intExtra, "Fragment for setting id: ", " not found!"));
                }
                frgCachingSettings = new FrgCachingSettings();
            }
            vx5 vx5VarP = P();
            vx5VarP.getClass();
            hd0 hd0Var = new hd0(vx5VarP);
            int i3 = yqb.act_settings__container;
            if (i3 == 0) {
                throw new IllegalArgumentException("Must use non-zero containerViewId");
            }
            hd0Var.f(i3, frgCachingSettings, "ru.ok.messages.settings.FrgBaseSettings", 2);
            c cVar = frgCachingSettings.J0;
            if (cVar == null || cVar == hd0Var.q) {
                hd0Var.b(new dy5(8, frgCachingSettings));
                hd0Var.d(false);
            } else {
                throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + frgCachingSettings.toString() + " is already attached to a FragmentManager.");
            }
        }
    }

    @Override // defpackage.ojd
    public final void p() {
    }
}
